package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.DoubleSummaryStatistics;
import java.util.IntSummaryStatistics;
import java.util.LongSummaryStatistics;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.summarizingInt/Long/Double() —— 收集器（一次遍历得到全套统计）
 *
 * <p>【方法签名】
 *     Collector&lt;T, ?, IntSummaryStatistics&gt;    summarizingInt(ToIntFunction&lt;? super T&gt;)
 *     Collector&lt;T, ?, LongSummaryStatistics&gt;   summarizingLong(ToLongFunction&lt;? super T&gt;)
 *     Collector&lt;T, ?, DoubleSummaryStatistics&gt; summarizingDouble(ToDoubleFunction&lt;? super T&gt;)
 * </p>
 *
 * <p>【语义】
 *     把流中元素映射为数值后，一次性得到 count、sum、min、max、average 五项统计，
 *     结果封装在 XxxSummaryStatistics 对象中。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1.【一次遍历】这是它的核心价值：如果需要 5 个指标，逐个调用 5 个终端操作
 *        既不可能（流只能消费一次），也不必要。
 *     2. 空流的统计对象：count=0、sum=0、average=0.0，
 *        但 min 是 Integer.MAX_VALUE / Long.MAX_VALUE / Double.MAX_VALUE，
 *        max 是对应 MIN_VALUE —— 这些是"哨兵值"，使用前一定要检查 getCount() &gt; 0！
 *     3. 与 IntStream.summaryStatistics() 功能相同，区别是：
 *        本收集器可以直接作用于对象流（通过映射函数）。
 *     4. 作为 groupingBy 的 downstream 时，可为每个分组生成一份统计报告。
 *     5. summarizingDouble 内部使用补偿求和算法，精度优于朴素累加。
 * </p>
 *
 * <p>【典型用途】报表系统的一次性统计；按类别分组的聚合报表。</p>
 */
public class Summarizing {

    record Score(String subject, int value) {}

    public static void main(String[] args) {
        // 场景1：对象流直接统计。
        IntSummaryStatistics stats = Stream.of(85, 92, 78, 96)
                .collect(Collectors.summarizingInt(Integer::intValue));
        System.out.println("场景1 count=" + stats.getCount()
                + ", sum=" + stats.getSum()
                + ", min=" + stats.getMin()
                + ", max=" + stats.getMax()
                + ", avg=" + stats.getAverage());

        // 场景2：对象流提取字段统计。
        var scores = Stream.of(new Score("Math", 90), new Score("English", 80), new Score("Math", 100)).toList();
        IntSummaryStatistics byValue = scores.stream().collect(Collectors.summarizingInt(Score::value));
        System.out.println("场景2 分数统计 = " + byValue);

        // 场景3：作为 groupingBy 下游——每科一份统计报告。
        var bySubject = scores.stream().collect(Collectors.groupingBy(
                Score::subject,
                Collectors.summarizingInt(Score::value)
        ));
        System.out.println("场景3 按科目统计 = " + bySubject);

        // 场景4：空流的"哨兵值"陷阱——min/max 并非 0！
        IntSummaryStatistics empty = Stream.<Integer>empty().collect(Collectors.summarizingInt(i -> i));
        System.out.println("场景4 空流 count=" + empty.getCount()
                + ", min=" + empty.getMin() + ", max=" + empty.getMax());
        System.out.println("场景4 使用前应检查 count > 0 = " + (empty.getCount() > 0));

        // 场景5：summarizingLong / summarizingDouble。
        LongSummaryStatistics longStats = Stream.of(1L, 2L, 3L)
                .collect(Collectors.summarizingLong(Long::longValue));
        DoubleSummaryStatistics doubleStats = Stream.of(1.5, 2.5)
                .collect(Collectors.summarizingDouble(Double::doubleValue));
        System.out.println("场景5 long sum = " + longStats.getSum() + ", double avg = " + doubleStats.getAverage());

        // 场景6：与 IntStream.summaryStatistics() 对比（结果一致）。
        int[] values = {85, 92, 78, 96};
        IntSummaryStatistics fromIntStream = java.util.Arrays.stream(values).summaryStatistics();
        System.out.println("场景6 两种统计 sum = " + stats.getSum() + " / " + fromIntStream.getSum());
    }
}
