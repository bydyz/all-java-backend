package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.toList() / Collectors.toSet() —— 收集器（收集到 List / Set）
 *
 * <p>【方法签名】
 *     static &lt;T&gt; Collector&lt;T, ?, List&lt;T&gt;&gt; toList()
 *     static &lt;T&gt; Collector&lt;T, ?, Set&lt;T&gt;&gt;  toSet()
 * </p>
 *
 * <p>【语义】
 *     toList()：把流元素按顺序收集到 List（通常是 ArrayList）。
 *     toSet()：把流元素收集到 Set（通常是 HashSet），自动去重但不保证顺序。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. Collectors.toList() 返回的是"可变"列表，可以继续 add/remove；
 *        Java 16+ 的 stream.toList() 返回的是"不可修改"列表，二者不同。
 *     2. toSet() 依赖元素的 equals/hashCode 去重；
 *        自定义类不重写这两个方法时按对象地址判断。
 *     3. 需要保持 Set 顺序时，用 toCollection(TreeSet::new) 或
 *        Collectors.toCollection(LinkedHashSet::new)。
 *     4. 并行流下 toList() 会合并多个子列表，结果仍保持遇见顺序。
 *     5. 空流收集得到空的 List/Set，不会是 null。
 * </p>
 *
 * <p>【对比】
 *     stream.collect(Collectors.toList())  -> 可变 List
 *     stream.toList() (Java 16+)          -> 不可修改 List
 * </p>
 */
public class ToListAndSet {

    public static void main(String[] args) {
        // 场景1：收集到 List，保持顺序。
        List<String> list = Stream.of("c", "a", "b").collect(Collectors.toList());
        System.out.println("场景1 List = " + list); // [c, a, b]

        // 场景2：Collectors.toList() 结果可修改。
        list.add("d");
        System.out.println("场景2 可修改 = " + list);

        // 场景3：收集到 Set，自动去重（顺序不保证）。
        Set<Integer> set = Stream.of(3, 1, 2, 1, 3).collect(Collectors.toSet());
        System.out.println("场景3 Set = " + set + ", 大小 = " + set.size()); // [1, 2, 3]

        // 场景4：想保留去重后的顺序，改用 toCollection(LinkedHashSet::new)。
        Set<Integer> orderedSet = Stream.of(3, 1, 2, 1)
                .collect(Collectors.toCollection(java.util.LinkedHashSet::new));
        System.out.println("场景4 有序去重 Set = " + orderedSet); // [3, 1, 2]

        // 场景5：空流收集得到空集合，不是 null。
        List<String> emptyList = Stream.<String>empty().collect(Collectors.toList());
        System.out.println("场景5 空 List = " + emptyList + ", isEmpty=" + emptyList.isEmpty());

        // 场景6：toList() 之后可继续用集合 API 处理。
        List<Integer> processed = Stream.of(1, 2, 3)
                .map(i -> i * 2)
                .collect(Collectors.toList());
        System.out.println("场景6 结果 = " + processed); // [2, 4, 6]
    }
}
