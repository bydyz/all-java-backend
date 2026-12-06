package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.groupingBy(classifier, downstream, mapSupplier) —— 收集器（分组）
 *
 * <p>【方法签名】（重载）
 *     Collector&lt;T, ?, Map&lt;K, List&lt;T&gt;&gt;&gt; groupingBy(Function&lt;? super T, K&gt; classifier)
 *     Collector&lt;T, ?, Map&lt;K, D&gt;&gt;         groupingBy(classifier, Collector&lt;? super T, A, D&gt; downstream)
 *     Collector&lt;T, ?, M&gt;                  groupingBy(classifier, mapSupplier, downstream)
 *     // 并发版本：groupingByConcurrent(...)，返回 ConcurrentMap
 * </p>
 *
 * <p>【语义】
 *     按 classifier 计算出的 key 把元素分组，每组的值由 downstream 收集器决定。
 *     默认 downstream 是 toList()，即得到 Map&lt;K, List&lt;T&gt;&gt;。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 它是 SQL GROUP BY 的函数式等价物，是 Collectors 中最 powerful 的 API 之一。
 *     2. 多级分组：groupingBy 嵌套 groupingBy，得到 Map&lt;K1, Map&lt;K2, List&lt;T&gt;&gt;&gt;。
 *     3. 下游收集器可以是 toSet()/counting()/summingInt()/mapping() 等，
 *        组合出复杂的聚合逻辑。
 *     4. 默认返回 HashMap，不保证顺序；传 TreeMap::new 可让分组键有序。
 *     5. classifier 返回 null 时会导致 NPE（HashMap 允许 null 键，但某些下游收集器不允许）；
 *        建议显式处理 null。
 *     6. groupingByConcurrent 在并行流中性能更好，但返回的是 ConcurrentMap，
 *        且其 downstream 必须是并发安全的收集器。
 * </p>
 *
 * <p>【典型用途】按部门统计员工、按类型汇总金额、多级分类报表。</p>
 */
public class GroupingBy {

    record Employee(String dept, String name, int salary, String city) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("研发", "Alice", 20000, "北京"),
                new Employee("研发", "Bob", 25000, "上海"),
                new Employee("销售", "Charlie", 15000, "北京"),
                new Employee("销售", "David", 18000, "北京")
        );

        // 场景1：按部门分组，默认下游是 toList()。
        Map<String, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept));
        System.out.println("场景1 按部门分组 = " + byDept);

        // 场景2：指定下游收集器 counting()——统计每组人数。
        Map<String, Long> countByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, Collectors.counting()));
        System.out.println("场景2 各部门人数 = " + countByDept); // {研发=2, 销售=2}

        // 场景3：下游用 summingInt 求各部门薪资总和。
        Map<String, Integer> salaryByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, Collectors.summingInt(Employee::salary)));
        System.out.println("场景3 各部门薪资 = " + salaryByDept); // {研发=45000, 销售=33000}

        // 场景4：多级分组——先按部门，再按城市。
        Map<String, Map<String, List<Employee>>> byDeptAndCity = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept,
                        Collectors.groupingBy(Employee::city)));
        System.out.println("场景4 二级分组 = " + byDeptAndCity);

        // 场景5：下游用 mapping 先映射到名字，再收集为 Set。
        Map<String, Set<String>> namesByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept,
                        Collectors.mapping(Employee::name, Collectors.toSet())));
        System.out.println("场景5 部门员工姓名 = " + namesByDept);

        // 场景6：指定 TreeMap 让分组键有序。
        Map<String, List<Employee>> sortedKeys = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.toList()));
        System.out.println("场景6 有序键分组 = " + sortedKeys.keySet());

        // 场景7：groupingByConcurrent——并行流中更高效，返回 ConcurrentMap。
        var concurrent = employees.parallelStream()
                .collect(Collectors.groupingByConcurrent(Employee::dept, Collectors.counting()));
        System.out.println("场景7 并发分组 = " + concurrent);

        // 场景8：空流分组得到空 Map。
        System.out.println("场景8 空流 = " + Stream.<Employee>empty().collect(Collectors.groupingBy(Employee::dept)));
    }
}
