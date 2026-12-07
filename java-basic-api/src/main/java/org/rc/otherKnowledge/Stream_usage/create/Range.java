package org.rc.otherKnowledge.Stream_usage.create;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/**
 * IntStream.range / IntStream.rangeClosed（以及 LongStream 同名方法）—— 按数值区间创建流
 *
 * <p>【方法签名】
 *     static IntStream  range(int startInclusive, int endExclusive)       // [start, end)
 *     static IntStream  rangeClosed(int startInclusive, int endInclusive) // [start, end]
 *     static LongStream range(long startInclusive, long endExclusive)
 *     static LongStream rangeClosed(long startInclusive, long endInclusive)
 * </p>
 *
 * <p>【语义】生成一个"顺序递增 1"的整数序列流。
 *     range 不含 end；rangeClosed 含 end。
 *     如果 start &gt;= end（或 start &gt; end 对 closed 而言），返回空流，不抛异常。</p>
 *
 * <p>【关键细节】
 *     1. 这是"按索引遍历"的标准做法：IntStream.range(0, list.size())
 *        可替代传统 for 循环，且能直接接入 map/filter/collect 流水线。
 *     2. 没有 DoubleStream.range（浮点数递增有精度问题），需要时用
 *        IntStream.range(...).mapToDouble(i -&gt; i / 10.0)。
 *     3. range 生成的流是"有序、大小已知"的，某些终端操作（count、toArray）
 *        可以利用 size 做优化。
 *     4. 超大区间（如 range(0, Integer.MAX_VALUE)）会生成海量元素，
 *        务必配合 limit() 或短路操作。
 *     5. rangeClosed 在 end == Integer.MAX_VALUE 时会正常结束（内部用 long 控制），
 *        不会溢出导致死循环。
 * </p>
 *
 * <p>【典型用途】按索引访问列表；生成 1..N 序号；矩阵/网格的下标遍历。</p>
 */
public class Range {

    public static void main(String[] args) {
        // 场景1：range 左闭右开。
        // 基本类型数组不能直接拼接到字符串（会打印 [I@...），需用 Arrays.toString()。
        System.out.println("场景1 range(1, 5) = " + Arrays.toString(IntStream.range(1, 5).toArray())); // [1, 2, 3, 4]

        // 场景2：rangeClosed 两端都包含。
        System.out.println("场景2 rangeClosed(1, 5) = " + Arrays.toString(IntStream.rangeClosed(1, 5).toArray())); // [1, 2, 3, 4, 5]

        // 场景3：非法区间返回空流，而不是抛异常。
        System.out.println("场景3 range(5, 1) 长度 = " + IntStream.range(5, 1).count());                 // 0
        System.out.println("场景3 rangeClosed(5, 4) 长度 = " + IntStream.rangeClosed(5, 4).count());     // 0

        // 场景4：按索引遍历 List——比 for 循环更适合后续链式处理。
        var names = java.util.List.of("Alice", "Bob", "Charlie");
        String result = IntStream.range(0, names.size())
                .filter(i -> i % 2 == 0)                  // 只要偶数下标
                .mapToObj(i -> i + ":" + names.get(i))    // 基本类型流转对象流
                .reduce("", (a, b) -> a.isEmpty() ? b : a + ", " + b);
        System.out.println("场景4 偶数下标元素 = " + result); // 0:Alice, 2:Charlie

        // 场景5：LongStream 处理超出 int 范围的序号。
        System.out.println("场景5 LongStream.rangeClosed = " + Arrays.toString(
                LongStream.rangeClosed(1_000_000_000L, 1_000_000_003L).toArray()));

        // 场景6：用区间生成浮点序列（DoubleStream 没有 range）。
        double[] decimals = IntStream.range(0, 5).mapToDouble(i -> i / 10.0).toArray();
        System.out.println("场景6 浮点序列 = " + java.util.Arrays.toString(decimals)); // [0.0, 0.1, 0.2, 0.3, 0.4]

        // 场景7：求和、计数等聚合一行搞定。
        System.out.println("场景7 1..100 求和 = " + IntStream.rangeClosed(1, 100).sum()); // 5050
    }
}
