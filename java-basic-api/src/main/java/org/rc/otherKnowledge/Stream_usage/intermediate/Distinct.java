package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * Stream#distinct() —— 中间操作（去重）
 *
 * <p>【方法签名】Stream&lt;T&gt; distinct()</p>
 *
 * <p>【语义】
 *     去除流中的重复元素，保留"首次出现"的那个。判断依据是 equals()：
 *     内部使用 LinkedHashSet 记录已出现过的元素，因此顺序稳定（保留首次出现的顺序）。
 * </p>
 *
 * <p>【分类】中间操作 / 有状态 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 有状态：必须记住之前见过的所有元素，才能判断当前元素是否重复；
 *        内存复杂度 O(n)。并行流下需要合并各个子任务的 HashSet，代价更高。
 *     2. 依赖 equals() 和 hashCode()：自定义类如果不重写这两个方法，
 *        distinct 会按"对象地址"判断，内容相同的两个对象也会被当作不同元素。
 *     3. null 可以去重：LinkedHashSet 允许一个 null，多个 null 会被合并成一个。
 *     4. 保留的是"第一次出现"的元素本身（不是重新构造的对象）；
 *        如果后续 map 会改变元素，注意 distinct 的位置：
 *        map(...).distinct() 按映射后的值去重，distinct().map(...) 按原值去重。
 *     5. 基本类型流也有 distinct()，无装箱开销。
 *     6. 去重逻辑只针对当前流，不会修改数据源集合。
 * </p>
 *
 * <p>【典型用途】合并多来源数据后去重；统计"不同值的数量"；配合 sorted 得到排序去重结果。</p>
 */
public class Distinct {

    record Person(String name, int age) {}

    public static void main(String[] args) {
        // 场景1：字符串去重，保留首次出现顺序。
        List<String> result = Stream.of("a", "b", "a", "c", "b").distinct().toList();
        System.out.println("场景1 去重结果 = " + result); // [a, b, c]

        // 场景2：record 自动实现了 equals/hashCode，按内容去重。
        List<Person> people = List.of(
                new Person("Alice", 20),
                new Person("Alice", 20),  // 与上一个内容相同
                new Person("Bob", 25)
        );
        System.out.println("场景2 对象去重数量 = " + people.stream().distinct().count()); // 2

        // 场景3：普通类不重写 equals/hashCode 时，按对象地址判断——内容相同也视为不同。
        class PlainUser {
            final String name;
            PlainUser(String name) { this.name = name; }
            @Override public String toString() { return name; }
        }
        List<PlainUser> plain = List.of(new PlainUser("X"), new PlainUser("X"));
        System.out.println("场景3 未重写 equals 的去重数量 = " + plain.stream().distinct().count()); // 2

        // 场景4：null 元素去重——多个 null 合并为一个。
        List<String> withNull = java.util.Arrays.asList(null, "a", null, "b");
        System.out.println("场景4 含 null 去重 = " + withNull.stream().distinct().toList()); // [null, a, b]

        // 场景5：distinct 与 map 的顺序很重要。
        List<String> source = List.of("1", "01", "2");
        System.out.println("场景5 先 map 后 distinct = " + source.stream()
                .map(Integer::parseInt).distinct().toList()); // [1, 2]
        System.out.println("场景5 先 distinct 后 map = " + source.stream()
                .distinct().map(Integer::parseInt).toList()); // [1, 1, 2]

        // 场景6：distinct 不会修改源集合。
        List<String> original = new ArrayList<>(List.of("a", "a", "b"));
        original.stream().distinct().toList();
        System.out.println("场景6 源集合未被修改 = " + original); // [a, a, b]
    }
}
