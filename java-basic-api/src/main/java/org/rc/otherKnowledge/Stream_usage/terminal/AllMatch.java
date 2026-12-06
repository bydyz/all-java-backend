package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.List;
import java.util.stream.Stream;

/**
 * allMatch(Predicate) —— 终端操作（全部匹配）
 *
 * <p>【方法签名】boolean allMatch(Predicate&lt;? super T&gt; predicate)</p>
 *
 * <p>【语义】
 *     判断流中"是否所有"元素都满足 predicate。
 *     只要遇到第一个不满足的元素就立即返回 false（短路）。
 * </p>
 *
 * <p>【分类】终端操作 / 短路。</p>
 *
 * <p>【空流行为】空流返回 true（这是逻辑学上的"空真"vacuous truth：
 *     不存在反例，因此全称命题成立）。这一点常被忽略，务必记住。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 与 noneMatch 的关系：allMatch(p) == !anyMatch(!p)（逻辑等价）。
 *     2. 短路发生在"第一个不满足"时；若全部满足，必须遍历所有元素。
 *     3. 无限流上 allMatch 只有在某元素不满足时才会结束；
 *        如果所有元素都满足，会永远运行。
 *     4. 并行流中判断结果与顺序无关，但处理顺序不确定。
 *     5. predicate 无副作用原则同样适用。
 * </p>
 *
 * <p>【典型用途】参数校验（所有订单金额都 &gt; 0）；状态检查（全部任务已完成）。</p>
 */
public class AllMatch {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(2, 4, 6, 8);

        // 场景1：全部为偶数 -> true。
        System.out.println("场景1 全部偶数 = " + numbers.stream().allMatch(n -> n % 2 == 0)); // true

        // 场景2：存在奇数 -> false。
        System.out.println("场景2 全部大于5 = " + numbers.stream().allMatch(n -> n > 5)); // false

        // 场景3：空流返回 true（空真），容易踩坑！
        boolean emptyResult = Stream.<Integer>empty().allMatch(n -> n > 100);
        System.out.println("场景3 空流 allMatch = " + emptyResult); // true

        // 场景4：短路——遇到 3（不满足）立即返回 false，后面的 4、5 不再检查。
        boolean result = Stream.of(2, 4, 3, 5)
                .peek(n -> System.out.println("场景4 检查元素: " + n))
                .allMatch(n -> n % 2 == 0);
        System.out.println("场景4 结果 = " + result); // 检查 2、4、3

        // 场景5：与 noneMatch 的等价关系。
        boolean byAll = numbers.stream().allMatch(n -> n > 5);
        boolean byNone = numbers.stream().noneMatch(n -> n <= 5);
        System.out.println("场景5 两种写法结果 = " + byAll + " / " + byNone); // false / false

        // 场景6：实战——校验所有字符串非空。
        boolean allValid = java.util.Arrays.asList("a", "b", "")
                .stream().allMatch(s -> !s.isEmpty());
        System.out.println("场景6 全部非空 = " + allValid); // false
    }
}
