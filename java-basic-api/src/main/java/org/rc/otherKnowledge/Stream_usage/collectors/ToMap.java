package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.toMap(keyMapper, valueMapper, mergeFunction, mapSupplier) —— 收集到 Map
 *
 * <p>【方法签名】（四个重载，功能逐步增强）
 *     Collector&lt;T, ?, Map&lt;K,U&gt;&gt; toMap(keyMapper, valueMapper)
 *     Collector&lt;T, ?, Map&lt;K,U&gt;&gt; toMap(keyMapper, valueMapper, mergeFunction)
 *     Collector&lt;T, ?, M&gt;        toMap(keyMapper, valueMapper, mergeFunction, mapSupplier)
 * </p>
 *
 * <p>【语义】
 *     对每个元素计算 key 和 value，收集成 Map。
 *     两参数版本遇到重复 key 会抛 IllegalStateException；
 *     三参数版本用 mergeFunction 决定冲突时保留哪个值。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1.【必须处理键冲突】只要数据源可能重复，就要提供 mergeFunction，例如
 *        (v1, v2) -&gt; v1（保留先来的）或 Math::max。
 *     2.【value 不能为 null】HashMap.merge() 不允许 null 值，valueMapper 返回 null 会抛 NPE；
 *        确实需要 null 时用自定义 collect 或Collectors.toMap 的替代写法。
 *     3.【默认容器是 HashMap】不保证顺序；需要有序 Map 时传 TreeMap::new 或 LinkedHashMap::new。
 *     4.【并行流】mapSupplier 必须每次返回新 Map，且 mergeFunction 必须可结合。
 *     5.【Function.identity()】当 key 或 value 就是元素本身时使用，等价于 x -&gt; x。
 *     6.【典型应用】"去重并计数"、"按 ID 建索引"、"把 List 转 Map"。
 * </p>
 */
public class ToMap {

    record User(int id, String name, int score) {}

    public static void main(String[] args) {
        // 场景1：基础用法——按 id 建索引。
        Map<Integer, String> idToName = Stream.of(
                        new User(1, "Alice", 90),
                        new User(2, "Bob", 80))
                .collect(Collectors.toMap(User::id, User::name));
        System.out.println("场景1 Map = " + idToName); // {1=Alice, 2=Bob}

        // 场景2：键冲突——两参数版本抛 IllegalStateException。
        // 注意要用真正会产生重复 key 的数据："a" 与 "A" 长度都是 1。
        try {
            Stream.of("a", "A", "bb")
                    .collect(Collectors.toMap(String::length, Function.identity()));
        } catch (IllegalStateException e) {
            System.out.println("场景2 重复键抛异常: " + e.getClass().getSimpleName());
        }

        // 场景3：三参数版本提供 mergeFunction，冲突时保留先来的值。
        Map<Integer, String> keepFirst = Stream.of("a", "bb", "ccc")
                .collect(Collectors.toMap(String::length, Function.identity(), (v1, v2) -> v1));
        System.out.println("场景3 保留先到者 = " + keepFirst); // {1=a, 2=bb, 3=ccc}

        // 场景4：mergeFunction 做聚合——相同 key 分数求和。
        Map<String, Integer> sumByLevel = Stream.of(
                        new User(1, "A", 10), new User(2, "A", 20), new User(3, "B", 5))
                .collect(Collectors.toMap(User::name, User::score, Integer::sum));
        System.out.println("场景4 按人求和 = " + sumByLevel); // {A=30, B=5}

        // 场景5：四参数版本指定 TreeMap，让 key 有序。
        Map<Integer, String> treeMap = Stream.of("ccc", "a", "bb")
                .collect(Collectors.toMap(String::length, Function.identity(),
                        (v1, v2) -> v1, TreeMap::new));
        System.out.println("场景5 TreeMap = " + treeMap); // {1=a, 2=bb, 3=ccc}

        // 场景6：value 为 null 时抛 NPE（HashMap.merge 不允许 null 值）。
        try {
            Stream.of("x")
                    .collect(Collectors.toMap(s -> s, s -> null));
        } catch (NullPointerException e) {
            System.out.println("场景6 value 为 null 抛异常: " + e.getClass().getSimpleName());
        }

        // 场景7：并行流 + toMap（mergeFunction 必须可结合）。
        Map<Integer, Long> counts = Stream.of(1, 2, 2, 3, 3, 3)
                .parallel()
                .collect(Collectors.toMap(Function.identity(), x -> 1L, Long::sum));
        System.out.println("场景7 并行计数 = " + counts); // {1=1, 2=2, 3=3}

        // 场景8：与 HashMap 手动构造对比。
        Map<String, Integer> manual = new HashMap<>();
        manual.put("a", 1);
        System.out.println("场景8 手动 Map = " + manual);
    }
}
