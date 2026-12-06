package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.mapping(mapper, downstream) / Collectors.collectingAndThen(upstream, finisher)
 * —— 收集器适配器
 *
 * <p>【方法签名】
 *     Collector&lt;T, ?, R&gt; mapping(Function&lt;? super T, ? extends U&gt; mapper,
 *                                  Collector&lt;? super U, A, R&gt; downstream)
 *     Collector&lt;T, ?, R&gt; collectingAndThen(Collector&lt;T, A, R&gt; upstream,
 *                                           Function&lt;R, RR&gt; finisher)
 * </p>
 *
 * <p>【语义】
 *     - mapping：在收集之前先对每个元素做一次映射，等价于
 *       stream.map(mapper).collect(downstream)，但能直接嵌在 groupingBy 里。
 *     - collectingAndThen：收集完成后再对结果做一次转换（finisher），
 *       例如把 List 变成 UnmodifiableList，或从 Optional 中取值。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. mapping 的价值主要在"分组后再映射"：
 *        groupingBy(Dept, mapping(Employee::getName, toList()))。
 *     2. collectingAndThen 的 finisher 在并行流中只执行一次（所有分片合并后），
 *        适合做"最后一步收紧"。
 *     3. collectingAndThen 的返回类型 RR 可以与上游 R 不同。
 *     4. finishing 阶段的常见用途：
 *        - 包装不可修改集合：Collectors.collectingAndThen(toList(), Collections::unmodifiableList)
 *        - 从 maxBy 的 Optional 中取值：collectingAndThen(maxBy(c), Optional::get)
 *          ⚠ 空流时会抛 NoSuchElementException，要谨慎。
 *     5. mapper/finisher 应无副作用，否则并行流下行为不可靠。
 * </p>
 */
public class MappingAndCollectingAndThen {

    record Employee(String dept, String name, int salary) {}

    public static void main(String[] args) {
        // 场景1：mapping 单独使用——先转大写再收集（等价于 map + toList）。
        List<String> upper = Stream.of("a", "b")
                .collect(Collectors.mapping(String::toUpperCase, Collectors.toList()));
        System.out.println("场景1 mapping = " + upper); // [A, B]

        // 场景2：mapping 作为 groupingBy 下游——分组后只保留姓名。
        var namesByDept = Stream.of(
                        new Employee("研发", "Alice", 20000),
                        new Employee("研发", "Bob", 25000),
                        new Employee("销售", "Charlie", 15000))
                .collect(Collectors.groupingBy(
                        Employee::dept,
                        Collectors.mapping(Employee::name, Collectors.toList())
                ));
        System.out.println("场景2 分组姓名 = " + namesByDept);

        // 场景3：mapping + toSet 做分组去重。
        Set<String> uniqueNames = Stream.of("a", "b", "a")
                .collect(Collectors.mapping(String::toUpperCase, Collectors.toSet()));
        System.out.println("场景3 去重大写 = " + uniqueNames); // [A, B]

        // 场景4：collectingAndThen——收集后包装成不可修改列表。
        List<String> unmodifiable = Stream.of("x", "y")
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        java.util.Collections::unmodifiableList
                ));
        try {
            unmodifiable.add("z");
        } catch (UnsupportedOperationException e) {
            System.out.println("场景4 不可修改列表抛异常: " + e.getClass().getSimpleName());
        }

        // 场景5：collectingAndThen 改变结果类型——List -> 拼接字符串。
        String csv = Stream.of("a", "b", "c")
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> String.join(",", list)
                ));
        System.out.println("场景5 List -> 字符串 = " + csv); // a,b,c

        // 场景6：collectingAndThen 搭配 maxBy，把 Optional 拆开（流非空时才安全）。
        int max = Stream.of(1, 5, 3)
                .collect(Collectors.collectingAndThen(
                        Collectors.maxBy(Comparator.<Integer>naturalOrder()),
                        o -> o.orElse(0)
                ));
        System.out.println("场景6 拆 Optional = " + max); // 5

        // 场景7：finisher 在并行流中只执行一次。
        Stream.of(1, 2, 3, 4).parallel()
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> { System.out.println("场景7 finisher 执行，大小=" + list.size()); return list; }
                ));
    }
}
