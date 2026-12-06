package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Collectors.partitioningBy(Predicate, downstream) —— 收集器（分区）
 *
 * <p>【方法签名】
 *     Collector&lt;T, ?, Map&lt;Boolean, List&lt;T&gt;&gt;&gt; partitioningBy(Predicate&lt;? super T&gt; predicate)
 *     Collector&lt;T, ?, Map&lt;Boolean, D&gt;&gt;         partitioningBy(Predicate, Collector&lt;? super T, A, D&gt; downstream)
 * </p>
 *
 * <p>【语义】
 *     按 predicate 把元素分成两组：true 组和 false 组，
 *     结果固定是 Map&lt;Boolean, ...&gt;，且两个键一定都存在（没有元素时为对应空集合）。
 * </p>
 *
 * <p>【与 groupingBy 的区别】
 *     - partitioningBy 是 groupingBy 的特例：key 只有 true/false 两种；
 *     - 结果 Map 中 true 和 false 两个键始终存在，便于直接用 map.get(true)；
 *     - 内部实现更轻量（两个容器，无需 HashMap）。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. map.get(true) / map.get(false) 一定非 null（除非自定义 downstream 返回 null）。
 *     2. 下游收集器可以是 counting/toSet/summingInt 等，做"两组各自统计"。
 *     3. predicate 应无副作用；并行流下会被多个线程调用。
 *     4. 只对"二元划分"使用 partitioningBy；多类别请用 groupingBy。
 * </p>
 *
 * <p>【典型用途】奇偶分组；合格/不合格分组； Adult/minor；成功/失败请求分类。</p>
 */
public class PartitioningBy {

    public static void main(String[] args) {
        // 场景1：按奇偶分区——两个键都存在。
        Map<Boolean, List<Integer>> oddEven = IntStream.rangeClosed(1, 6).boxed()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("场景1 偶数 = " + oddEven.get(true));  // [2, 4, 6]
        System.out.println("场景1 奇数 = " + oddEven.get(false)); // [1, 3, 5]

        // 场景2：下游 counting——分别统计两组数量。
        Map<Boolean, Long> counts = IntStream.rangeClosed(1, 10).boxed()
                .collect(Collectors.partitioningBy(n -> n > 5, Collectors.counting()));
        System.out.println("场景2 大于5的数量 = " + counts.get(true) + ", 其余 = " + counts.get(false)); // 5 / 5

        // 场景3：下游 toSet——分别去重。
        Map<Boolean, Set<Integer>> sets = java.util.stream.Stream.of(1, 2, 2, 3, 4)
                .collect(Collectors.partitioningBy(n -> n % 2 == 0, Collectors.toSet()));
        System.out.println("场景3 偶数集合 = " + sets.get(true)); // [2, 4]

        // 场景4：全部元素落入同一组时，另一组是空列表（不是 null）。
        Map<Boolean, List<String>> allTrue = java.util.stream.Stream.of("a", "b")
                .collect(Collectors.partitioningBy(s -> true));
        System.out.println("场景4 false 组 = " + allTrue.get(false)); // []

        // 场景5：空流分区——两个键都存在，值都是空集合。
        Map<Boolean, List<Integer>> empty = java.util.stream.Stream.<Integer>empty()
                .collect(Collectors.partitioningBy(n -> n > 0));
        System.out.println("场景5 空流分区 = " + empty); // {false=[], true=[]}

        // 场景6：实战——按是否成年分区，再分别取姓名。
        record Person(String name, int age) {}
        var adults = java.util.stream.Stream.of(new Person("Tom", 17), new Person("Jerry", 22))
                .collect(Collectors.partitioningBy(p -> p.age() >= 18,
                        Collectors.mapping(Person::name, Collectors.toList())));
        System.out.println("场景6 成年人姓名 = " + adults.get(true)); // [Jerry]
    }
}
