package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.ifPresent(Consumer) —— 有值时才执行消费动作
 * ============================================================================
 * 【方法签名】 public void ifPresent(Consumer&lt;? super T&gt; action)
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 把"判断 + 取值 + 处理"三步合并成一步：容器有值就把值交给 Consumer 处理，
 * 容器为空则什么也不做（静默跳过）。这是替代 if (opt.isPresent()) 的首选方式。
 *
 * 【JDK 17 源码】
 *   public void ifPresent(Consumer&lt;? super T&gt; action) {
 *       if (value != null) {
 *           action.accept(value);
 *       }
 *   }
 *   -> 注意源码没有对 action 做 requireNonNull：
 *      · 有值且 action 为 null -> 调用 accept 时抛 NPE；
 *      · 空容器且 action 为 null -> 分支不进入，不会抛异常（但不要依赖这个行为）。
 *
 * 【参数】 action —— 消费值的回调函数，不能返回、不能抛受检异常
 * 【返回】 void
 * 【异常】 NullPointerException —— 有值且 action 为 null 时
 *
 * 【使用场景】
 *  1. 有值才打印日志：opt.ifPresent(v -&gt; log.info("值={}", v))；
 *  2. 有值才更新缓存、发送通知等副作用操作；
 *  3. 链式处理的终点：findFirst().map(...).ifPresent(...)。
 *
 * 【易错点】
 *  1. Consumer 的 accept 返回 void，在 lambda 里写 return 只会结束回调，
 *     不会跳出外层方法（常见误区）；
 *  2. Consumer 不能抛受检异常，需要时自己 try-catch 或用或ElseThrow；
 *  3. 想同时处理"空分支"请用 JDK 9+ 的 ifPresentOrElse()；
 *  4. 不要在 ifPresent 中修改外部局部变量（要求 effectively final），
 *     可用 AtomicReference/AtomicInteger 或直接写成 forEach 风格。
 *
 * 【相关 API】 ifPresentOrElse() / isPresent() / map()
 * ============================================================================
 */
public class ifPresent {

    public static void main(String[] args) {
        // ① 有值：执行消费动作
        Optional<String> opt = Optional.of("hello");
        opt.ifPresent(v -> System.out.println("消费值: " + v.toUpperCase())); // HELLO

        // ② 空值：什么也不发生
        Optional<String> empty = Optional.empty();
        empty.ifPresent(v -> System.out.println("这行不会输出: " + v));

        // ③ 用方法引用更简洁
        opt.ifPresent(System.out::println);

        // ④ 统计回调是否被执行（lambda 中不能改普通局部变量，用原子类）
        AtomicInteger counter = new AtomicInteger(0);
        Optional.of("x").ifPresent(v -> counter.incrementAndGet());
        Optional.empty().ifPresent(v -> counter.incrementAndGet());
        System.out.println("回调执行次数: " + counter.get());     // 1

        // ⑤ 对比老写法
        if (opt.isPresent()) {
            System.out.println("老写法取值: " + opt.get());
        }
        // 推荐：opt.ifPresent(v -> ...)
    }

    @Test
    public void testIfPresent() {
        AtomicInteger counter = new AtomicInteger();
        Optional.of("x").ifPresent(v -> counter.incrementAndGet());
        Optional.empty().ifPresent(v -> counter.incrementAndGet());
        assertEquals(1, counter.get());
        assertDoesNotThrow(() -> Optional.empty().ifPresent(null)); // 空容器不会调用 action
        assertThrows(NullPointerException.class, () -> Optional.of("x").ifPresent(null));
    }
}
