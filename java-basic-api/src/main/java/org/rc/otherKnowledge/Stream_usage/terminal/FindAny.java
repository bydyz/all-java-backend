package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.Optional;
import java.util.stream.Stream;

/**
 * findAny() —— 终端操作（查找任意一个元素）
 *
 * <p>【方法签名】Optional&lt;T&gt; findAny()</p>
 *
 * <p>【语义】
 *     返回流中"任意一个"元素。在顺序流上，出于实现习惯通常返回第一个；
 *     但 API 语义不保证顺序——这是它与 findFirst 的核心区别。
 * </p>
 *
 * <p>【分类】终端操作 / 短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1.【语义差异】findFirst 保证"第一个"（顺序语义），
 *        findAny 只保证"某一个"（无顺序承诺）。
 *     2.【性能考量】在并行流中，findAny 可以返回最先完成的子任务找到的元素，
 *        不需要协调各分片的顺序，通常比 findFirst 更高效。
 *     3.【顺序流上二者等价】实际 JDK 实现中，顺序流的 findAny 往往就是
 *        取第一个元素，但不要依赖这一点编写业务逻辑。
 *     4. 空流同样返回 Optional.empty()。
 *     5. 也支持无限流（短路），只要有一个元素经过 filter 就会结束。
 * </p>
 *
 * <p>【选择建议】
 *     - 需要确定性的结果（如"第一条日志"）-> findFirst
 *     - 只需要任意一个满足条件的元素（如"随便找个可用连接"） -> findAny
 * </p>
 */
public class FindAny {

    public static void main(String[] args) {
        // 场景1：顺序流上通常返回第一个（但语义上不保证）。
        Optional<Integer> any = Stream.of(1, 2, 3).findAny();
        System.out.println("场景1 findAny = " + any.orElse(0)); // 通常是 1

        // 场景2：并行流中返回哪个元素不确定，但一定是非空流中的某个元素。
        Optional<Integer> parallelAny = Stream.of(1, 2, 3, 4, 5, 6).parallel().findAny();
        System.out.println("场景2 并行 findAny = " + parallelAny.orElse(0)); // 任意值

        // 场景3：配合 filter 找"任意一个"满足条件的元素。
        Optional<String> longWord = Stream.of("a", "bb", "ccc", "dddd")
                .parallel()
                .filter(s -> s.length() >= 3)
                .findAny();
        System.out.println("场景3 长单词 = " + longWord.orElse("N/A")); // ccc 或 dddd

        // 场景4：空流返回 Optional.empty。
        System.out.println("场景4 空流 = " + Stream.<String>empty().findAny()); // Optional.empty

        // 场景5：短路效果——找到第一个满足条件的就停止（顺序流上）。
        int found = Stream.of(1, 2, 3, 4, 5)
                .peek(i -> System.out.println("场景5 检查: " + i))
                .filter(i -> i > 3)
                .findAny()
                .orElse(0);
        System.out.println("场景5 结果 = " + found); // 4

        // 场景6：无限流同样适用。
        int fromInfinite = Stream.iterate(1, n -> n * 2)
                .filter(n -> n > 100)
                .findAny()
                .orElse(0);
        System.out.println("场景6 无限流 findAny = " + fromInfinite); // 128
    }
}
