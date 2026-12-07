package org.rc.otherKnowledge.Stream_usage.create;

import java.util.stream.Stream;

/**
 * Stream.concat(Stream&lt;? extends T&gt; a, Stream&lt;? extends T&gt; b) —— 创建流（合并两个流）
 *
 * <p>【方法签名】
 *     static &lt;T&gt; Stream&lt;T&gt; concat(Stream&lt;? extends T&gt; a, Stream&lt;? extends T&gt; b)
 * </p>
 *
 * <p>【语义】
 *     把两个流"首尾相接"拼成一个新流：先完全消费 a 的元素，再消费 b 的元素。
 *     返回流的长度 = a.length + b.length；顺序严格保持 a 在前、b 在后。
 * </p>
 *
 * <p>【关键细节】
 *     1. 如果 a 是无限流，b 永远不会被消费——拼接顺序非常重要。
 *        concat(无限流, 有限流) 在终端操作中第二个流不可达。
 *     2. 如果 a 或 b 任一是并行流，concat 的结果也是并行流
 *        （源码：StreamSupport.stream(split, a.isParallel() || b.isParallel())）。
 *        拼接后的元素顺序仍然保持 a 在前、b 在后。
 *     3. 参数不能为 null，否则立即抛 NullPointerException。
 *     4. 两个流的元素类型必须能推断出公共父类型：
 *        concat(Stream&lt;Integer&gt;, Stream&lt;Double&gt;) 得到 Stream&lt;Number&gt;。
 *     5. concat 是"浅合并"，不会去重；需要去重请接 distinct()。
 *     6. 合并的是流对象本身；被传入的两个流在 concat 后不应再单独使用
 *        （流只能消费一次）。
 * </p>
 *
 * <p>【典型用途】合并两段分页数据；把"固定前缀 + 动态数据"拼成一个流；
 *    在递归/分组逻辑中拼接子流。</p>
 */
public class Concat {

    public static void main(String[] args) {
        // 场景1：两个有限流按顺序拼接。
        Stream<String> result = Stream.concat(
                Stream.of("A", "B"),
                Stream.of("C", "D")
        );
        System.out.println("场景1 拼接结果 = " + result.toList()); // [A, B, C, D]

        // 场景2：concat 不去重，需要 distinct 另外处理。
        Stream<String> dup = Stream.concat(Stream.of("A", "B"), Stream.of("B", "C")).distinct();
        System.out.println("场景2 去重后 = " + dup.toList()); // [A, B, C]

        // 场景3：公共父类型推断：Integer 和 Double 合并为 Number。
        Stream<Number> numbers = Stream.concat(Stream.of(1, 2), Stream.of(3.5, 4.5));
        System.out.println("场景3 公共类型 = " + numbers.toList()); // [1, 2, 3.5, 4.5]

        // 场景4：无限流放在第一个位置时，第二个流永远不可达（用 limit 截断演示）。
        Stream<Integer> infiniteFirst = Stream.concat(
                Stream.iterate(1, n -> n + 1),   // 无限流占据全部名额
                Stream.of(999)
        );
        System.out.println("场景4 前3个元素 = " + infiniteFirst.limit(3).toList()); // [1, 2, 3]，看不到 999

        // 场景5：无限流放在后面，配合 limit 可以看到前面的有限元素。
        Stream<Integer> infiniteSecond = Stream.concat(
                Stream.of(1, 2),
                Stream.iterate(100, n -> n + 1)
        );
        System.out.println("场景5 前4个元素 = " + infiniteSecond.limit(4).toList()); // [1, 2, 100, 101]

        // 场景6：任一输入流是并行流，结果就是并行流；两个都串行时结果才串行。
        boolean parallel = Stream.concat(Stream.of(1, 2).parallel(), Stream.of(3, 4).parallel()).isParallel();
        boolean serial = Stream.concat(Stream.of(1, 2), Stream.of(3, 4)).isParallel();
        System.out.println("场景6 输入含并行流时结果是否并行 = " + parallel); // true
        System.out.println("场景6 输入全为串行流时结果是否并行 = " + serial);  // false
    }
}
