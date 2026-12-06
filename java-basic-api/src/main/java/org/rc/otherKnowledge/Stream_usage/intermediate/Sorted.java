package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/**
 * Stream#sorted() / Stream#sorted(Comparator&lt;? super T&gt;) —— 中间操作（排序）
 *
 * <p>【方法签名】
 *     Stream&lt;T&gt; sorted()                                  // 自然排序，元素需实现 Comparable
 *     Stream&lt;T&gt; sorted(Comparator&lt;? super T&gt; comparator) // 自定义比较器
 * </p>
 *
 * <p>【语义】
 *     对元素排序并返回"有序的新流"。排序是稳定的：
 *     对 Comparator 认为相等的元素，保留它们在原流中的相对顺序。
 *     无参版本要求元素类型实现 Comparable，否则运行时抛 ClassCastException。
 * </p>
 *
 * <p>【分类】中间操作 / 有状态 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 有状态且"全局性"：必须拿到全部元素才能排序，
 *        这是流水线中代价较高的操作；在无限流上使用会永远无法产出结果。
 *     2. sorted() 会把 Comparator 认为相等的元素都保留下来，去重要另外接 distinct()。
 *     3. sorted() 对 null 不友好：自然排序遇到 null 会 NPE；
 *        自定义比较器可用 Comparator.nullsLast(Comparator.naturalOrder())。
 *     4. 降序写法：Comparator.reverseOrder() 或 comparator.reversed()。
 *     5. 多字段排序：Comparator.comparing(User::getAge)
 *        .thenComparing(User::getName)；注意 comparing 要求键类型实现 Comparable。
 *     6. 排序会改变元素顺序，但不会修改数据源集合本身。
 *     7. 如果数据源本身有序（如有序 List），sorted 会保持稳定排序语义。
 * </p>
 */
public class Sorted {

    record Student(String name, int score, int age) {}

    public static void main(String[] args) {
        // 场景1：自然排序——Integer 实现了 Comparable。
        System.out.println("场景1 自然升序 = " + Stream.of(3, 1, 2).sorted().toList()); // [1, 2, 3]

        // 场景2：自定义比较器降序。
        System.out.println("场景2 降序 = " + Stream.of(3, 1, 2)
                .sorted(Comparator.reverseOrder()).toList()); // [3, 2, 1]

        // 场景3：对象按某个字段排序。
        List<Student> students = List.of(
                new Student("Alice", 85, 20),
                new Student("Bob", 92, 19),
                new Student("Charlie", 85, 22)
        );
        System.out.println("场景3 按分数升序 = " + students.stream()
                .sorted(Comparator.comparingInt(Student::score)).toList());

        // 场景4：多条件排序——先按分数降序，同分再按年龄升序。
        List<String> ranked = students.stream()
                .sorted(Comparator.comparingInt(Student::score).reversed()
                        .thenComparingInt(Student::age))
                .map(s -> s.name() + ":" + s.score())
                .toList();
        System.out.println("场景4 多字段排序 = " + ranked); // [Bob:92, Alice:85, Charlie:85]

        // 场景5：含 null 的集合排序——用 nullsLast/nullsFirst 避免 NPE。
        List<String> withNull = java.util.Arrays.asList("b", null, "a");
        System.out.println("场景5 null 放最后 = " + withNull.stream()
                .sorted(Comparator.nullsLast(Comparator.naturalOrder())).toList()); // [a, b, null]

        // 场景6：稳定排序演示——分数相同的 Alice 和 Charlie 保持原始先后顺序。
        System.out.println("场景6 稳定性 = " + students.stream()
                .sorted(Comparator.comparingInt(Student::score))
                .map(Student::name).toList()); // [Alice, Charlie, Bob]

        // 场景7：sorted + distinct 组合得到"排序去重"。
        System.out.println("场景7 排序去重 = " + Stream.of(3, 1, 2, 1)
                .sorted().distinct().toList()); // [1, 2, 3]

        // 场景8：错误示范——元素未实现 Comparable 时，终端操作阶段抛 ClassCastException。
        try {
            Stream.of(new Object(), new Object()).sorted().count();
        } catch (ClassCastException e) {
            System.out.println("场景8 无 Comparable 抛异常: " + e.getClass().getSimpleName());
        }
    }
}
