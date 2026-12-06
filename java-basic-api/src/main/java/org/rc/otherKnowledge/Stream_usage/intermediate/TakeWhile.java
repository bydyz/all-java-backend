package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.stream.Stream;

/**
 * Stream#takeWhile(Predicate&lt;? super T&gt; predicate) —— 中间操作（Java 9 新增）
 *
 * <p>【方法签名】Stream&lt;T&gt; takeWhile(Predicate&lt;? super T&gt; predicate)</p>
 *
 * <p>【语义】
 *     从流头部开始"连续取"满足条件的元素；一旦遇到第一个不满足条件的元素，
 *     立刻停止，后面的元素即使再次满足条件也不会被取到。
 *     类似 Java 9 之前用"无限流 + 条件 + break"才能做到的事情。
 * </p>
 *
 * <p>【分类】中间操作 / 有状态 / 短路（遇到第一个不满足即终止）。</p>
 *
 * <p>【与 filter 的关键区别】
 *     filter 会检查所有元素，挑出所有满足条件的；
 *     takeWhile 只从开头连续取，遇到第一个"不合格"就结束。
 *     例：[1, 2, 3, 2, 1] 取 x &lt; 3：
 *       filter     -> [1, 2, 1]
 *       takeWhile  -> [1, 2]
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 对"有序流"：语义明确，从头连续取；对无序流：元素顺序不确定，
 *        takeWhile 的结果也不确定。
 *     2. 短路：一旦条件不满足，后续元素不会再被处理——这是截断无限流的利器，
 *        可替代 Stream.iterate(seed, hasNext, next) 的部分场景。
 *     3. 如果所有元素都满足条件，takeWhile 等价于原流（不改变顺序）。
 *     4. 第一个元素就不满足条件时，返回空流。
 *     5. predicate 应无副作用；与 filter 一样不能抛受检异常。
 * </p>
 */
public class TakeWhile {

    public static void main(String[] args) {
        // 场景1：从有序序列头部连续取小于 4 的元素。
        List<Integer> result = Stream.of(1, 2, 3, 4, 5, 1, 2)
                .takeWhile(n -> n < 4)
                .toList();
        System.out.println("场景1 takeWhile 结果 = " + result); // [1, 2, 3]

        // 场景2：对比 filter——filter 会跳过 4 后继续挑 1、2。
        List<Integer> filtered = Stream.of(1, 2, 3, 4, 5, 1, 2)
                .filter(n -> n < 4)
                .toList();
        System.out.println("场景2 filter 结果 = " + filtered); // [1, 2, 3, 1, 2]

        // 场景3：首元素不满足条件 -> 空流。
        System.out.println("场景3 首元素不满足 = " + Stream.of(5, 1, 2)
                .takeWhile(n -> n < 4).toList()); // []

        // 场景4：截断无限流——遇到 >= 40 时停止，不需要 limit 指定个数。
        List<Integer> bounded = Stream.iterate(1, n -> n + 7)
                .takeWhile(n -> n < 40)
                .toList();
        System.out.println("场景4 无限流截断 = " + bounded); // [1, 8, 15, 22, 29, 36]

        // 场景5：短路效果——4 不满足条件后，后面元素不再经过 peek。
        Stream.of(1, 2, 4, 5)
                .takeWhile(n -> n < 4)
                .peek(n -> System.out.println("场景5 流过: " + n)) // 1, 2
                .toList();

        // 场景6：字符串场景——遇到空串即停止。
        List<String> words = Stream.of("a", "b", "", "c")
                .takeWhile(s -> !s.isEmpty())
                .toList();
        System.out.println("场景6 字符串截止 = " + words); // [a, b]
    }
}
