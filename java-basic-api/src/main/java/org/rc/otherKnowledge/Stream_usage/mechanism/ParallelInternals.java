package org.rc.otherKnowledge.Stream_usage.mechanism;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * 核心机制：并行流的底层原理与正确使用
 *
 * <p>【底层原理】
 *     并行流基于 Spliterator 把数据源递归拆分（trySplit）成多个子任务，
 *     交给 ForkJoinPool.commonPool() 执行，最后用 combiner 归并各分片结果。
 *     线程数默认 = Runtime.getRuntime().availableProcessors() - 1。
 * </p>
 *
 * <p>【什么时候值得并行】
 *     数据量足够大（通常几万条以上）、每个元素计算较重（CPU 密集）、
 *     操作无状态且无共享副作用、数据源容易拆分（ArrayList/数组/IntStream.range）。
 *     反之：小数据、轻量操作、IO 密集、LinkedList（拆分代价高）都不适合。
 * </p>
 *
 * <p>【常见陷阱】
 *     1. 共享可变状态：parallelStream().forEach(x -&gt; list.add(x)) 会丢数据/抛异常。
 *        应改为 collect/toList 让它归约。
 *     2. 公共线程池被阻塞任务占满：可在自定义 ForkJoinPool 中提交并行流任务。
 *     3. 有状态操作（sorted/distinct/limit）在并行下开销更大。
 *     4. forEach 不保证顺序；需要顺序用 forEachOrdered（会牺牲部分并行收益）。
 *     5. 无限流并行 + limit 效率很差。
 *     6. 并行结果依赖"结合律"：reduce/combiner 不满足结合律会得到错误结果。
 * </p>
 */
public class ParallelInternals {

    public static void main(String[] args) {
        // 场景1：正确写法——用 collect 归约，并行流天然线程安全。
        List<Integer> result = IntStream.rangeClosed(1, 1000).boxed()
                .parallel()
                .filter(i -> i % 2 == 0)
                .toList();
        System.out.println("场景1 偶数数量 = " + result.size()); // 500

        // 场景2：错误写法——修改非线程安全的 ArrayList，结果不可靠。
        List<Integer> unsafe = new java.util.ArrayList<>();
        IntStream.range(0, 10_000).parallel().forEach(unsafe::add);
        System.out.println("场景2 非线程安全集合大小 = " + unsafe.size() + "（期望 10000，可能少）");

        // 场景3：确实需要共享容器时，用并发容器。
        Set<Integer> safe = ConcurrentHashMap.newKeySet();
        IntStream.range(0, 10_000).parallel().forEach(safe::add);
        System.out.println("场景3 并发集合大小 = " + safe.size()); // 10000

        // 场景4：并行计数/求和——基本类型流的归约是线程安全的。
        long count = LongStream.rangeClosed(1, 1_000_000).parallel().count();
        long sum = LongStream.rangeClosed(1, 1_000_000).parallel().sum();
        System.out.println("场景4 count/sum = " + count + " / " + sum);

        // 场景5：并行 + groupingByConcurrent——并发分组的正确入口。
        var grouped = IntStream.rangeClosed(1, 1000).boxed().parallel()
                .collect(Collectors.groupingByConcurrent(i -> i % 3, Collectors.counting()));
        System.out.println("场景5 并发分组 = " + grouped);

        // 场景6：顺序保证——forEachOrdered 保持遇见顺序。
        System.out.print("场景6 并行 forEachOrdered: ");
        Stream.of(1, 2, 3, 4, 5).parallel().forEachOrdered(i -> System.out.print(i));
        System.out.println();

        // 场景7：线程数配置——通过系统属性修改公共池并行度（JVM 启动时设置才生效）。
        System.out.println("场景7 可用 CPU 核数 = " + Runtime.getRuntime().availableProcessors());
        System.out.println("场景7 公共池并行度属性 = " + System.getProperty("java.util.concurrent.ForkJoinPool.common.parallelism", "未设置"));

        // 场景8：小数据量的并行往往更慢——不要盲目 parallel()。
        List<Integer> tiny = List.of(1, 2, 3);
        System.out.println("场景8 小数据并行求和 = " + tiny.parallelStream().mapToInt(Integer::intValue).sum());
    }
}
