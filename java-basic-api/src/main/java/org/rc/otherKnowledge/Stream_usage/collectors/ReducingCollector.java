package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.reducing(...) —— 收集器（归约）
 *
 * <p>【方法签名】三个重载
 *     Collector&lt;T, ?, Optional&lt;T&gt;&gt; reducing(BinaryOperator&lt;T&gt; op)
 *     Collector&lt;T, ?, T&gt;             reducing(T identity, BinaryOperator&lt;T&gt; op)
 *     Collector&lt;T, ?, U&gt;             reducing(U identity, Function&lt;? super T, U&gt; mapper,
 *                                           BinaryOperator&lt;U&gt; op)
 * </p>
 *
 * <p>【语义】
 *     Stream.reduce() 的收集器版本，可以在 groupingBy 中作为下游使用，
 *     实现"每组归约为一个值"。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 三参数版本相当于先 map(mapper) 再 reduce(identity, op)，
 *        但只遍历一次，且能嵌入分组。
 *     2. 无初值版本返回 Optional；空流时是 Optional.empty。
 *     3. accumulator 必须满足结合律，否则并行结果不可靠（与 Stream.reduce 同理）。
 *     4. 【性能提示】对简单求和/求最值，优先使用专用的 summingInt/maxBy 等收集器，
 *        它们内部有优化且语义更清晰；reducing 适合自定义聚合逻辑。
 *     5. BinaryOperator 的 (a, b) -&gt; a 表示"保留先来的"，(a, b) -&gt; b 表示"后来的覆盖"。
 * </p>
 *
 * <p>【典型用途】分组后自定义聚合（拼接、复合指标、复杂对象合并）。</p>
 */
public class ReducingCollector {

    record Sale(String region, int amount) {}

    public static void main(String[] args) {
        // 场景1：有初值版本——求和。
        int sum = Stream.of(1, 2, 3, 4)
                .collect(Collectors.reducing(0, Integer::sum));
        System.out.println("场景1 求和 = " + sum); // 10

        // 场景2：无初值版本——返回 Optional。
        Optional<Integer> max = Stream.of(1, 9, 3)
                .collect(Collectors.reducing(Integer::max));
        System.out.println("场景2 最大值 = " + max.orElse(0)); // 9

        // 场景3：三参数版本——先映射再归约（等价于 map + reduce，但能嵌入分组）。
        String joined = Stream.of("a", "b", "c")
                .collect(Collectors.reducing("", s -> s.toUpperCase(), (a, b) -> a + b));
        System.out.println("场景3 映射后拼接 = " + joined); // ABC

        // 场景4：作为 groupingBy 下游——每组求和。
        var sales = Stream.of(
                new Sale("华东", 100), new Sale("华东", 200), new Sale("华南", 50)
        ).toList();
        var sumByRegion = sales.stream().collect(Collectors.groupingBy(
                Sale::region,
                Collectors.reducing(0, Sale::amount, Integer::sum)
        ));
        System.out.println("场景4 各区域销售额 = " + sumByRegion); // {华东=300, 华南=50}

        // 场景5：自定义聚合——每组保留最大金额。
        var maxByRegion = sales.stream().collect(Collectors.groupingBy(
                Sale::region,
                Collectors.reducing((a, b) -> a.amount() >= b.amount() ? a : b)
        ));
        System.out.println("场景5 各区域最大订单 = " + maxByRegion);

        // 场景6：空流行为。
        System.out.println("场景6 空流有初值 = " + Stream.<Integer>empty().collect(Collectors.reducing(0, Integer::sum)));
        System.out.println("场景6 空流无初值 = " + Stream.<Integer>empty().collect(Collectors.reducing(Integer::sum)));

        // 场景7：与 Stream.reduce 对比——单独使用时两者结果相同。
        int byStream = Stream.of(1, 2, 3).reduce(0, Integer::sum);
        int byCollector = Stream.of(1, 2, 3).collect(Collectors.reducing(0, Integer::sum));
        System.out.println("场景7 两种写法 = " + byStream + " / " + byCollector);
    }
}
