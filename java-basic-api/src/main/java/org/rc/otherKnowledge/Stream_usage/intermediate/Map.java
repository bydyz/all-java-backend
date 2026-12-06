package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

/**
 * Stream#map(Function&lt;? super T, ? extends R&gt; mapper) —— 中间操作（元素映射/转换）
 *
 * <p>【方法签名】&lt;R&gt; Stream&lt;R&gt; map(Function&lt;? super T, ? extends R&gt; mapper)</p>
 *
 * <p>【语义】
 *     对流中每个元素调用 mapper.apply(element)，用返回值"替换"原元素，
 *     得到一个元素类型可能完全不同的新流。一对一转换：输入 N 个元素，输出 N 个元素。
 * </p>
 *
 * <p>【分类】中间操作 / 无状态 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. map 可以改变元素类型：Stream&lt;String&gt; -&gt; Stream&lt;Integer&gt;。
 *        类型由 mapper 的返回值推断；必要时显式写泛型：
 *        stream.&lt;Integer&gt;map(s -&gt; s.length())。
 *     2. 每个元素只会被映射一次；如果 mapper 返回 null，流中就会出现 null 元素，
 *        下游操作（如 String::toUpperCase）可能抛 NPE，可用 filter(Objects::nonNull) 兜底。
 *     3. mapper 应无副作用：不要在 map 里修改集合/数据库，
 *        那属于 forEach 的职责；map 专注"值转换"。
 *     4. 若 mapper 的返回值本身是 Stream/Collection，map 会得到"流的流"，
 *        此时应改用 flatMap 做扁平化。
 *     5. 基本类型流有专用 map：IntStream.map(IntUnaryOperator) 返回 IntStream；
 *        想转成对象流用 mapToObj。
 *     6. map 是惰性的：只有终端操作触发时才真正调用 mapper。
 * </p>
 *
 * <p>【典型用途】提取对象字段（User::getName）、字符串转大写、类型转换、计算派生值。</p>
 */
public class Map {

    record User(String name, int age) {}

    public static void main(String[] args) {
        List<User> users = List.of(new User("alice", 18), new User("bob", 25));

        // 场景1：提取字段——Stream<User> -> Stream<String>。
        List<String> names = users.stream().map(User::name).toList();
        System.out.println("场景1 姓名 = " + names); // [alice, bob]

        // 场景2：转换值——字符串大写。方法引用等价于 s -> s.toUpperCase(Locale.ROOT)。
        List<String> upper = names.stream().map(s -> s.toUpperCase(Locale.ROOT)).toList();
        System.out.println("场景2 大写 = " + upper); // [ALICE, BOB]

        // 场景3：类型转换——Stream<String> -> Stream<Integer>。
        List<Integer> lengths = upper.stream().map(String::length).toList();
        System.out.println("场景3 名字长度 = " + lengths); // [5, 3]

        // 场景4：map 与 filter 组合：先筛后转是流水线经典模式。
        List<String> adultNames = users.stream()
                .filter(u -> u.age() >= 18)
                .map(u -> u.name() + "(" + u.age() + ")")
                .toList();
        System.out.println("场景4 格式化输出 = " + adultNames);

        // 场景5：mapper 返回 null 会把 null 放入流中，下游要小心。
        Stream<String> withNull = Stream.of("hello", "").map(s -> s.isEmpty() ? null : s);
        long nullCount = withNull.filter(java.util.Objects::isNull).count();
        System.out.println("场景5 null 元素个数 = " + nullCount); // 1

        // 场景6：map 返回集合时得到"流的流"——此时应改用 flatMap。
        List<List<String>> nested = Stream.of("a,b", "c,d")
                .map(s -> List.of(s.split(",")))
                .toList();
        System.out.println("场景6 map 得到嵌套结构 = " + nested); // [[a, b], [c, d]]

        // 场景7：map 是惰性的——这个 lambda 只有在终端操作执行时才会被调用。
        Stream<Integer> lazy = Stream.of(1, 2, 3).map(i -> {
            System.out.println("   " + i + " 被映射一次");
            return i * 10;
        });
        System.out.println("场景7 尚未触发终端操作");
        System.out.println("场景7 结果 = " + lazy.toList());
    }
}
