package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.stream.Stream;

/**
 * Stream#flatMap(Function&lt;? super T, ? extends Stream&lt;? extends R&gt;&gt; mapper) —— 中间操作（扁平化映射）
 *
 * <p>【方法签名】
 *     &lt;R&gt; Stream&lt;R&gt; flatMap(Function&lt;? super T, ? extends Stream&lt;? extends R&gt;&gt; mapper)
 * </p>
 *
 * <p>【语义】
 *     两步合一：先像 map 一样把每个元素映射成一个 Stream，
 *     再把所有子 Stream "摊平"拼接成一个流。
 *     即：Stream&lt;Stream&lt;R&gt;&gt; -> Stream&lt;R&gt;。
 *     它是"一对多"转换：输入 N 个元素，输出元素个数可以任意。
 * </p>
 *
 * <p>【分类】中间操作 / 无状态 / 非短路。</p>
 *
 * <p>【与 map 的对比】
 *     map(s -&gt; Arrays.stream(s.split(",")))   -> Stream&lt;Stream&lt;String&gt;&gt;（嵌套）
 *     flatMap(s -&gt; Arrays.stream(s.split(","))) -> Stream&lt;String&gt;（摊平）
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. mapper 应返回 Stream；返回 null 时 JDK 会把它当作空流处理（不会抛 NPE），
 *        但这属于容错行为，代码里仍应显式返回 Stream.empty() 或 Stream.ofNullable(x)，
 *        以表达"没有元素"的意图并保证跨版本/跨实现的稳定性。
 *     2. 子流的顺序被保留：按外层元素顺序依次拼接各子流。
 *     3. flatMap 会消费子流：传入的子流在 flatMap 之后不应再被使用。
 *     4. 不要滥用：只是简单一对一转换时用 map；只有"一对多/摊平嵌套"时才用 flatMap。
 *     5. 性能：每个元素都会创建一个子流对象，嵌套很深时开销不小；
 *        能用循环/单次 split 解决的场景不必强行 flatMap。
 * </p>
 *
 * <p>【典型用途】展开 List&lt;List&lt;T&gt;&gt;；按分隔符切分字符串并摊平；
 *     "过滤 + 摊平"可能为空的关联对象（Stream.ofNullable）。</p>
 */
public class FlatMap {

    public static void main(String[] args) {
        // 场景1：摊平嵌套集合——List<List<String>> -> List<String>。
        List<List<String>> nested = List.of(
                List.of("a", "b"),
                List.of("c", "d")
        );
        List<String> flat = nested.stream()
                .flatMap(List::stream)  // 每个 List 变成一个 Stream，再拼接
                .toList();
        System.out.println("场景1 摊平结果 = " + flat); // [a, b, c, d]

        // 场景2：字符串按分隔符切分后摊平——一对多转换。
        List<String> words = Stream.of("Java,Stream", "flatMap,demo")
                .flatMap(s -> Stream.of(s.split(",")))
                .toList();
        System.out.println("场景2 切分摊平 = " + words); // [Java, Stream, flatMap, demo]

        // 场景3：配合 ofNullable 处理"可能为空的关联对象"。
        record Order(String id, List<String> items) {}
        List<Order> orders = List.of(
                new Order("O1", List.of("apple", "banana")),
                new Order("O2", List.of()),
                new Order("O3", null)
        );
        List<String> allItems = orders.stream()
                .flatMap(o -> o.items() == null ? Stream.empty() : o.items().stream())
                .toList();
        System.out.println("场景3 全部商品 = " + allItems); // [apple, banana]

        // 场景4：JDK 17 中 mapper 返回 null 会被当作空流处理，不会抛异常。
        // 但仍建议显式写 Stream.empty()，不要依赖这种容错行为。
        List<String> nullMapped = Stream.<String>of("a", "b")
                .<String>flatMap(s -> null)
                .toList();
        System.out.println("场景4 返回 null 被当作空流 = " + nullMapped); // []

        // 场景5：flatMap 后面还能继续接 filter/map，形成完整流水线。
        List<Integer> lengths = nested.stream()
                .flatMap(List::stream)
                .filter(s -> !s.isEmpty())
                .map(String::toUpperCase)
                .map(String::length)
                .toList();
        System.out.println("场景5 后续流水线 = " + lengths); // [1, 1, 1, 1]

        // 场景6：对比 map 的嵌套结果，理解"扁平化"的价值。
        List<Stream<String>> nestedStreams = Stream.of("a,b", "c,d")
                .map(s -> Stream.of(s.split(",")))
                .toList();
        System.out.println("场景6 map 得到流数量 = " + nestedStreams.size()); // 2（每个是子流）
    }
}
