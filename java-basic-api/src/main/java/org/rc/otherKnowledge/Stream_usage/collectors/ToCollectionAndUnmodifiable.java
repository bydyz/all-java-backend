package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.toCollection(Supplier) / toUnmodifiableXxx() —— 指定容器类型与不可变集合
 *
 * <p>【方法签名】（Java 10+ 提供 toUnmodifiable 系列）
 *     Collector&lt;T, ?, C&gt;            toCollection(Supplier&lt;C&gt; collectionFactory)
 *     Collector&lt;T, ?, List&lt;T&gt;&gt;      toUnmodifiableList()
 *     Collector&lt;T, ?, Set&lt;T&gt;&gt;       toUnmodifiableSet()
 *     Collector&lt;T, ?, Map&lt;K,V&gt;&gt;      toUnmodifiableMap(keyMapper, valueMapper, mergeFunction)
 * </p>
 *
 * <p>【语义】
 *     toCollection 让你完全控制"用什么容器收集"；
 *     toUnmodifiableXxx 收集后直接得到不可修改集合（任何修改抛 UnsupportedOperationException）。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. toCollection 最典型的用途：
 *        - Collectors.toCollection(TreeSet::new)      -> 自动排序 + 去重
 *        - Collectors.toCollection(LinkedHashSet::new) -> 去重 + 保留插入顺序
 *        - Collectors.toCollection(ArrayDeque::new)   -> 收集为队列
 *     2. Supplier 必须每次返回"新的空容器"，不能返回共享实例，
 *        否则并行流下多个子任务会互相污染。
 *     3. toUnmodifiableList/Set/Map 中的 "Unmodifiable" 是"不可修改视图"，
 *        如果流中元素本身是可变对象，对象内部状态仍可改变。
 *     4. 不可变集合不允许 null 元素/null 键（Java 9+ 的 List.of/Map.of 语义），
 *        传入 null 会抛 NPE。
 *     5. Java 16+ 的 stream.toList() 也返回不可修改列表，
 *        但不接受 null 限制更宽松（允许 null 元素）。
 * </p>
 */
public class ToCollectionAndUnmodifiable {

    public static void main(String[] args) {
        // 场景1：用 TreeSet 收集——自动排序 + 去重。
        TreeSet<Integer> sortedSet = Stream.of(3, 1, 2, 1)
                .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("场景1 TreeSet = " + sortedSet); // [1, 2, 3]

        // 场景2：收集为 ArrayDeque，可以用队列 API。
        Deque<String> deque = Stream.of("a", "b", "c")
                .collect(Collectors.toCollection(ArrayDeque::new));
        System.out.println("场景2 队列首个 = " + deque.peekFirst()); // a

        // 场景3：toUnmodifiableList（Java 10+）——返回不可修改列表。
        List<String> immutable = Stream.of("x", "y").collect(Collectors.toUnmodifiableList());
        try {
            immutable.add("z");
        } catch (UnsupportedOperationException e) {
            System.out.println("场景3 不可修改列表抛异常: " + e.getClass().getSimpleName());
        }

        // 场景4：toUnmodifiableSet 去重且不可修改；它不保证迭代顺序，输出顺序可能与输入不同。
        var immutableSet = Stream.of(1, 2, 2).collect(Collectors.toUnmodifiableSet());
        System.out.println("场景4 不可修改 Set = " + immutableSet + "（顺序不保证）"); // 元素为 1、2，顺序不定

        // 场景5：toUnmodifiableMap 必须提供 mergeFunction 处理键冲突。
        Map<Integer, Integer> immutableMap = Stream.of("a", "bb", "ccc")
                .collect(Collectors.toUnmodifiableMap(
                        String::length,                     // keyMapper：按长度作为键
                        String::length,                     // valueMapper：值也是长度
                        Integer::max                        // mergeFunction：键冲突取较大值
                ));
        System.out.println("场景5 不可修改 Map = " + immutableMap); // {1=1, 2=2, 3=3}

        // 场景6：Supplier 每次必须创建新容器——演示自定义容器工厂。
        List<Integer> custom = Stream.of(1, 2, 3)
                .collect(Collectors.toCollection(ArrayList::new));
        System.out.println("场景6 自定义容器 = " + custom);
    }
}
