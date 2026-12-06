package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * forEach(Consumer) / forEachOrdered(Consumer) —— 终端操作（遍历）
 *
 * <p>【方法签名】
 *     void forEach(Consumer&lt;? super T&gt; action)
 *     void forEachOrdered(Consumer&lt;? super T&gt; action)
 * </p>
 *
 * <p>【语义】
 *     对每个元素执行 action。区别在并行流：
 *     - forEach：不保证执行顺序，允许并行以换取性能；
 *     - forEachOrdered：保证按流中元素的"遇见顺序"执行，并行时可能牺牲性能。
 * </p>
 *
 * <p>【分类】终端操作 / 非短路 / 返回 void。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. forEach 是"终端操作"：一旦调用，流被消费，不能再用。
 *     2. 它主要用来产生"副作用"（打印、写日志、发送通知）；
 *        如果要汇总结果，请用 collect/toList/reduce，而不是修改外部集合。
 *     3. 并行流中 forEach 修改非线程安全的外部集合会丢失数据或抛异常；
 *        forEachOrdered 虽保证顺序但仍需谨慎（主线程外执行）。
 *     4. 不要与 peek 混淆：
 *        peek 是中间操作（惰性、可继续链式），forEach 是终端操作（立即触发、无返回值）。
 *     5. forEach 不保证元素只被处理一次？——实际上每个元素恰好被 action 一次，
 *        但 action 抛出的异常会直接向外传播并终止流水线。
 * </p>
 *
 * <p>【典型用途】打印结果；逐个写日志；对每个元素执行外部调用（注意线程安全）。</p>
 */
public class ForEach {

    public static void main(String[] args) {
        List<String> items = List.of("A", "B", "C");

        // 场景1：顺序流 forEach，按遇到顺序执行。
        System.out.print("场景1 顺序 forEach: ");
        items.stream().forEach(s -> System.out.print(s + " "));
        System.out.println();

        // 场景2：方法引用写法（最常用）。
        System.out.println("场景2 方法引用:");
        items.stream().forEach(System.out::println);

        // 场景3：并行 forEach 不保证顺序——输出顺序可能是任意的。
        System.out.print("场景3 并行 forEach: ");
        IntStream.rangeClosed(1, 8).parallel().forEach(i -> System.out.print(i + " "));
        System.out.println();

        // 场景4：forEachOrdered 在并行流中仍保证顺序。
        System.out.print("场景4 并行 forEachOrdered: ");
        IntStream.rangeClosed(1, 8).parallel().forEachOrdered(i -> System.out.print(i + " "));
        System.out.println();

        // 场景5：错误示范——在并行 forEach 中修改普通 ArrayList，结果不可靠。
        List<Integer> unsafe = new ArrayList<>();
        IntStream.range(0, 1000).parallel().forEach(unsafe::add);
        System.out.println("场景5 非线程安全集合大小 = " + unsafe.size() + "（期望 1000，可能不等于）");

        // 场景6：正确做法——用 collect/toList 汇总结果，避免副作用。
        List<Integer> safe = IntStream.range(0, 1000).parallel().boxed().toList();
        System.out.println("场景6 归约结果大小 = " + safe.size()); // 1000

        // 场景7：流被消费后不可重复使用。
        Stream<String> consumed = Stream.of("x");
        consumed.forEach(System.out::print);
        try {
            consumed.forEach(System.out::print);
        } catch (IllegalStateException e) {
            System.out.println("\n场景7 重复使用抛异常: " + e.getClass().getSimpleName());
        }
    }
}
