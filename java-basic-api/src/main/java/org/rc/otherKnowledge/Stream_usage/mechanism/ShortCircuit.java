package org.rc.otherKnowledge.Stream_usage.mechanism;

import java.util.Optional;
import java.util.stream.Stream;

/**
 * 核心机制：短路操作（Short-circuit Operations）
 *
 * <p>【什么是短路】
 *     某些终端操作（以及部分中间操作）不需要处理所有元素，
 *     一旦"已经能确定最终结果"就立即停止流水线——这就是短路。
 * </p>
 *
 * <p>【哪些操作会短路】
 *     终端操作：anyMatch、allMatch、noneMatch、findFirst、findAny。
 *     中间操作：limit(n)（有序流）、takeWhile(predicate)，
 *              以及 skip/takeWhile/dropWhile 之后的部分操作。
 * </p>
 *
 * <p>【为什么重要】
 *     1. 性能：不必遍历全部数据，尤其"目标元素靠前"时收益巨大。
 *     2. 无限流的必要前提：Stream.generate/iterate 产生无限序列，
 *        只有配合短路操作（limit/findFirst/anyMatch）才能安全终止。
 *     3. 与有状态操作冲突时会失效：sorted()/distinct() 必须先处理完所有元素，
 *        之后的 limit/findFirst 无法提前结束。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 短路只影响"下游未被用到的元素"：peek/map/filter 不会被那些元素触发。
 *     2. allMatch 在"全部满足"时不能短路，必须检查完所有元素；
 *        noneMatch 在"全部不满足"时同理。
 *     3. 并行流下短路通过"通知其他分片取消"实现，效率取决于数据分布。
 *     4. 副作用代码不能依赖"每个元素都会被处理"——短路会让部分元素被跳过。
 *     5. 另外，count() 对 SIZED 流有优化：若中间操作不改变大小（如仅 limit），
 *        它可能直接返回已知大小而完全不遍历元素，此时 peek 不会执行。
 *        想观察短路请用 toList() 等会真正遍历的终端操作。
 * </p>
 */
public class ShortCircuit {

    public static void main(String[] args) {
        // 场景1：anyMatch 遇到第一个满足条件即停止。
        boolean found = Stream.of(1, 2, 3, 4, 5)
                .peek(i -> System.out.println("场景1 peek: " + i))
                .anyMatch(i -> i == 3);
        System.out.println("场景1 结果 = " + found); // peek 只到 3

        // 场景2：allMatch 遇到第一个不满足即停止。
        boolean all = Stream.of(2, 4, 5, 6)
                .peek(i -> System.out.println("场景2 peek: " + i))
                .allMatch(i -> i % 2 == 0);
        System.out.println("场景2 结果 = " + all); // peek 到 5 就停

        // 场景3：findFirst 短路。
        Optional<Integer> first = Stream.of(10, 20, 30)
                .peek(i -> System.out.println("场景3 peek: " + i))
                .findFirst();
        System.out.println("场景3 结果 = " + first.orElse(0)); // 只 peek 10

        // 场景4：limit 短路——后面的元素不进入 peek。
        // 用 toList() 触发真实遍历；若用 count()，SIZED 优化会让 peek 一次都不执行。
        Stream.of(1, 2, 3, 4, 5)
                .peek(i -> System.out.println("场景4 peek: " + i))
                .limit(2)
                .toList(); // 只 peek 1、2

        // 场景5：takeWhile 短路——遇到不满足的元素停止。
        Stream.of(1, 2, 5, 4)
                .peek(i -> System.out.println("场景5 peek: " + i))
                .takeWhile(i -> i < 5)
                .count(); // 只 peek 1、2、5

        // 场景6：无限流 + 短路才是安全的。
        int result = Stream.iterate(1, n -> n + 1)
                .filter(n -> n % 100 == 0)
                .findFirst()
                .orElse(0);
        System.out.println("场景6 无限流短路结果 = " + result); // 100

        // 场景7：有状态操作破坏短路——sorted 必须先看完全部元素。
        Stream.of(1, 2, 3, 4)
                .peek(i -> System.out.println("场景7 peek: " + i))
                .sorted()
                .findFirst(); // peek 会处理全部 4 个元素
    }
}
