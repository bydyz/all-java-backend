package org.rc.otherKnowledge.Stream_usage.create;

import java.util.List;
import java.util.stream.Stream;

/**
 * Stream.iterate(...) —— 创建流（迭代生成，可构造无限流）
 *
 * <p>【方法签名】
 *     // Java 8：只有 seed + 迭代函数，天然无限流
 *     static &lt;T&gt; Stream&lt;T&gt; iterate(T seed, UnaryOperator&lt;T&gt; f)
 *     // Java 9：增加断言条件，有界迭代，行为类似 for 循环
 *     static &lt;T&gt; Stream&lt;T&gt; iterate(T seed, Predicate&lt;? super T&gt; hasNext, UnaryOperator&lt;T&gt; next)
 * </p>
 *
 * <p>【语义】
 *     从 seed（种子）开始，每次把当前元素交给 f 计算下一个元素：
 *     seed, f(seed), f(f(seed)), ...
 *     三参数版本在每一步之前先用 hasNext 判断，false 时立即停止（类似 for(; hasNext; )）。
 * </p>
 *
 * <p>【关键细节】
 *     1. 两参数版本产生"无限流"，必须配合 limit()/takeWhile() 等短路操作，
 *        否则终端操作（如 collect）会永远跑不完甚至 OOM。
 *     2. 迭代函数 f 应该是"纯函数"：只根据输入计算输出，不要修改外部状态，
 *        否则在并行流中结果不可预测。
 *     3. hasNext 在元素产生"之前"判断：三参数 iterate 不会把第一个不满足条件的元素放进来。
 *     4. 迭代过程逐个元素串行依赖（后一个依赖前一个），无法真正并行加速；
 *        并行流下该操作的性能通常不理想。
 * </p>
 *
 * <p>【典型用途】生成等差数列、等比数列、日期序列、状态机序列（如 Fibonacci 的前 N 项）。</p>
 */
public class Iterate {

    public static void main(String[] args) {
        // 场景1：Java 8 两参数版本——无限流 + limit 截断。
        // 只有终端操作 toList() 执行时，才会真正逐个计算这 6 个元素，这就是惰性求值。
        List<Integer> evens = Stream.iterate(0, n -> n + 2)
                .limit(6)
                .toList();
        System.out.println("场景1 前6个偶数 = " + evens); // [0, 2, 4, 6, 8, 10]

        // 场景2：Java 9 三参数版本——自带终止条件，无需 limit，语义就是 for 循环。
        List<Integer> decreasing = Stream.iterate(5, n -> n > 0, n -> n - 1).toList();
        System.out.println("场景2 递减序列 = " + decreasing); // [5, 4, 3, 2, 1]

        // 场景3：hasNext 在生成之前判断，因此 10 不会进入流。
        List<Integer> bounded = Stream.iterate(1, n -> n < 4, n -> n * 2).toList();
        System.out.println("场景3 条件判断在生成前 = " + bounded); // [1, 2]

        // 场景4：经典 Fibonacci——因为每一步依赖前两个值，需要用数组/记录承载状态。
        record Pair(int a, int b) {}
        List<Integer> fibonacci = Stream.iterate(new Pair(0, 1), p -> new Pair(p.b(), p.a() + p.b()))
                .limit(8)
                .map(Pair::a)
                .toList();
        System.out.println("场景4 斐波那契前8项 = " + fibonacci); // [0, 1, 1, 2, 3, 5, 8, 13]

        // 场景5：字符串迭代——每次拼接一个字符。
        // hasNext 在生成元素之前判断：长度为 5 的 "xxxxx" 不会被生成，因为判断时它还没出现。
        List<String> growing = Stream.iterate("x", s -> s.length() < 5, s -> s + "x").toList();
        System.out.println("场景5 字符串增长 = " + growing); // [x, xx, xxx, xxxx]

        // 场景6：错误示范——无限流没有 limit 时，collect 永不结束。这里不执行，仅作说明。
        // Stream.iterate(0, n -> n + 1).toList(); // 千万不要这样写
    }
}
