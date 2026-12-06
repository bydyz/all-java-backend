package org.rc.otherKnowledge.Stream_usage.create;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Collection#stream() / Collection#parallelStream() —— 从集合创建流（最常用）
 *
 * <p>【方法签名】
 *     Stream&lt;E&gt; Collection&lt;E&gt;.stream()           // 顺序流
 *     Stream&lt;E&gt; Collection&lt;E&gt;.parallelStream()   // 并行流（潜在并行）
 * </p>
 *
 * <p>【语义】
 *     以集合作为数据源创建流。集合本身不会被修改；流只是"读取视图"，
 *     中间操作产生新的流，终端操作产生结果。
 * </p>
 *
 * <p>【关键细节】
 *     1. 流是"一次性"的：同一个 stream 对象只能执行一次终端操作，
 *        第二次会抛 IllegalStateException("stream has already been operated upon or closed")。
 *        想多次使用就要重新调用 collection.stream()。
 *     2. 创建流之后如果修改集合结构（增删元素），再消费流会触发
 *        ConcurrentModificationException（fail-fast，与迭代器同理）。
 *     3. parallelStream() 底层使用公共 ForkJoinPool.commonPool()，
 *        并行不保证更快：数据量小、操作轻量时串行往往更快。
 *     4. Map 不是 Collection，没有 stream() 方法，必须从三种视图进入：
 *        map.keySet().stream() / map.values().stream() / map.entrySet().stream()。
 *     5. List.of() 等不可变集合同样支持 stream()。
 * </p>
 *
 * <p>【典型用途】日常业务开发 90% 的流入口：过滤列表、分组统计、映射转换。</p>
 */
public class CollectionStream {

    public static void main(String[] args) {
        // 场景1：List -> 顺序流。
        List<String> list = List.of("apple", "banana", "cherry");
        Stream<String> stream = list.stream();
        System.out.println("场景1 长度大于5的水果 = " + stream.filter(s -> s.length() > 5).toList());

        // 场景2：流只能消费一次；上面 stream 已经被 toList() 消费，再次使用会抛异常。
        try {
            stream.count();
        } catch (IllegalStateException e) {
            System.out.println("场景2 重复使用抛异常: " + e.getClass().getSimpleName());
        }
        // 正确做法：需要多次使用时，每次重新获取流。
        System.out.println("场景2 重新获取流后的数量 = " + list.stream().count());

        // 场景3：parallelStream() 创建并行流（演示用，是否真并行取决于数据量与公共池）。
        long parallelCount = list.parallelStream().filter(s -> !s.isEmpty()).count();
        System.out.println("场景3 并行流计数 = " + parallelCount);

        // 场景4：Map 的三种视图流。
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 90);
        scores.put("Bob", 80);

        System.out.println("场景4 key 流 = " + scores.keySet().stream().toList());
        System.out.println("场景4 value 流 = " + scores.values().stream().toList());
        // entrySet 流常用于"按 value 过滤后收集 key"这类需求。
        List<String> topStudents = scores.entrySet().stream()
                .filter(e -> e.getValue() >= 90)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println("场景4 高分学生 = " + topStudents);

        // 场景5：Set 也能直接 stream()，且天然带去重语义（由 Set 自身保证）。
        // 注意：Set.of(...) 不接受重复参数，重复元素会抛 IllegalArgumentException；
        // 想从含重复的数据构造 Set，用 new HashSet<>(List.of(...))。
        var dedupSet = new java.util.HashSet<>(java.util.List.of(3, 1, 2, 2));
        System.out.println("场景5 Set 流 = " + dedupSet.stream().sorted().toList()); // [1, 2, 3]
    }
}
