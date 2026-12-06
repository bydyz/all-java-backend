package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.maxBy(Comparator) / Collectors.minBy(Comparator) —— 收集器（最值）
 *
 * <p>【方法签名】
 *     Collector&lt;T, ?, Optional&lt;T&gt;&gt; maxBy(Comparator&lt;? super T&gt; comparator)
 *     Collector&lt;T, ?, Optional&lt;T&gt;&gt; minBy(Comparator&lt;? super T&gt; comparator)
 * </p>
 *
 * <p>【语义】
 *     Stream.max()/min() 的收集器版本，返回 Optional&lt;T&gt;，
 *     主要价值在于可以作为 groupingBy/partitioningBy 的 downstream，
 *     求"每组的最值"。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 返回 Optional：空流或空分组时是 Optional.empty。
 *     2. 并列最值时返回哪个元素不确定（通常取先遇到的）。
 *     3. 比较器必须能处理流中可能出现的 null，否则 NPE。
 *     4. 与 Collectors.reducing(BinaryOperator.maxBy(comparator)) 等价，
 *        但 maxBy 可读性更好。
 *     5. 若只求整个流的最值，直接用 stream.max(comparator) 更简洁。
 * </p>
 *
 * <p>【典型用途】分组求每组最高分/最早时间/最大金额；分区后分别求最值。</p>
 */
public class MaxByMinBy {

    record Product(String category, String name, double price) {}

    public static void main(String[] args) {
        // 场景1：整个流求最大值（此时直接用 stream.max 更简洁，这里演示收集器）。
        Optional<String> max = Stream.of("a", "ccc", "bb")
                .collect(Collectors.maxBy(Comparator.comparingInt(String::length)));
        System.out.println("场景1 最长字符串 = " + max.orElse("N/A")); // ccc

        // 场景2：求最小值。
        int min = Stream.of(5, 2, 9)
                .collect(Collectors.minBy(Comparator.naturalOrder()))
                .orElse(0);
        System.out.println("场景2 最小值 = " + min); // 2

        // 场景3：作为 groupingBy 下游——每类商品中最贵的。
        List<Product> products = List.of(
                new Product("电子", "手机", 3999),
                new Product("电子", "耳机", 999),
                new Product("食品", "苹果", 20)
        );
        var mostExpensiveByCategory = products.stream().collect(Collectors.groupingBy(
                Product::category,
                Collectors.maxBy(Comparator.comparingDouble(Product::price))
        ));
        System.out.println("场景3 各类最贵 = " + mostExpensiveByCategory);

        // 场景4：作为 partitioningBy 下游——两组分别求最小。
        var minByParity = Stream.of(3, 1, 4, 2)
                .collect(Collectors.partitioningBy(
                        n -> n % 2 == 0,
                        Collectors.minBy(Comparator.naturalOrder())
                ));
        System.out.println("场景4 偶数最小值 = " + minByParity.get(true).orElse(0));   // 2
        System.out.println("场景4 奇数最小值 = " + minByParity.get(false).orElse(0));  // 1

        // 场景5：空流返回 Optional.empty。
        System.out.println("场景5 空流 = " + Stream.<Integer>empty()
                .collect(Collectors.maxBy(Comparator.naturalOrder()))); // Optional.empty

        // 场景6：与 reducing 的等价实现。
        Optional<Integer> byReducing = Stream.of(1, 7, 3)
                .collect(Collectors.reducing((a, b) -> a > b ? a : b));
        System.out.println("场景6 reducing 版最大值 = " + byReducing.orElse(0)); // 7
    }
}
