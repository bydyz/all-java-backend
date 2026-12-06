package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * collect(...) —— 终端操作（收集：把流汇总到容器或结果中）
 *
 * <p>【方法签名】两个重载
 *     &lt;R&gt; R collect(Collector&lt;? super T, A, R&gt; collector)  // 常用，配合 Collectors 工具类
 *     &lt;R&gt; R collect(Supplier&lt;R&gt; supplier,
 *                   BiConsumer&lt;R, ? super T&gt; accumulator,
 *                   BiConsumer&lt;R, R&gt; combiner)                 // 手写三要素版本
 * </p>
 *
 * <p>【语义】
 *     Collector 把"如何收集"拆成四个要素：
 *     supplier（创建容器）、accumulator（往容器加元素）、
 *     combiner（并行时合并容器）、finisher（最终转换，可选）。
 *     Collectors 工具类提供了大量现成实现（toList/toSet/toMap/groupingBy 等）。
 * </p>
 *
 * <p>【分类】终端操作 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. collect 是最灵活的终端操作，几乎可以生成任何结果结构；
 *        Java 16+ 的简单场景可以用 stream.toList() 代替 collect(Collectors.toList())。
 *     2. Collectors.toList() 返回的是可变 ArrayList（通常）；
 *        stream.toList() 返回的是不可修改列表，二者不一样。
 *     3. 并行流中，collect 会创建多个容器再合并，因此容器必须能被正确合并；
 *        手写版本必须提供正确的 combiner。
 *     4. Collector 的三类型参数 &lt;T, A, R&gt;：
 *        T = 流元素类型，A = 中间累积容器类型，R = 最终结果类型。
 *        例如 groupingBy 的 A 是 Map&lt;K, List&lt;T&gt;&gt;，R 也是它。
 *     5. 同一个流只能 collect 一次；要生成多个不同结果，需要用 tee 或多次创建流。
 * </p>
 *
 * <p>【典型用途】收集到 List/Set/Map；分组统计；字符串拼接；自定义汇总对象。</p>
 */
public class Collect {

    public static void main(String[] args) {
        Stream<String> names = Stream.of("Alice", "Bob", "Charlie", "Alice");

        // 场景1：最常用——Collectors.toList()，返回可变 List。
        List<String> list = names.collect(Collectors.toList());
        System.out.println("场景1 List = " + list);

        // 场景2：Collectors.toSet()，去重且无序。
        Set<String> set = Stream.of("a", "b", "a").collect(Collectors.toSet());
        System.out.println("场景2 Set = " + set);

        // 场景3：Collectors.joining()，高效字符串拼接。
        String joined = Stream.of("a", "b", "c").collect(Collectors.joining(" | "));
        System.out.println("场景3 joining = " + joined);

        // 场景4：Collectors.counting()，等价于 count()。
        long count = Stream.of(1, 2, 3).collect(Collectors.counting());
        System.out.println("场景4 counting = " + count);

        // 场景5：三参数手写版本——演示 supplier/accumulator/combiner 三要素。
        // 效果等价于 collect(Collectors.toList())，但可以看到底层原理。
        List<Integer> manual = Stream.of(1, 2, 3).collect(
                ArrayList::new,            // supplier：创建容器
                List::add,                 // accumulator：把元素加入容器
                List::addAll               // combiner：并行时合并两个容器
        );
        System.out.println("场景5 手写 collect = " + manual);

        // 场景6：Java 16+ 的 stream.toList() 返回不可修改列表。
        List<String> immutable = Stream.of("x", "y").toList();
        try {
            immutable.add("z");
        } catch (UnsupportedOperationException e) {
            System.out.println("场景6 toList() 不可修改: " + e.getClass().getSimpleName());
        }
        // 对比：Collectors.toList() 的结果可修改
        List<String> mutable = Stream.of("x").collect(Collectors.toList());
        mutable.add("z");
        System.out.println("场景6 Collectors.toList() 可修改 = " + mutable);
    }
}
