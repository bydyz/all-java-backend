package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * Stream#filter(Predicate&lt;? super T&gt; predicate) —— 中间操作
 *
 * <p>【方法签名】Stream&lt;T&gt; filter(Predicate&lt;? super T&gt; predicate)</p>
 *
 * <p>【语义】
 *     保留使 predicate.test(element) 返回 true 的元素，返回一个新的 Stream。
 *     它是流处理中最基础、最常用的"筛子"：先过滤，再做转换/聚合。
 * </p>
 *
 * <p>【分类】中间操作 / 无状态 / 非短路。</p>
 *
 * <p>【参数】
 *     predicate：断言函数。接受一个元素返回 boolean。
 *     注意函数式接口 Predicate 的 test() 不能抛受检异常；
 *     若逻辑中有 IO 等受检异常，需要在 lambda 内部 try-catch 包装成运行时异常。
 * </p>
 *
 * <p>【返回】一个新的 Stream，只包含满足条件的元素；原流与数据源不受影响。</p>
 *
 * <p>【执行时机】惰性：调用 filter() 时什么也不做，只是把断言"挂"到流水线上；
 *     只有遇到终端操作时才逐个元素调用 predicate。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. predicate 应该是"无副作用"的纯判断：不要在里面修改外部计数器或集合，
 *        并行流下会产生竞态条件。
 *     2. 过滤条件要考虑 null：list.stream().filter(Objects::nonNull) 可去掉 null 元素。
 *     3. 多个 filter 串联等价于把所有条件用 &amp;&amp; 合并，但拆分写法可读性更好；
 *        性能上多遍历几次流水线节点，通常可通过 JVM 内联优化。
 *     4. filter 不改变元素类型，也不改变相对顺序。
 *     5. 断言全部返回 false 时得到空流，后续终端操作返回中性值（0/Optional.empty 等）。
 * </p>
 */
public class Filter {

    record Person(String name, int age, String city) {}

    public static void main(String[] args) {
        List<Person> people = List.of(
                new Person("Alice", 17, "北京"),
                new Person("Bob", 20, "上海"),
                new Person("Charlie", 25, "北京"),
                new Person("David", 15, "广州")
        );

        // 场景1：基础过滤——留下 age >= 18 的成年人。
        // filter 返回新流，随后 toList() 才真正触发遍历。
        List<Person> adults = people.stream()
                .filter(p -> p.age() >= 18)
                .toList();
        System.out.println("场景1 成年人 = " + adults);

        // 场景2：多条件组合（&&）。等价于写两个 filter，但这里更紧凑。
        List<Person> beijingAdults = people.stream()
                .filter(p -> p.age() >= 18 && "北京".equals(p.city()))
                .toList();
        System.out.println("场景2 北京成年人 = " + beijingAdults);

        // 场景3：多个 filter 串联——每一步都"收窄"元素集合，可读性更好。
        List<Person> chained = people.stream()
                .filter(p -> p.age() >= 18)            // 先筛年龄
                .filter(p -> p.name().startsWith("B"))  // 再筛名字
                .toList();
        System.out.println("场景3 串联过滤 = " + chained); // [Person[name=Bob, ...]]

        // 场景4：过滤 null。使用 Objects::nonNull 方法引用，避免 NPE。
        List<String> withNull = java.util.Arrays.asList("a", null, "b", null);
        List<String> noNull = withNull.stream().filter(Objects::nonNull).toList();
        System.out.println("场景4 去 null = " + noNull); // [a, b]

        // 场景5：filter 之后再映射，是流水线最常见的组合方式。
        List<String> adultNames = people.stream()
                .filter(p -> p.age() >= 18)
                .map(Person::name)
                .toList();
        System.out.println("场景5 成年人姓名 = " + adultNames); // [Bob, Charlie]

        // 场景6：空结果不会抛异常。
        List<Person> none = people.stream().filter(p -> p.age() > 100).toList();
        System.out.println("场景6 空结果数量 = " + none.size()); // 0

        // 场景7：错误示范——在 predicate 中修改外部状态，在并行流下不安全。
        // int[] counter = {0};
        // people.parallelStream().filter(p -> { counter[0]++; return true; }).count(); // 竞态！
    }
}
