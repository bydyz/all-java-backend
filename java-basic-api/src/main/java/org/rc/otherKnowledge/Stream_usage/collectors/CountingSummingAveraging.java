package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.counting() / summingXxx() / averagingXxx() —— 收集器（计数、求和、求均值）
 *
 * <p>【方法签名】（Xxx 可为 Int / Long / Double）
 *     Collector&lt;T, ?, Long&gt;   counting()
 *     Collector&lt;T, ?, Integer&gt; summingInt(ToIntFunction&lt;? super T&gt;)
 *     Collector&lt;T, ?, Long&gt;    summingLong(ToLongFunction&lt;? super T&gt;)
 *     Collector&lt;T, ?, Double&gt;  summingDouble(ToDoubleFunction&lt;? super T&gt;)
 *     Collector&lt;T, ?, Double&gt;  averagingInt(ToIntFunction&lt;? super T&gt;)
 *     ... averagingLong / averagingDouble
 * </p>
 *
 * <p>【语义】
 *     这些是"数值聚合"收集器。它们最常见的用途是作为 groupingBy/partitioningBy 的
 *     downstream，实现 SQL 风格的 "GROUP BY + SUM/AVG/COUNT"。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. counting() 等价于 stream.count()，但作为收集器可嵌入分组。
 *     2. summingInt 返回 int，数据大时可能溢出；大数用 summingLong。
 *     3. averagingXxx 返回 double；空流下作为独立收集器返回 0.0。
 *     4. 对象流必须先提供 ToXxxFunction 提取数值；
 *        若只需要单一聚合，用 mapToXxx().sum() 更直接。
 *     5. 一次要 count/sum/min/max/avg 五个指标，请用 summarizingXxx
 *        （一次遍历），不要串联多个收集器。
 *     6. 浮点求和存在精度误差（Double 的补偿求和实现已尽量缓解）。
 * </p>
 */
public class CountingSummingAveraging {

    record Order(String category, int amount, double weight) {}

    public static void main(String[] args) {
        // 场景1：counting 等价于 count()。
        System.out.println("场景1 counting = " + Stream.of("a", "b", "c")
                .collect(Collectors.counting())); // 3

        // 场景2：summingInt 求和。
        int sum = Stream.of(1, 2, 3, 4).collect(Collectors.summingInt(Integer::intValue));
        System.out.println("场景2 summingInt = " + sum); // 10

        // 场景3：summingLong 避免溢出。
        long longSum = Stream.of(Integer.MAX_VALUE, 1)
                .collect(Collectors.summingLong(i -> (long) i));
        System.out.println("场景3 summingLong = " + longSum); // 2147483648

        // 场景4：averagingDouble 求均值。
        double avg = Stream.of(1.5, 2.5, 3.5).collect(Collectors.averagingDouble(Double::doubleValue));
        System.out.println("场景4 averagingDouble = " + avg); // 2.5

        // 场景5：作为 groupingBy 的下游——SQL 风格聚合（最常用的组合）。
        var orders = Stream.of(
                new Order("A", 100, 1.0),
                new Order("A", 200, 2.0),
                new Order("B", 50, 0.5)
        ).toList();

        var report = orders.stream().collect(Collectors.groupingBy(
                Order::category,
                Collectors.summingInt(Order::amount)
        ));
        System.out.println("场景5 分类销售额 = " + report); // {A=300, B=50}

        // 场景6：count + 平均值同时统计，用两个分组收集（此处演示组合方式）。
        var avgByCategory = orders.stream().collect(Collectors.groupingBy(
                Order::category,
                Collectors.averagingInt(Order::amount)
        ));
        System.out.println("场景6 分类平均额 = " + avgByCategory); // {A=150.0, B=50.0}

        // 场景7：空流的统计结果。
        System.out.println("场景7 空流 counting = " + Stream.<Integer>empty().collect(Collectors.counting())); // 0
        System.out.println("场景7 空流 averaging = " + Stream.<Integer>empty().collect(Collectors.averagingInt(i -> i))); // 0.0
    }
}
