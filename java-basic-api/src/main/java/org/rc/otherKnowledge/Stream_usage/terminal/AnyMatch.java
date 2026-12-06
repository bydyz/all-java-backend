package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.List;
import java.util.stream.Stream;

/**
 * anyMatch(Predicate) —— 终端操作（任意匹配）
 *
 * <p>【方法签名】boolean anyMatch(Predicate&lt;? super T&gt; predicate)</p>
 *
 * <p>【语义】
 *     判断流中"是否至少有一个"元素满足 predicate。只要找到一个就立即返回 true，
 *     不必处理剩余元素。
 * </p>
 *
 * <p>【分类】终端操作 / 短路（short-circuit）。</p>
 *
 * <p>【空流行为】空流返回 false（因为没有任何元素满足条件）。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 短路：一旦匹配成功，流水线立即停止——可以用它处理无限流
 *        （Stream.generate(...).anyMatch(pred) 只要某个元素满足就会终止）。
 *     2. 如果所有元素都不满足，必须遍历完整个流才返回 false。
 *     3. predicate 应无副作用（尤其并行流下会被多个线程调用）。
 *     4. 并行流中匹配顺序不确定，但"是否存在"的结果是一致的。
 *     5. 与 findFirst/findAny 的区别：anyMatch 只返回 boolean，不返回元素本身。
 * </p>
 *
 * <p>【典型用途】权限判断（是否有任一角色匹配）；快速存在性检查（是否有库存/异常数据）。</p>
 */
public class AnyMatch {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 3, 5, 8, 9);

        // 场景1：存在偶数 -> true。
        boolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0);
        System.out.println("场景1 存在偶数 = " + hasEven); // true

        // 场景2：不存在负数 -> false，此时会遍历全部元素。
        boolean hasNegative = numbers.stream().anyMatch(n -> n < 0);
        System.out.println("场景2 存在负数 = " + hasNegative); // false

        // 场景3：空流恒为 false。
        System.out.println("场景3 空流 anyMatch = " + Stream.<Integer>empty().anyMatch(n -> true)); // false

        // 场景4：短路效果——遇到 8 时匹配成功，后面的 9 不会经过 filter/peek。
        boolean shortCircuited = Stream.of(1, 3, 8, 9)
                .peek(n -> System.out.println("场景4 检查元素: " + n))
                .anyMatch(n -> n > 5);
        System.out.println("场景4 匹配结果 = " + shortCircuited); // 只检查 1、3、8

        // 场景5：无限流 + anyMatch——遇到第一个满足条件的元素后立即结束。
        boolean found = Stream.iterate(1, n -> n + 1).anyMatch(n -> n == 100);
        System.out.println("场景5 无限流中匹配到 100 = " + found); // true

        // 场景6：并行流中结果一致（存在性判断与顺序无关）。
        boolean parallel = numbers.parallelStream().anyMatch(n -> n > 7);
        System.out.println("场景6 并行 anyMatch = " + parallel); // true
    }
}
