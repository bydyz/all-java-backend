package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * parallel() / sequential() / isParallel() —— 切换流的执行模式（BaseStream 方法）
 *
 * <p>【方法签名】
 *     Stream&lt;T&gt;  parallel()      // 返回"并行"模式的等价流
 *     Stream&lt;T&gt;  sequential()    // 返回"顺序"模式的等价流
 *     boolean      isParallel()    // 查询当前流是否为并行模式
 * </p>
 *
 * <p>【语义】
 *     parallel() 并不会立即启动多线程，只是给流打上"并行"标记；
 *     真正的并行执行发生在终端操作时，底层由 ForkJoinPool.commonPool() 拆分任务。
 *     这两个方法返回的是"新流"（或把自身标记翻转后返回），
 *     对已消费的流调用会抛 IllegalStateException。
 * </p>
 *
 * <p>【分类】中间操作 / 无状态 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1.【最后一次设置生效】一条链上多次调用 parallel()/sequential()，
 *        以最后一次为准：stream.parallel().sequential() 最终是顺序流。
 *     2.【并行不总是更快】数据量小、操作很轻、有状态操作（sorted/distinct）
 *        或依赖顺序的操作都会让并行得不偿失，甚至更慢。
 *     3.【公共线程池】parallelStream()/parallel() 默认使用 ForkJoinPool.commonPool()，
 *        线程数 = CPU 核数 - 1。如果任务中有阻塞 IO，可能拖垮整个公共池。
 *     4.【副作用不安全】并行流中修改非线程安全的共享集合/变量会产生竞态；
 *        应使用 collect/toList 归约结果，或使用线程安全容器/Atomic 类。
 *     5.【顺序保证】forEach 在并行流中不保证顺序；forEachOrdered 保证 encounter order。
 *     6.【无限流】并行 + 无限流 + limit 通常性能很差，因为需要协调各分片。
 * </p>
 */
public class ParallelAndSequential {

    public static void main(String[] args) {
        // 场景1：isParallel 查询执行模式；数据源默认创建顺序流。
        Stream<Integer> seq = Stream.of(1, 2, 3);
        System.out.println("场景1 默认是否并行 = " + seq.isParallel()); // false

        // 场景2：parallel() 返回新的并行流；终端操作时才真正并行。
        Stream<Integer> par = Stream.of(1, 2, 3).parallel();
        System.out.println("场景2 parallel 后 = " + par.isParallel()); // true

        // 场景3：多次切换以最后一次为准。
        Stream<Integer> lastWins = Stream.of(1, 2, 3).parallel().sequential();
        System.out.println("场景3 最后一次是 sequential = " + lastWins.isParallel()); // false

        // 场景4：parallelStream() 是集合的快捷入口，等价于 stream().parallel()。
        List<Integer> list = List.of(1, 2, 3, 4, 5);
        boolean fromCollection = list.parallelStream().isParallel();
        System.out.println("场景4 parallelStream = " + fromCollection); // true

        // 场景5：并行流计算结果正确（无副作用时），注意输出顺序可能不同。
        long sum = list.parallelStream().mapToLong(i -> i * 2L).sum();
        System.out.println("场景5 并行求和 = " + sum); // 30

        // 场景6：forEach 在并行流中不保证顺序；forEachOrdered 保证顺序。
        System.out.print("场景6 并行 forEach: ");
        list.parallelStream().forEach(i -> System.out.print(i + " "));
        System.out.println();
        System.out.print("场景6 并行 forEachOrdered: ");
        list.parallelStream().forEachOrdered(i -> System.out.print(i + " "));
        System.out.println();

        // 场景7：并行流的典型陷阱——非线程安全的累加器会丢失更新。
        // 这里用顺序流演示正确写法：始终用 collect/reduce 汇总，而不是修改外部变量。
        int[] unsafe = {0};
        list.parallelStream().forEach(i -> unsafe[0]++); // 竞态，结果不可靠
        long safe = LongStream.rangeClosed(1, 5).parallel().sum();
        System.out.println("场景7 归约结果（安全） = " + safe); // 15

        // 场景8：小数据量下并行通常更慢——实际项目中应基于压测决定。
        long t0 = System.nanoTime();
        Stream.of(1, 2, 3).parallel().map(i -> i * 2).count();
        long t1 = System.nanoTime();
        System.out.println("场景8 并行小数据耗时(ns) = " + (t1 - t0) + "（仅示意，不代表性能结论）");
    }
}
