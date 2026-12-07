package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Stream#limit(long maxSize) —— 中间操作（截断）
 *
 * <p>【方法签名】Stream&lt;T&gt; limit(long maxSize)</p>
 *
 * <p>【语义】
 *     取流中前 maxSize 个元素，返回一个最多包含 maxSize 个元素的新流。
 *     如果流本身元素不足 maxSize，则原样返回全部元素。
 * </p>
 *
 * <p>【分类】中间操作 / 有状态（有序有状态） / 短路（对有序顺序流能提前终止）。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. maxSize 必须是非负数，传负数会抛 IllegalArgumentException。
 *     2. maxSize == 0 时返回空流，且后续元素不会被处理（短路）。
 *     3. 对"有序流"，limit 可以短路：找到第 n 个元素后停止，不必遍历全部数据源。
 *        这是处理无限流的标准手段：Stream.iterate/generate + limit。
 *     4. 对"无序并行流"，limit 语义上是"任取 n 个"，为了正确性可能仍然遍历更多元素，
 *        此时短路效果有限。
 *     5. limit 与 skip 的顺序影响结果：
 *        skip(2).limit(2) 取第 3、4 个；limit(2).skip(1) 只有第 2 个。
 *     6. 在有状态操作（sorted、distinct）之后使用 limit，必须先处理完全部元素，
 *        无法提前结束。
 *     7. count() 对 SIZED 流有优化：Stream.of(...).limit(2).count() 可直接返回 2，
 *        完全不遍历元素，因此 peek 不会执行；想观察短路请用 toList()。
 * </p>
 *
 * <p>【典型用途】分页（skip + limit）；取 TopN（sorted + limit）；
 *    从无限流中截取有限样本。</p>
 */
public class Limit {

    public static void main(String[] args) {
        // 场景1：取前 3 个元素。
        List<Integer> firstThree = Stream.of(1, 2, 3, 4, 5).limit(3).toList();
        System.out.println("场景1 前三个 = " + firstThree); // [1, 2, 3]

        // 场景2：maxSize 大于实际元素数，原样全部返回。
        System.out.println("场景2 数量不足时 = " + Stream.of(1, 2).limit(10).toList()); // [1, 2]

        // 场景3：limit(0) 得到空流。
        System.out.println("场景3 limit(0) = " + Stream.of(1, 2).limit(0).toList()); // []

        // 场景4：负数抛 IllegalArgumentException。
        try {
            Stream.of(1, 2).limit(-1).toList();
        } catch (IllegalArgumentException e) {
            System.out.println("场景4 负数抛异常: " + e.getClass().getSimpleName());
        }

        // 场景5：处理无限流的标准写法。
        List<Integer> infiniteSample = IntStream.iterate(2, n -> n + 3)
                .limit(4)
                .boxed()
                .toList();
        System.out.println("场景5 无限流采样 = " + infiniteSample); // [2, 5, 8, 11]

        // 场景6：limit 与 skip 的顺序差异。
        Stream<Integer> source = Stream.of(1, 2, 3, 4, 5);
        System.out.println("场景6 skip(2).limit(2) = " + source.skip(2).limit(2).toList()); // [3, 4]
        System.out.println("场景6 limit(3).skip(2) = " + Stream.of(1, 2, 3, 4, 5).limit(3).skip(2).toList()); // [3]

        // 场景7：TopN——先排序后截断，注意 sorted 是有状态的，必须先处理完所有元素。
        List<Integer> top3 = Stream.of(5, 1, 9, 3, 7)
                .sorted(java.util.Comparator.reverseOrder())
                .limit(3)
                .toList();
        System.out.println("场景7 Top3 = " + top3); // [9, 7, 5]

        // 场景8：短路效果——limit 只让前 2 个元素经过下游 peek。
        // 注意：这里必须用 toList() 而不是 count()！
        // Stream.of(...) 是 SIZED 流，limit(2) 后大小已知，count() 会直接返回 2 而不遍历元素，
        // 导致 peek 完全不执行（这是 JDK 的优化，不是 bug）。
        Stream.of(1, 2, 3, 4).peek(i -> System.out.println("场景8 流过: " + i))
                .limit(2).toList();
    }
}
