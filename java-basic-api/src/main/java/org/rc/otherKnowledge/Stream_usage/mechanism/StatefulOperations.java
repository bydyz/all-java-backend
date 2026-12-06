package org.rc.otherKnowledge.Stream_usage.mechanism;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * 核心机制：有状态操作 vs 无状态操作（Stateful / Stateless）
 *
 * <p>【定义】
 *     - 无状态操作：处理当前元素时不需要知道之前的元素。
 *     例：filter、map、flatMap、peek。
 *     - 有状态操作：必须记住之前处理过的元素，才能决定当前元素如何处理。
 *     例：distinct（记住已见元素）、sorted（需要全部元素才能排序）、
 *     limit/skip（需要计数）、takeWhile/dropWhile（需要记住是否已遇到边界）。
 * </p>
 *
 * <p>【为什么重要】
 *     1.【短路失效】有状态操作往往要求"先看到全部元素"，
 *        因此它之后的操作无法提前结束（sorted().findFirst() 必须处理完所有元素）。
 *     2.【并行代价高】并行流需要在各分片间共享/合并状态：
 *        distinct 要合并多个 HashSet，sorted 要归并多个有序序列。
 *     3.【内存开销】distinct O(n) 额外内存；sorted O(n) 数组。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. distinct 判断"重复"依赖 equals/hashCode，自定义对象必须正确重写。
 *     2. sorted 在数据源本身有序时可以复用部分信息，但依然是有状态的。
 *     3. limit 在"有序顺序流"上是有状态且可短路的；
 *        在"无序并行流"上需要更多协调。
 *     4. 优化原则：先 filter 减小数据量，再做有状态操作；
 *        例如 list.stream().filter(...).sorted() 优于 list.stream().sorted().filter(...)。
 *     5. 有状态 lambda（在 lambda 中修改外部变量）与"有状态操作"是两个概念，
 *        前者是不推荐的副作用写法，多线程下不安全。
 * </p>
 */
public class StatefulOperations {

    public static void main(String[] args) {
        // 场景1：无状态操作——filter/map 只看当前元素，可以逐个处理。
        Stream.of(1, 2, 3).filter(i -> i > 1).map(i -> i * 10).toList();

        // 场景2：distinct 有状态——用 HashSet 记住已见元素。
        Set<Integer> seen = new HashSet<>();
        Stream.of(1, 2, 1, 3, 2)
                .filter(i -> seen.add(i)) // 模拟 distinct 的内部状态：add 返回 false 表示重复
                .toList();
        System.out.println("场景2 模拟去重结果 = " + seen);

        // 场景3：sorted 有状态——必须拿到所有元素才能排序，之后的 limit 无法短路。
        IntStream.rangeClosed(1, 5)
                .peek(i -> System.out.println("场景3 peek: " + i))
                .sorted()
                .limit(1)
                .toArray();
        // 所有 5 个元素都会被 peek，因为排序需要先看到全部数据

        // 场景4：操作顺序的性能差异——先 filter 再 sorted，排序的数据量更小。
        var large = IntStream.rangeClosed(1, 1000).boxed().toList();
        long countA = large.stream().filter(i -> i % 100 == 0).sorted().count(); // 先过滤，排序 10 个元素
        long countB = large.stream().sorted().filter(i -> i % 100 == 0).count(); // 先排序，排序 1000 个元素
        System.out.println("场景4 两种顺序结果一致 = " + (countA == countB) + " (" + countA + ")");

        // 场景5：并行下的有状态操作代价——distinct 要合并多个分片的状态。
        long distinctCount = IntStream.range(0, 100_000).boxed()
                .parallel()
                .distinct()
                .count();
        System.out.println("场景5 并行 distinct 数量 = " + distinctCount);

        // 场景6：takeWhile/dropWhile 也是"有状态"的——需要记住边界是否已经越过。
        Stream.of(1, 2, 9, 3, 4)
                .takeWhile(i -> i < 9)
                .toList();
    }
}
