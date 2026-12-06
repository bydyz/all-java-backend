package org.rc.otherKnowledge.Stream_usage.create;

import java.util.stream.Stream;

/**
 * Stream.ofNullable(T t) —— 创建流（Java 9 新增）
 *
 * <p>【方法签名】static &lt;T&gt; Stream&lt;T&gt; ofNullable(T t)</p>
 *
 * <p>【语义】
 *     如果 t 非 null，返回"恰好包含 t 一个元素"的流；
 *     如果 t 为 null，返回空流 Stream.empty()。
 *     可以把它理解为：Stream.of(t) 的 null 安全版本。
 * </p>
 *
 * <p>【与 Stream.of 的对比】
 *     Stream.of((String) null)      -> 包含 1 个 null 元素的流（count() == 1）
 *     Stream.ofNullable((String) null) -> 空流（count() == 0）
 *     这是本章节最核心的区别，很多 NPE 问题可以通过它一行解决。
 * </p>
 *
 * <p>【典型用途】
 *     1. 把"可能为 null 的单个值"接入 Stream 流水线，省掉 if (x != null) 分支。
 *     2. flatMap 中把"可选元素"摊平：stream.flatMap(x -&gt; Stream.ofNullable(x.getChild()))。
 * </p>
 *
 * <p>【注意】它只处理"单个元素为 null"的场景；
 *    如果整个集合引用可能为 null，需要先自行判空，或用 Optional.ofNullable(list).orElseGet(List::of)。</p>
 */
public class OfNullable {

    public static void main(String[] args) {
        // 场景1：非 null -> 单元素流。
        Stream<String> nonNull = Stream.ofNullable("hello");
        System.out.println("场景1 count = " + nonNull.count()); // 1

        // 场景2：null -> 空流，不会抛 NPE，也不会产生 null 元素。
        String value = null;
        Stream<String> fromNull = Stream.ofNullable(value);
        System.out.println("场景2 count = " + fromNull.count()); // 0

        // 场景3：与 Stream.of 的差异演示。
        System.out.println("场景3 Stream.of(null).count() = " + Stream.of((String) null).count());           // 1
        System.out.println("场景3 Stream.ofNullable(null).count() = " + Stream.ofNullable((String) null).count()); // 0

        // 场景4：实战——把可能为 null 的对象字段摊平到流中，避免 null 污染下游 map。
        record Order(String couponCode) {}
        Order orderWithCoupon = new Order("SAVE10");
        Order orderWithoutCoupon = new Order(null);

        // flatMap 要求返回 Stream，ofNullable 让"没有优惠券"自然变成"没有元素"。
        long couponCount = Stream.of(orderWithCoupon, orderWithoutCoupon)
                .flatMap(o -> Stream.ofNullable(o.couponCode()))
                .count();
        System.out.println("场景4 非空优惠券数量 = " + couponCount); // 1

        // 场景5：如果不用 ofNullable，flatMap 返回 null 会直接触发 NullPointerException。
        try {
            Stream.of(orderWithoutCoupon)
                    .flatMap(o -> o.couponCode() == null ? null : Stream.of(o.couponCode()))
                    .count();
        } catch (NullPointerException e) {
            System.out.println("场景5 flatMap 返回 null 会抛: " + e.getClass().getSimpleName());
        }
    }
}
