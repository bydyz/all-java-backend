package org.rc.otherKnowledge.Stream_usage.create;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Arrays.stream(...) —— 从数组创建流
 *
 * <p>【方法签名】（重载较多，按数组类型分派）
 *     static &lt;T&gt; Stream&lt;T&gt;     stream(T[] array)
 *     static        IntStream    stream(int[] array)
 *     static        LongStream   stream(long[] array)
 *     static        DoubleStream stream(double[] array)
 *     // 三个带区间重载：[startInclusive, endExclusive)
 *     static        IntStream    stream(int[] array, int startInclusive, int endExclusive)
 *     static        LongStream   stream(long[] array, int startInclusive, int endExclusive)
 *     static        DoubleStream stream(double[] array, int startInclusive, int endExclusive)
 * </p>
 *
 * <p>【语义】把数组包装成流。对象数组得到 Stream&lt;T&gt;，
 *    基本类型数组得到对应的基本类型流（IntStream/LongStream/DoubleStream），
 *    后者可避免装箱开销，并提供 sum()/average() 等专用方法。</p>
 *
 * <p>【关键细节】
 *     1. 区间重载遵循"左闭右开"：[start, end)，end 可以取 array.length。
 *        索引越界会抛 ArrayIndexOutOfBoundsException。
 *     2. 数组为 null 时立即抛 NullPointerException（与 Stream.of((T[]) null) 一致）。
 *     3. 不支持 boolean[]、char[]、byte[]、short[]、float[]：
 *        没有对应基本类型流，只能先转换或直接按对象数组处理。
 *     4. 基本类型流要接入对象流流水线时，用 boxed()；
 *        对象流要转基本类型流，用 mapToInt()/mapToLong()/mapToDouble()。
 *     5. Arrays.stream(array) 与 Stream.of(array) 的区别：
 *        对 int[] 而言，前者产生 3 个 int 元素，后者只产生 1 个 int[] 元素。
 * </p>
 */
public class ArraysStream {

    public static void main(String[] args) {
        // 场景1：对象数组 -> Stream<T>。
        String[] words = {"Java", "Stream", "Demo"};
        Stream<String> wordStream = Arrays.stream(words);
        System.out.println("场景1 结果 = " + wordStream.toList());

        // 场景2：基本类型数组 -> IntStream，可直接 sum() 而无需装箱。
        int[] numbers = {1, 2, 3, 4, 5};
        IntStream intStream = Arrays.stream(numbers);
        System.out.println("场景2 求和 = " + intStream.sum()); // 15

        // 场景3：区间重载，左闭右开 [1, 4) -> 取出索引 1、2、3 的元素。
        // 注意：基本类型数组直接拼接字符串会打印 [I@xxxx（对象地址），
        // 必须用 Arrays.toString() 才能看到元素内容。
        System.out.println("场景3 区间切片 = " + Arrays.toString(Arrays.stream(numbers, 1, 4).toArray())); // [2, 3, 4]

        // 场景4：long / double 数组同理，有各自专用的聚合方法。
        long[] longs = {10L, 20L, 30L};
        double[] doubles = {1.5, 2.5};
        System.out.println("场景4 long 求和 = " + Arrays.stream(longs).sum());
        System.out.println("场景4 double 平均 = " + Arrays.stream(doubles).average().orElse(0.0));

        // 场景5：基本类型流转对象流，用 boxed()；之后才能收集到 List<Integer>。
        List<Integer> boxed = Arrays.stream(numbers).boxed().toList();
        System.out.println("场景5 boxed 结果 = " + boxed);

        // 场景6：与 Stream.of 的差异。
        System.out.println("场景6 Arrays.stream(int[]) 元素数 = " + Arrays.stream(numbers).count()); // 5
        System.out.println("场景6 Stream.of(int[]) 元素数 = " + Stream.of(numbers).count());         // 1

        // 场景7：数组为 null 时抛 NPE。
        try {
            int[] nullArray = null;
            Arrays.stream(nullArray);
        } catch (NullPointerException e) {
            System.out.println("场景7 null 数组抛异常: " + e.getClass().getSimpleName());
        }
    }
}
