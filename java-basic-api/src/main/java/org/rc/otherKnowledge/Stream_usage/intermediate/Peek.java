package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.stream.Stream;

/**
 * Stream#peek(Consumer&lt;? super T&gt; action) —— 中间操作（窥视/调试）
 *
 * <p>【方法签名】Stream&lt;T&gt; peek(Consumer&lt;? super T&gt; action)</p>
 *
 * <p>【语义】
 *     对"流经此处"的每个元素执行一次 action，然后原样把元素传给下游。
 *     它不改变元素，也不改变流的内容，主要用于调试时观察流水线中间状态。
 * </p>
 *
 * <p>【分类】中间操作 / 无状态 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 惰性：只有终端操作触发时 peek 才执行；如果后续操作短路，
 *        下游没用到的元素不会经过 peek（例如 findFirst 只 peek 第一个）。
 *     2. 官方明确说明 peek 主要用于调试：不要把"业务副作用"（写库、发消息、
 *        修改外部集合）放在 peek 里，因为执行次数和时机依赖流水线实现，
 *        在并行流中尤其不可靠。需要副作用请用 forEach。
 *     3. 如果 action 抛出异常，整个流水线会终止并向外传播异常。
 *     4. peek 返回的是"同一个流视图"，可继续链式调用；它不会消耗流。
 *     5. 常见用法：在 filter/map 之后插入 peek(System.out::println)，
 *        观察每一步之后的元素值。
 * </p>
 *
 * <p>【对比】
 *     peek：中间操作，惰性，看元素但不消费流；
 *     forEach：终端操作，立即触发，消费流且没有返回值。
 * </p>
 */
public class Peek {

    public static void main(String[] args) {
        // 场景1：在流水线中打印每一步的执行情况。
        // 注意输出顺序：filter(1) -> peek(1) -> map(1) -> peek(1)... 逐个元素贯穿流水线。
        List<Integer> result = Stream.of(1, 2, 3)
                .filter(i -> i > 1)
                .peek(i -> System.out.println("场景1 filter 之后的元素: " + i))
                .map(i -> i * 10)
                .peek(i -> System.out.println("场景1 map 之后的元素: " + i))
                .toList();
        System.out.println("场景1 最终结果 = " + result); // [20, 30]

        // 场景2：peek 不改变元素，只做观察。
        List<String> unchanged = Stream.of("a", "b")
                .peek(s -> System.out.println("场景2 观察到: " + s))
                .toList();
        System.out.println("场景2 结果 = " + unchanged); // [a, b]

        // 场景3：短路操作中，peek 只处理"真正流过的"元素。
        int first = Stream.of(1, 2, 3, 4)
                .peek(i -> System.out.println("场景3 peek: " + i))
                .findFirst()
                .orElse(0);
        System.out.println("场景3 首个元素 = " + first); // 只 peek 1

        // 场景4：没有终端操作时，peek 完全不执行（惰性最直观的证明）。
        Stream.of(1, 2, 3).peek(i -> System.out.println("场景4 这行不会出现"));
        System.out.println("场景4 未调用终端操作，上面无输出");

        // 场景5：副作用放在 peek 中是坏习惯——执行次数可能因为短路/并行而变化。
        List<String> sideEffect = new java.util.ArrayList<>();
        Stream.of("x", "y")
                .peek(sideEffect::add)
                .limit(1)
                .toList();
        System.out.println("场景5 外部集合大小 = " + sideEffect.size()); // 1，不是 2
    }
}
