package org.rc.otherKnowledge.Stream_usage.create;

import java.util.stream.Stream;

/**
 * Stream.builder() —— 创建流（构建器模式）
 *
 * <p>【方法签名】
 *     static &lt;T&gt; Builder&lt;T&gt; builder()
 *     void accept(T t)                    // 添加一个元素，来自 Consumer&lt;T&gt;
 *     Builder&lt;T&gt; add(T t)                // 添加一个元素并返回自身，便于链式调用
 *     Stream&lt;T&gt; build()                   // 结束构建，产出流
 * </p>
 *
 * <p>【语义】当元素不是一个现成集合、需要"边判断边添加"时，Builder 比 Stream.of 更灵活。
 *    内部先收集到一个 ArrayList，build() 后基于该列表创建流。</p>
 *
 * <p>【关键细节】
 *     1. build() 只能调用一次；第二次调用会抛 IllegalStateException
 *        （源码中 built 标记位会检查），因为流一旦构建就进入消费状态。
 *     2. build() 之后继续 accept/add 同样抛 IllegalStateException。
 *     3. add() 返回 Builder 本身（流式 API），accept() 返回 void，二者不能混用链式写法。
 *     4. Builder 适合"元素数量不确定 + 有条件添加"的场景；
 *        如果只是固定几个元素，优先用 Stream.of 更简洁。
 * </p>
 *
 * <p>【对比】
 *     Stream.of(a, b, c)         -> 一次性写死元素
 *     Stream.builder().add(a)... -> 可以在循环/条件中逐步 accumulate
 * </p>
 */
public class Builder {

    public static void main(String[] args) {
        // 场景1：链式 add()。add 返回 Builder，因此可以直接接 build()。
        Stream<String> stream = Stream.<String>builder()
                .add("Spring")
                .add("Boot")
                .add("Stream")
                .build();
        System.out.println("场景1 结果 = " + stream.toList());

        // 场景2：按条件动态添加元素。这是 of() 做不到或很别扭的地方。
        Stream.Builder<Integer> builder = Stream.builder();
        for (int i = 1; i <= 6; i++) {
            if (i % 2 == 0) {          // 只把偶数加入流
                builder.add(i);
            }
        }
        System.out.println("场景2 偶数流 = " + builder.build().toList()); // [2, 4, 6]

        // 场景3：accept 来自 Consumer 接口，没有返回值，不能链式调用。
        Stream.Builder<String> acceptBuilder = Stream.builder();
        acceptBuilder.accept("A");
        acceptBuilder.accept("B");
        System.out.println("场景3 accept 结果 = " + acceptBuilder.build().toList());

        // 场景4：build() 只能调用一次；二次调用直接抛异常。
        Stream.Builder<String> once = Stream.builder();
        once.add("only");
        Stream<String> built = once.build();
        System.out.println("场景4 首次 build = " + built.toList());
        try {
            once.build();
        } catch (IllegalStateException e) {
            System.out.println("场景4 二次 build 抛异常: " + e.getClass().getSimpleName());
        }

        // 场景5：build() 之后再 add 也非法。
        try {
            once.add("too late");
        } catch (IllegalStateException e) {
            System.out.println("场景5 build 后 add 抛异常: " + e.getClass().getSimpleName());
        }
    }
}
