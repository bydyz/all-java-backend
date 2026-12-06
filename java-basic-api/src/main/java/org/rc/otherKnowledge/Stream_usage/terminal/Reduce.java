package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * reduce(...) —— 终端操作（归约：把流"折叠"成单个值）
 *
 * <p>【方法签名】三个重载
 *     T       reduce(T identity, BinaryOperator&lt;T&gt; accumulator)
 *     Optional&lt;T&gt; reduce(BinaryOperator&lt;T&gt; accumulator)
 *     &lt;U&gt; U     reduce(U identity, BiFunction&lt;U, ? super T, U&gt; accumulator,
 *                     BinaryOperator&lt;U&gt; combiner)
 * </p>
 *
 * <p>【语义】
 *     反复把"当前累积值"和"下一个元素"交给累加函数，直到所有元素处理完毕，
 *     得到一个最终结果。它是 map/filter/sum/count 等操作的泛化形式。
 * </p>
 *
 * <p>【分类】终端操作 / 非短路。</p>
 *
 * <p>【三个重载的区别】
 *     1. reduce(identity, accumulator)：有初值，返回类型就是 T；空流返回 identity。
 *     2. reduce(accumulator)：无初值，返回 Optional（空流返回 Optional.empty）。
 *     3. 三参数版本：累积值类型 U 可以与元素类型 T 不同；
 *        combiner 用于并行流中合并各个分片的累积结果。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. accumulator 必须满足"结合律"： (a op b) op c == a op (b op c)。
 *        字符串拼接满足结合律；减法不满足，并行时会出错。
 *     2. accumulator 必须"无状态、无副作用"，不能修改外部变量。
 *     3. identity 必须是累加运算的单位元：identity op x == x。
 *        求和用 0，求积用 1，字符串拼接用 ""。
 *     4. 三参数版本中，combiner 必须满足：
 *        combiner.apply(u, accumulator.apply(identity, t)) == accumulator.apply(u, t)，
 *        否则并行与串行结果不一致。
 *     5. 字符串大量拼接请用 Collectors.joining()，而不是 reduce("")，
 *        后者每次拼接都创建新字符串，O(n²)。
 *     6. 基本类型流有专用 reduce：IntStream.reduce(int identity, IntBinaryOperator)，
 *        以及 sum()/min()/max() 等更简便的方法。
 * </p>
 */
public class Reduce {

    public static void main(String[] args) {
        Stream<Integer> numbers = Stream.of(1, 2, 3, 4, 5);

        // 场景1：有初值版本——求和。identity=0 是加法单位元。
        int sum = numbers.reduce(0, Integer::sum);
        System.out.println("场景1 求和 = " + sum); // 15

        // 场景2：无初值版本——返回 Optional，空流时安全。
        Optional<Integer> maybeSum = Stream.<Integer>empty().reduce(Integer::sum);
        System.out.println("场景2 空流结果 = " + maybeSum); // Optional.empty

        // 场景3：无初值 + orElse 兜底。
        int max = Stream.of(3, 9, 2).reduce(Integer::max).orElse(0);
        System.out.println("场景3 最大值 = " + max); // 9

        // 场景4：求积——identity 必须是 1（乘法单位元）。
        int product = Stream.of(1, 2, 3, 4).reduce(1, (a, b) -> a * b);
        System.out.println("场景4 阶乘式求积 = " + product); // 24

        // 场景5：三参数版本——累积值类型与元素类型不同：Integer 流 -> String 结果。
        String joined = Stream.of(1, 2, 3).reduce(
                "",                                           // identity：空字符串
                (acc, n) -> acc + n,                          // accumulator：拼接
                (a, b) -> a + b                               // combiner：并行时合并两个分片
        );
        System.out.println("场景5 拼接结果 = " + joined); // 123

        // 场景6：非结合律的错误示范——减法在并行下结果不稳定。
        int serial = Stream.of(10, 3, 2).reduce(0, (a, b) -> a - b);
        int parallel = Stream.of(10, 3, 2).parallel().reduce(0, (a, b) -> a - b);
        System.out.println("场景6 串行减法 = " + serial + ", 并行减法 = " + parallel + "（两者可能不同）");

        // 场景7：基本类型流专用 reduce（无装箱）。
        int intSum = IntStream.rangeClosed(1, 100).reduce(0, Integer::sum);
        System.out.println("场景7 1..100 求和 = " + intSum); // 5050

        // 场景8：字符串拼接的正确姿势是 Collectors.joining，而不是 reduce。
        String efficient = Stream.of("a", "b", "c")
                .collect(java.util.stream.Collectors.joining(","));
        System.out.println("场景8 joining = " + efficient); // a,b,c
    }
}
