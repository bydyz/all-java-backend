package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * min(Comparator) / max(Comparator) —— 终端操作（最值）
 *
 * <p>【方法签名】
 *     Optional&lt;T&gt; min(Comparator&lt;? super T&gt; comparator)
 *     Optional&lt;T&gt; max(Comparator&lt;? super T&gt; comparator)
 * </p>
 *
 * <p>【语义】
 *     按给定比较器返回流中最小/最大的元素。
 *     返回 Optional：空流时是 Optional.empty()，不会抛异常。
 * </p>
 *
 * <p>【分类】终端操作 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 必须传入 Comparator（对象流没有自然排序的 min/max 重载）；
 *        自然排序用 Comparator.naturalOrder()。
 *     2. 如果存在多个"并列最大/最小"的元素，返回哪一个没有保证
 *        （JDK 实现里通常取第一个遇到的，但不要依赖）。
 *     3. 源流无序时结果仍是确定的最值，但"并列时取谁"不确定。
 *     4. 与 sorted().findFirst() 相比，min/max 通常更高效（一次遍历 O(n)，
 *        而排序是 O(n log n)），并且有并行优化。
 *     5. 基本类型流有专用的 min()/max()（无参），返回 OptionalInt/OptionalLong/OptionalDouble。
 *     6. 比较器要显式处理 null：求最大值时用 nullsFirst（把 null 视为最小），
 *        若用 nullsLast 则 null 被视为"最大"，max() 可能返回 null，
 *        而 Stream.max 内部用 Optional.of(结果)，会抛 NullPointerException。
 * </p>
 *
 * <p>【典型用途】取最高分学生、最近订单、最大金额、最早/最晚时间。</p>
 */
public class MinAndMax {

    record Product(String name, double price) {}

    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 2, 9, 1, 7);

        // 场景1：对象流求最小值，必须传 Comparator。
        Optional<Integer> min = numbers.stream().min(Comparator.naturalOrder());
        System.out.println("场景1 最小值 = " + min.orElse(0)); // 1

        // 场景2：求最大值。
        int max = numbers.stream().max(Comparator.naturalOrder()).orElse(0);
        System.out.println("场景2 最大值 = " + max); // 9

        // 场景3：按对象字段求最值——最贵的商品。
        List<Product> products = List.of(
                new Product("A", 99.9),
                new Product("B", 199.9),
                new Product("C", 49.9)
        );
        Product mostExpensive = products.stream()
                .max(Comparator.comparingDouble(Product::price))
                .orElseThrow();
        System.out.println("场景3 最贵商品 = " + mostExpensive); // B,199.9

        // 场景4：min/max vs sorted().findFirst()——结果相同，但 min/max 更高效。
        int byMin = numbers.stream().min(Comparator.naturalOrder()).orElse(0);
        int bySorted = numbers.stream().sorted().findFirst().orElse(0);
        System.out.println("场景4 两种写法 = " + byMin + " / " + bySorted); // 1 / 1

        // 场景5：空流返回 Optional.empty。
        System.out.println("场景5 空流 max = " + Stream.<Integer>empty().max(Comparator.naturalOrder()));

        // 场景6：基本类型流有专用无参 min/max，返回 OptionalInt。
        var intMax = numbers.stream().mapToInt(Integer::intValue).max();
        System.out.println("场景6 OptionalInt.max = " + intMax.orElse(0)); // 9

        // 场景7：比较器要显式处理 null。注意 nullsLast 把 null 当作"最大"，
        // 用它求 max 时结果可能就是 null，而 Stream.max 内部用 Optional.of(结果)，
        // 因此会抛 NullPointerException——这是个很容易踩的坑。
        List<String> withNull = java.util.Arrays.asList("b", null, "a");
        String last = withNull.stream()
                .max(Comparator.nullsFirst(Comparator.naturalOrder())) // null 视为最小，max 会忽略它
                .orElse("N/A");
        System.out.println("场景7 含 null 求最大 = " + last); // b
        try {
            withNull.stream().max(Comparator.nullsLast(Comparator.naturalOrder()));
        } catch (NullPointerException e) {
            System.out.println("场景7 nullsLast + max 抛异常: " + e.getClass().getSimpleName());
        }
    }
}
