package org.rc.otherKnowledge.Stream_usage.create;

import java.util.stream.Stream;

/**
 * Stream.empty() —— 创建流（空流）
 *
 * <p>【方法签名】static &lt;T&gt; Stream&lt;T&gt; empty()</p>
 *
 * <p>【语义】返回一个不包含任何元素的顺序流。它的 count() 恒为 0，
 *    任何终端操作都会立即返回"中性值"：count=0、findFirst=Optional.empty、
 *    reduce 有初值时返回初值、collect(Collectors.toList()) 返回空列表。</p>
 *
 * <p>【关键细节】
 *     1. empty() 是泛型方法，返回值类型完全由赋值目标或上下文推断，没有"元素类型信息"，
 *        因此 Stream.empty().count() 这种写法无法推断 T，通常要写成 Stream.&lt;String&gt;empty()。
 *     2. 空流也是"一次性"的：同一个 Stream 对象被消费过一次后，不能再次被终端操作使用。
 *     3. 与 Stream.of() 完全等价，二者都常作为条件分支里的"兜底流"。
 * </p>
 *
 * <p>【典型用途】
 *     - 分支返回：条件不满足时返回空流，保证方法签名始终是 Stream，调用方可以无脑链式调用。
 *     - flatMap 的兜底：x -&gt; x == null ? Stream.empty() : Stream.of(x)。
 *     - 初始化累加变量或构造测试数据。
 * </p>
 */
public class Empty {

    public static void main(String[] args) {
        // 场景1：显式指定泛型，避免 x -> Stream.empty() 场景中无法推断元素类型。
        Stream<String> empty = Stream.empty();
        System.out.println("场景1 元素个数 = " + empty.count()); // 0

        // 场景2：终端操作对空流的返回值规律。
        System.out.println("场景2 findFirst = " + Stream.<String>empty().findFirst());       // Optional.empty
        System.out.println("场景2 reduce 有初值 = " + Stream.<Integer>empty().reduce(100, Integer::sum)); // 100
        System.out.println("场景2 reduce 无初值 = " + Stream.<Integer>empty().reduce(Integer::sum));       // Optional.empty
        System.out.println("场景2 collect = " + Stream.<String>empty().toList());            // []

        // 场景3：作为条件分支的兜底，调用方无需关心"有没有数据"。
        boolean hasData = false;
        Stream<String> data = hasData ? Stream.of("a", "b") : Stream.empty();
        System.out.println("场景3 结果 = " + data.toList()); // []

        // 场景4：空流不代表"null 流"。空流可以安全地进行任何流操作。
        String[] result = Stream.<String>empty().map(String::toUpperCase).toArray(String[]::new);
        System.out.println("场景4 数组长度 = " + result.length); // 0
    }
}
