package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * toArray() / toArray(IntFunction&lt;A[]&gt;) —— 终端操作（转数组）
 *
 * <p>【方法签名】
 *     Object[]       toArray()
 *     &lt;A&gt; A[]        toArray(IntFunction&lt;A[]&gt; generator)  // generator 接收流大小，返回新数组
 *     int[]          IntStream.toArray()    // 基本类型流专用版本，无装箱
 * </p>
 *
 * <p>【语义】把流中的元素收集到一个数组中。
 *     无参版本返回 Object[]（元素类型信息丢失）；
 *     带生成器版本可以指定数组类型，常见的写法是方法引用 String[]::new / Integer[]::new。
 * </p>
 *
 * <p>【分类】终端操作 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. String[]::new 是 IntFunction&lt;String[]&gt; 的方法引用：
 *        参数 n 是数组的长度，返回 new String[n]。
 *     2. 不能把 Object[] 强转为 String[]（ClassCastException），
 *        要用带生成器的重载。
 *     3. 含 null 元素的流也能转成数组，数组对应位置为 null。
 *     4. 并行流下 toArray 仍能保持元素的遇见顺序（有序流）。
 *     5. 基本类型流（IntStream 等）的 toArray() 直接返回 int[]/long[]/double[]，
 *        没有装箱开销。
 *     6. 返回的是"新数组"，修改它不会影响数据源。
 * </p>
 *
 * <p>【典型用途】与只接受数组的旧 API 交互；需要固定长度/随机访问的数据结构时。</p>
 */
public class ToArray {

    public static void main(String[] args) {
        List<String> list = List.of("a", "b", "c");

        // 场景1：无参 toArray() -> Object[]，不能当 String[] 用。
        Object[] objects = list.stream().toArray();
        System.out.println("场景1 Object[] 内容 = " + Arrays.toString(objects));
        try {
            String[] wrong = (String[]) objects; // 运行时类型确实是 Object[]
            System.out.println(wrong.length);
        } catch (ClassCastException e) {
            System.out.println("场景1 强转 String[] 抛异常: " + e.getClass().getSimpleName());
        }

        // 场景2：带生成器，得到真正的 String[]。
        String[] strings = list.stream().toArray(String[]::new);
        System.out.println("场景2 String[] 内容 = " + Arrays.toString(strings));

        // 场景3：generator 是 IntFunction，参数是流的元素个数。
        Integer[] integers = Stream.of(1, 2, 3, 4)
                .toArray(size -> {
                    System.out.println("场景3 生成器收到 size = " + size);
                    return new Integer[size];
                });
        System.out.println("场景3 结果 = " + Arrays.toString(integers));

        // 场景4：基本类型流直接得到 int[]，无装箱。
        int[] ints = IntStream.rangeClosed(1, 5).toArray();
        System.out.println("场景4 int[] = " + Arrays.toString(ints));

        // 场景5：含 null 的流。
        String[] withNull = java.util.Arrays.asList("a", null, "c").stream().toArray(String[]::new);
        System.out.println("场景5 含 null 数组 = " + Arrays.toString(withNull));

        // 场景6：修改返回的数组不影响源集合。
        String[] copy = list.stream().toArray(String[]::new);
        copy[0] = "Z";
        System.out.println("场景6 源集合 = " + list); // [a, b, c]
    }
}
