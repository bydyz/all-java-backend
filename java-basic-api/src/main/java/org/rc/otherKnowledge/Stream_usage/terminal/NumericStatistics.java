package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.IntSummaryStatistics;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * 基本类型流的数值聚合：sum() / average() / summaryStatistics()
 *
 * <p>【方法签名】
 *     int     IntStream.sum()            // long/long、double/double 同理
 *     double  IntStream.average()        // 返回 OptionalDouble
 *     OptionalInt    IntStream.min() / max()
 *     IntSummaryStatistics IntStream.summaryStatistics()
 *     // LongStream -> LongSummaryStatistics；DoubleStream -> DoubleSummaryStatistics
 * </p>
 *
 * <p>【语义】
 *     基本类型流（IntStream/LongStream/DoubleStream）提供专用的聚合终端操作，
 *     无装箱开销，且 summaryStatistics() 一次遍历就能拿到 count/min/max/sum/average。
 * </p>
 *
 * <p>【分类】终端操作 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. sum() 返回对应基本类型：IntStream.sum() 返回 int，数据过大可能溢出；
 *        需要大范围时用 mapToLong(...).sum()。
 *     2. average() 返回 OptionalDouble：空流时 orElse(0.0) 兜底。
 *     3. min()/max() 返回 OptionalInt/Long/Double，避免"用 0 表示无值"的歧义。
 *     4. summaryStatistics() 是"一次遍历、多项统计"的高效做法；
 *        不要为了统计 5 个指标调用 5 次终端操作（流也不能重复消费）。
 *     5. 对象流没有 sum()/average()，必须先 mapToInt/mapToLong/mapToDouble。
 *     6. Integer 溢出演示：直接对大 int 求和可能得到负数，应提升为 long。
 * </p>
 *
 * <p>【典型用途】报表统计（总数、总和、均值、最值）、评分汇总、金额统计。</p>
 */
public class NumericStatistics {

    record Score(String name, int value) {}

    public static void main(String[] args) {
        // 场景1：IntStream 的 sum/average/min/max。
        IntStream scores = IntStream.of(85, 92, 78, 96);
        // 注意：流只能消费一次，所以这里每次都重新创建流。
        System.out.println("场景1 sum = " + IntStream.of(85, 92, 78, 96).sum());     // 351
        System.out.println("场景1 average = " + IntStream.of(85, 92, 78, 96).average().orElse(0.0)); // 87.75
        System.out.println("场景1 min/max = " + IntStream.of(85, 92, 78, 96).min().orElse(0)
                + " / " + IntStream.of(85, 92, 78, 96).max().orElse(0)); // 78 / 96
        System.out.println("场景1 原始流未被使用（变量 scores 仅演示类型）= " + (scores != null));

        // 场景2：summaryStatistics 一次拿到全部指标。
        IntSummaryStatistics stats = IntStream.of(85, 92, 78, 96).summaryStatistics();
        System.out.println("场景2 统计: count=" + stats.getCount()
                + ", sum=" + stats.getSum()
                + ", min=" + stats.getMin()
                + ", max=" + stats.getMax()
                + ", average=" + stats.getAverage());

        // 场景3：对象流 -> mapToInt -> summaryStatistics（业务中最常见的写法）。
        java.util.List<Score> list = java.util.List.of(
                new Score("Alice", 90), new Score("Bob", 80), new Score("Cindy", 100)
        );
        IntSummaryStatistics scoreStats = list.stream()
                .mapToInt(Score::value)
                .summaryStatistics();
        System.out.println("场景3 分数统计: " + scoreStats.getCount() + "人, 平均" + scoreStats.getAverage());

        // 场景4：空流的聚合行为——sum=0，average 是 OptionalDouble.empty。
        System.out.println("场景4 空流 sum = " + IntStream.empty().sum()); // 0
        System.out.println("场景4 空流 average = " + IntStream.empty().average()); // OptionalDouble.empty
        System.out.println("场景4 空流统计 count = " + IntStream.empty().summaryStatistics().getCount()); // 0

        // 场景5：LongStream/DoubleStream 的同名方法。
        long longSum = LongStream.rangeClosed(1, 1_000_000).sum();
        double doubleAvg = DoubleStream.of(1.5, 2.5, 3.5).average().orElse(0.0);
        System.out.println("场景5 long 求和 = " + longSum + ", double 平均 = " + doubleAvg);

        // 场景6：int 溢出陷阱——用 long 流避免。
        int overflow = IntStream.of(Integer.MAX_VALUE, 1).sum();
        long safe = LongStream.of(Integer.MAX_VALUE, 1L).sum();
        System.out.println("场景6 int 溢出结果 = " + overflow + ", long 安全结果 = " + safe);

        // 场景7：Collectors 版本——summarizing 系列（对象流直接统计）。
        var collectingStats = Stream.of(new Score("A", 10), new Score("B", 20))
                .collect(java.util.stream.Collectors.summarizingInt(Score::value));
        System.out.println("场景7 summarizingInt = " + collectingStats);
    }
}
