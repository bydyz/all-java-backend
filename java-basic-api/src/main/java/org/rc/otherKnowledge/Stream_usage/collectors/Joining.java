package org.rc.otherKnowledge.Stream_usage.collectors;

import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Collectors.joining(delimiter, prefix, suffix) —— 收集器（字符串拼接）
 *
 * <p>【方法签名】
 *     Collector&lt;CharSequence, ?, String&gt; joining()
 *     Collector&lt;CharSequence, ?, String&gt; joining(CharSequence delimiter)
 *     Collector&lt;CharSequence, ?, String&gt; joining(CharSequence delimiter,
 *                                                 CharSequence prefix, CharSequence suffix)
 * </p>
 *
 * <p>【语义】
 *     把流中的 CharSequence 元素（String 等）拼接成一个字符串。
 *     三个参数分别控制分隔符、前缀、后缀。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 元素类型必须是 CharSequence；对象流要先 map(Object::toString) 或
 *        mapping(x -&gt; ..., joining(...))。
 *     2. 底层用 StringJoiner/StringBuilder，避免 reduce("", (a,b) -&gt; a+b) 的
 *        O(n²) 字符串拷贝问题——这是 joining 存在的主要意义。
 *     3. 空流拼接结果：无前后缀时是 ""；有前后缀时是 prefix + suffix。
 *     4. parallel 安全：并行流下会合并各分片的 StringBuilder，结果仍保持遇见顺序。
 *     5. 元素为 null 时会拼接成 "null" 字符串（String.valueOf(null)），
 *        不抛异常，但通常应先过滤掉 null。
 * </p>
 *
 * <p>【典型用途】把列表拼成逗号分隔字符串；生成 SQL IN 子句；
 *    把对象字段拼接成日志文本。</p>
 */
public class Joining {

    public static void main(String[] args) {
        // 场景1：无分隔符直接拼接。
        System.out.println("场景1 joining() = " + Stream.of("a", "b", "c").collect(Collectors.joining())); // abc

        // 场景2：逗号分隔——最常用的写法。
        System.out.println("场景2 逗号分隔 = " + Stream.of("a", "b", "c")
                .collect(Collectors.joining(", "))); // a, b, c

        // 场景3：带前缀和后缀——生成类似 [a|b|c] 的格式。
        System.out.println("场景3 前后缀 = " + Stream.of("a", "b", "c")
                .collect(Collectors.joining("|", "[", "]"))); // [a|b|c]

        // 场景4：对象流先映射成字符串再拼接。
        record User(String name, int age) {}
        String names = Stream.of(new User("Alice", 20), new User("Bob", 25))
                .map(u -> u.name() + "(" + u.age() + ")")
                .collect(Collectors.joining("; "));
        System.out.println("场景4 对象拼接 = " + names); // Alice(20); Bob(25)

        // 场景5：空流的拼接结果。
        System.out.println("场景5 空流无前后缀 = [" + Stream.<String>empty().collect(Collectors.joining()) + "]"); // []
        System.out.println("场景5 空流有前后缀 = " + Stream.<String>empty().collect(Collectors.joining(",", "<", ">"))); // <>

        // 场景6：与 reduce 拼接对比——大列表中 joining 性能显著更好。
        String byReduce = Stream.of("a", "b", "c").reduce("", (a, b) -> a + "," + b);
        String byJoining = Stream.of("a", "b", "c").collect(Collectors.joining(","));
        System.out.println("场景6 reduce = " + byReduce + ", joining = " + byJoining);
        // 注意 reduce 版本开头多了一个逗号，也说明手写拼接容易出错

        // 场景7：含 null 元素会拼成 "null"。
        String withNull = java.util.Arrays.asList("a", null, "c").stream()
                .collect(Collectors.joining("-"));
        System.out.println("场景7 含 null = " + withNull); // a-null-c
    }
}
