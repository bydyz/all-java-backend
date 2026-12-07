package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/**
 * flatMapToInt / flatMapToLong / flatMapToDouble —— 扁平化为基本类型流
 *
 * <p>【方法签名】
 *     IntStream    flatMapToInt(Function&lt;? super T, ? extends IntStream&gt; mapper)
 *     LongStream   flatMapToLong(Function&lt;? super T, ? extends LongStream&gt; mapper)
 *     DoubleStream flatMapToDouble(Function&lt;? super T, ? extends DoubleStream&gt; mapper)
 * </p>
 *
 * <p>【语义】
 *     flatMap 的"基本类型流版本"：把每个元素映射成一个基本类型流，
 *     再把所有子流拼接成一个 IntStream/LongStream/DoubleStream，
 *     从而可以继续使用 sum()/average()/summaryStatistics() 等聚合方法。
 * </p>
 *
 * <p>【分类】中间操作 / 无状态 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 与 flatMap 一样，mapper 应返回流对象；JDK 会把返回的 null 当作空流处理，
 *        但应显式返回 IntStream.empty() / LongStream.empty() 等来表达"无元素"。
 *     2. 与 flatMap 的区别在于返回类型：
 *        flatMap  -> Stream&lt;R&gt;（对象流，有装箱）
 *        flatMapToInt -> IntStream（无装箱，能直接 sum）
 *     3. 适用场景：对象是"一组数字的容器"（如订单包含多个金额），
 *        要统计所有数字的总和/均值时。
 *     4. 拼接后子流的顺序被保留，且每个子流只会被消费一次。
 * </p>
 *
 * <p>【典型用途】汇总嵌套集合中的数值；展开字符串中的数字并求和；
 *    从多个对象中提取数值数组做统计。</p>
 */
public class FlatMapToPrimitive {

    record Order(int id, int[] amounts) {}

    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order(1, new int[]{100, 200}),
                new Order(2, new int[]{50}),
                new Order(3, new int[]{})
        );

        // 场景1：把每个订单的金额数组摊平为 IntStream，然后直接求和。
        int total = orders.stream()
                .flatMapToInt(o -> IntStream.of(o.amounts()))
                .sum();
        System.out.println("场景1 所有金额总和 = " + total); // 350

        // 场景2：摊平后统计（summaryStatistics 返回 IntSummaryStatistics）。
        var stats = orders.stream()
                .flatMapToInt(o -> IntStream.of(o.amounts()))
                .summaryStatistics();
        System.out.println("场景2 统计: count=" + stats.getCount()
                + ", sum=" + stats.getSum()
                + ", max=" + stats.getMax()
                + ", min=" + stats.getMin()
                + ", avg=" + stats.getAverage());

        // 场景3：字符串中提取数字并摊平求和。
        int digitSum = List.of("a1b2", "c3")
                .stream()
                .flatMapToInt(s -> s.chars().filter(Character::isDigit).map(c -> c - '0'))
                .sum();
        System.out.println("场景3 数字之和 = " + digitSum); // 1+2+3 = 6

        // 场景4：flatMapToLong / flatMapToDouble 用法相同。
        long longSum = orders.stream()
                // IntStream.asLongStream() 把每个 int 提升为 long，避免 of(int[]) 的重载歧义
                .flatMapToLong(o -> Arrays.stream(o.amounts()).asLongStream())
                .sum();
        System.out.println("场景4 LongStream 求和 = " + longSum); // 350

        double doubleSum = orders.stream()
                .flatMapToDouble(o -> Arrays.stream(o.amounts()).asDoubleStream())
                .sum();
        System.out.println("场景4 DoubleStream 求和 = " + doubleSum); // 350.0

        // 场景5：JDK 把 null 子流当作空流处理，求和为 0（不抛异常）。
        // 实际编码仍应显式返回 IntStream.empty()，避免隐晦行为。
        int sumFromNull = orders.stream().flatMapToInt(o -> null).sum();
        System.out.println("场景5 返回 null 被当作空流，求和 = " + sumFromNull); // 0
    }
}
