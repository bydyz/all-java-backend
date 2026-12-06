package org.rc.otherKnowledge.Stream_usage.create;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * Stream.of(...) —— 创建流（静态工厂方法）
 *
 * <p>【方法签名】
 *     static &lt;T&gt; Stream&lt;T&gt; of(T t)                 // 单个元素
 *     static &lt;T&gt; Stream&lt;T&gt; of(T... values)           // 可变参数（元素序列）
 * </p>
 *
 * <p>【语义】用给定的 0~N 个元素直接构造一个顺序流。元素会按参数顺序依次流入流水线。</p>
 *
 * <p>【关键细节】
 *     1. of(T...) 底层就是 Arrays.stream(values)，所以传入的数组会被当作元素序列；
 *        如果传入的是 null 数组引用，会立即抛 NullPointerException。
 *     2. of(T t) 单元素重载允许 null：Stream.of((String) null) 得到"包含一个 null 的流"，
 *        与 of((String[]) null) 抛异常完全不是一回事，这是最常见的坑。
 *     3. of() 不带参数返回空流，等价于 Stream.empty()。
 *     4. 泛型推断：Stream.of(1, 2, 3) 推断为 Stream&lt;Integer&gt;；
 *        混合类型如 Stream.of(1, "a") 会推断为 Stream&lt;Object&gt; 或其公共父类型。
 *     5. 对于要知道元素具体类型的数组，用 of 时要小心：of(new int[]{1,2}) 只会产生
 *        一个元素（整个 int[]），拆包请用 Arrays.stream(int[])。
 * </p>
 *
 * <p>【执行时机】创建操作本身不处理元素，属于"构建流水线"阶段。</p>
 *
 * <p>【适用场景】临时造几条数据做测试；把少量离散值快速变成流；
 *    替代 Arrays.asList(...).stream() 的冗长写法。</p>
 */
public class Of {

    public static void main(String[] args) {
        // 场景1：多元素流。注意定义处的 T... 是可变参数，调用时可以写任意多个实参。
        Stream<String> stream = Stream.of("Java", "Stream", "API");
        // 终端操作 count() 触发流水线执行，此时才会真正数元素。
        System.out.println("场景1 元素个数 = " + stream.count()); // 3

        // 场景2：单元素流与"null 元素"的区别。
        Stream<String> oneNullElement = Stream.of((String) null); // 合法：流里有一个 null
        System.out.println("场景2 单元素 null 流数量 = " + oneNullElement.count()); // 1

        try {
            // 强制走到可变参数重载，传入 null 数组引用 -> 底层 Arrays.stream(null) 抛 NPE。
            Stream<String> nullArray = Stream.of((String[]) null);
            System.out.println(nullArray.count());
        } catch (NullPointerException e) {
            System.out.println("场景2 数组为 null 时抛异常: " + e.getClass().getSimpleName());
        }

        // 场景3：无参调用得到空流。
        System.out.println("场景3 空流数量 = " + Stream.of().count()); // 0

        // 场景4：数组的"陷阱"——of 把数组整体当作一个元素。
        int[] numbers = {1, 2, 3};
        Stream<int[]> wrong = Stream.of(numbers);    // 流中只有 1 个元素：整个数组
        Stream<Integer> right = Arrays.stream(numbers).boxed(); // 3 个元素：1、2、3
        System.out.println("场景4 Stream.of(int[]) 元素数 = " + wrong.count());       // 1
        System.out.println("场景4 Arrays.stream(int[]) 元素数 = " + right.count());   // 3

        // 场景5：类型推断。基本类型装箱后放入对象流。
        Stream<Integer> integerStream = Stream.of(10, 20, 30);
        List<Integer> collected = integerStream.toList(); // Java 16+ 的终端操作，等价于 collect(Collectors.toList())
        System.out.println("场景5 收集结果 = " + collected);

        // 场景6：of 常用于把集合"复制"成一个独立流，后续操作不会影响源集合。
        List<String> source = List.of("a", "b");
        long size = Stream.of("x", "y", "z").filter(source::contains).count();
        System.out.println("场景6 在源集合中的元素个数 = " + size); // 0，因为 source 只有 a、b
    }
}
