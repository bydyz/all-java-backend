package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.List;
import java.util.stream.Stream;

/**
 * noneMatch(Predicate) —— 终端操作（全不匹配）
 *
 * <p>【方法签名】boolean noneMatch(Predicate&lt;? super T&gt; predicate)</p>
 *
 * <p>【语义】
 *     判断流中"是否没有任何"元素满足 predicate。
 *     只要遇到第一个满足的元素就立即返回 false（短路）；
 *     全部不满足才返回 true。
 * </p>
 *
 * <p>【分类】终端操作 / 短路。</p>
 *
 * <p>【空流行为】空流返回 true（没有任何元素是反例）。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 等价于 !anyMatch(predicate)，但语义更直接，读起来更清晰。
 *     2. 短路发生在"第一个满足"时；全部不满足需要遍历完整流。
 *     3. 无限流上：若存在满足条件的元素就会终止；否则永远运行。
 *     4. 常用于"黑名单检查"：没有任何元素命中违规规则。
 *     5. 与 allMatch(!p) 逻辑等价，选择读起来更自然的一种。
 * </p>
 *
 * <p>【典型用途】校验不存在非法数据；检查没有重复项；敏感词过滤检测。</p>
 */
public class NoneMatch {

    public static void main(String[] args) {
        List<String> words = List.of("apple", "banana", "cherry");

        // 场景1：没有任何以 z 开头的单词 -> true。
        System.out.println("场景1 无 z 开头 = " + words.stream().noneMatch(w -> w.startsWith("z"))); // true

        // 场景2：存在以 a 开头的单词 -> false。
        System.out.println("场景2 无 a 开头 = " + words.stream().noneMatch(w -> w.startsWith("a"))); // false

        // 场景3：空流返回 true。
        System.out.println("场景3 空流 noneMatch = " + Stream.<String>empty().noneMatch(w -> true)); // true

        // 场景4：短路——遇到非法元素立即停止，后面的元素不再检查。
        boolean result = Stream.of("ok", "ok", "BAD", "ok")
                .peek(w -> System.out.println("场景4 检查: " + w))
                .noneMatch(w -> w.equals("BAD"));
        System.out.println("场景4 结果 = " + result); // 检查 ok、ok、BAD

        // 场景5：与 anyMatch 的等价关系。
        boolean byNone = words.stream().noneMatch(w -> w.length() > 8);
        boolean byAny = !words.stream().anyMatch(w -> w.length() > 8);
        System.out.println("场景5 两种写法 = " + byNone + " / " + byAny); // true / true

        // 场景6：实战——黑名单检查。
        List<String> blacklist = List.of("spam", "virus");
        boolean clean = Stream.of("hello", "world")
                .noneMatch(blacklist::contains);
        System.out.println("场景6 无敏感词 = " + clean); // true
    }
}
