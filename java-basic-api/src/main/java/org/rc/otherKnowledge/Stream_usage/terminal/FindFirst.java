package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.Optional;
import java.util.stream.Stream;

/**
 * findFirst() —— 终端操作（查找第一个元素）
 *
 * <p>【方法签名】Optional&lt;T&gt; findFirst()</p>
 *
 * <p>【语义】
 *     返回流中"第一个"元素（按遇见顺序 encounter order）。
 *     流为空时返回 Optional.empty()，不会返回 null。
 * </p>
 *
 * <p>【分类】终端操作 / 短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 短路：找到第一个元素后立即停止，无需处理后续元素；
 *        常与 filter 配合实现"查找第一个满足条件的元素"。
 *     2. 返回 Optional，调用方必须处理"可能为空"的情况：
 *        orElse(defaultValue) / orElseThrow() / ifPresent(...)。
 *        直接 get() 在空流上会抛 NoSuchElementException。
 *     3. 在无序流（如 HashSet 的流）或 unordered() 流上，
 *        "第一个"没有确定含义，结果可能不稳定。
 *     4. 并行流中 findFirst 仍保证按遇见顺序取第一个，因此有一定同步开销；
 *        如果不关心顺序，findAny 更高效。
 *     5. Optional 是"可能为空"的容器，设计目的就是避免 null 检查遗漏。
 * </p>
 *
 * <p>【典型用途】查找第一条符合条件的记录；取最大值/最小值（先 sorted 再 findFirst）；</p>
 */
public class FindFirst {

    record User(String name, int age) {}

    public static void main(String[] args) {
        // 场景1：非空流取第一个。
        Optional<String> first = Stream.of("a", "b", "c").findFirst();
        System.out.println("场景1 第一个 = " + first.orElse("N/A")); // a

        // 场景2：空流返回 Optional.empty。
        Optional<String> empty = Stream.<String>empty().findFirst();
        System.out.println("场景2 是否为空 = " + empty.isEmpty()); // true

        // 场景3：先 filter 再 findFirst——找第一个成年人。
        Optional<User> adult = Stream.of(
                new User("Tom", 15),
                new User("Jerry", 20),
                new User("Alice", 25)
        ).filter(u -> u.age() >= 18).findFirst();
        System.out.println("场景3 第一个成年人 = " + adult.orElseThrow()); // Jerry,20

        // 场景4：短路效果——只检查到 3 就结束。
        Optional<Integer> shortCircuit = Stream.of(1, 2, 3, 4, 5)
                .peek(i -> System.out.println("场景4 检查: " + i))
                .filter(i -> i > 2)
                .findFirst();
        System.out.println("场景4 结果 = " + shortCircuit.orElse(0)); // 3

        // 场景5：无限流也能安全使用。
        int firstBig = Stream.iterate(1, n -> n + 1)
                .filter(n -> n > 1000)
                .findFirst()
                .orElse(0);
        System.out.println("场景5 无限流第一个大于1000的数 = " + firstBig); // 1001

        // 场景6：并行流中 findFirst 保持遇见顺序语义。
        int parallelFirst = Stream.of(1, 2, 3, 4, 5).parallel().findFirst().orElse(0);
        System.out.println("场景6 并行流 findFirst = " + parallelFirst); // 1

        // 场景7：错误用法——直接 get() 在空流上抛异常。
        try {
            Stream.<String>empty().findFirst().get();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("场景7 空 Optional.get() 抛异常: " + e.getClass().getSimpleName());
        }
    }
}
