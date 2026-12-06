package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Collectors.teeing(downstream1, downstream2, merger) —— 收集器（Java 12 新增，一次收集两个结果）
 *
 * <p>【方法签名】
 *     static &lt;T, R1, R2, R&gt; Collector&lt;T, ?, R&gt; teeing(
 *         Collector&lt;? super T, ?, R1&gt; downstream1,
 *         Collector&lt;? super T, ?, R2&gt; downstream2,
 *         BiFunction&lt;? super R1, ? super R2, R&gt; merger)
 * </p>
 *
 * <p>【语义】
 *     把流同时交给两个下游收集器处理，最后用 merger 把两个结果合并成一个。
 *     "tee" 取自管道三通：一份输入，两路处理，最后汇合。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 底层只遍历一次流，但会同时维护两个收集器的累积状态；
 *        适合需要"同一批数据的两种统计"的场景。
 *     2. 两个下游收集器必须都是"非短路"的（普通 Collectors 都满足）。
 *     3. merger 接收 (R1 结果, R2 结果)，返回最终 R；
 *        返回一个新的记录/对象可以让结果更有语义。
 *     4. 与"创建两个流分别统计"相比，teeing 不会重复消费流，
 *        也不会重复执行中间操作。
 *     5. Java 12 新增，JDK 11 及以下无法使用。
 * </p>
 *
 * <p>【典型用途】同时求最小值与最大值；同时统计数量与总和（算平均）；
 *    把"奇数/偶数"两路结果合并到同一对象。</p>
 */
public class Teeing {

    record RangeResult(int min, int max) {}
    record Stats(long count, int sum, double avg) {}

    public static void main(String[] args) {
        // 场景1：一次收集同时得到最小值和最大值。
        RangeResult range = IntStream.of(5, 2, 9, 1).boxed()
                .collect(Collectors.teeing(
                        Collectors.minBy(Comparator.<Integer>naturalOrder()),
                        Collectors.maxBy(Comparator.<Integer>naturalOrder()),
                        (min, max) -> new RangeResult(min.orElse(0), max.orElse(0))
                ));
        System.out.println("场景1 min/max = " + range); // RangeResult[min=1, max=9]

        // 场景2：count + sum -> 平均值（一次遍历）。
        Stats stats = IntStream.rangeClosed(1, 10).boxed()
                .collect(Collectors.teeing(
                        Collectors.counting(),
                        Collectors.summingInt(Integer::intValue),
                        (count, sum) -> new Stats(count, sum, (double) sum / count)
                ));
        System.out.println("场景2 统计 = " + stats); // count=10, sum=55, avg=5.5

        // 场景3：两个下游分别是 toList 和 joining，得到不同视角的结果。
        String summary = Stream.of("a", "b", "c")
                .collect(Collectors.teeing(
                        Collectors.toList(),
                        Collectors.joining("-"),
                        (list, joined) -> "list=" + list + ", joined=" + joined
                ));
        System.out.println("场景3 双路结果 = " + summary);

        // 场景4：分组后使用 teeing——每组同时统计人数与薪资总和。
        record Employee(String dept, int salary) {}
        var employees = Stream.of(
                new Employee("A", 100), new Employee("A", 200), new Employee("B", 50)
        ).toList();
        var byDept = employees.stream().collect(Collectors.groupingBy(
                Employee::dept,
                Collectors.teeing(
                        Collectors.counting(),
                        Collectors.summingInt(Employee::salary),
                        (count, sum) -> count + "人/" + sum + "元"
                )
        ));
        System.out.println("场景4 分组统计 = " + byDept); // {A=2人/300元, B=1人/50元}

        // 场景5：空流下两个下游各自返回中性值，merger 需要注意除零等问题。
        Stats emptyStats = IntStream.<Integer>empty().boxed()
                .collect(Collectors.teeing(
                        Collectors.counting(),
                        Collectors.summingInt(Integer::intValue),
                        (count, sum) -> new Stats(count, sum, count == 0 ? 0.0 : (double) sum / count)
                ));
        System.out.println("场景5 空流统计 = " + emptyStats);
    }
}
