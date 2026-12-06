package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.orElseThrow() / orElseThrow(Supplier) —— 空容器时抛异常
 * ============================================================================
 * 【方法签名（两个重载）】
 *  1) public T orElseThrow()                                    // JDK 10+
 *  2) public &lt;X extends Throwable&gt; T orElseThrow(Supplier&lt;? extends X&gt; exceptionSupplier) throws X   // JDK 8+
 *
 * 【核心作用】
 * 有值就返回值；没值就抛异常。用来表达"这里必须有值，否则是错误/异常状态"。
 * 无参版本抛 NoSuchElementException("No value present")；
 * 带 Supplier 版本可以抛任意自定义异常（包括受检异常）。
 *
 * 【JDK 17 源码】
 *   public T orElseThrow() {
 *       if (value == null) throw new NoSuchElementException("No value present");
 *       return value;
 *   }
 *
 *   public &lt;X extends Throwable&gt; T orElseThrow(Supplier&lt;? extends X&gt; exceptionSupplier) throws X {
 *       if (value != null) return value;
 *       else throw exceptionSupplier.get();
 *   }
 *   -> 无参版本与 get() 行为完全一致，但命名更清晰地表达"取不到就抛"；
 *      Supplier 版本是惰性的：有值时不会创建异常对象。
 *
 * 【参数】 exceptionSupplier —— 异常工厂，如 IllegalStateException::new
 * 【返回】 容器中的值
 * 【异常】
 *  · 无参版本：NoSuchElementException（容器为空时）
 *  · 带参版本：X（由 supplier 产生）；supplier 为 null 或返回 null 时 NPE
 *
 * 【使用场景】
 *  1. 业务规则要求"查不到就报错"：orElseThrow(() -&gt; new UserNotFoundException(id))；
 *  2. 替代 get()，让代码意图更明确；
 *  3. 参数校验：Optional.ofNullable(p).orElseThrow(() -&gt; new IllegalArgumentException(...))。
 *
 * 【易错点】
 *  1. 无参 orElseThrow() 需要 JDK 10+，Java 8 项目只能用带 Supplier 的版本；
 *  2. Supplier 必须返回 Throwable 实例，不能返回普通字符串；
 *  3. 方法引用 IllegalStateException::new 要求异常类有可访问的无参构造器；
 *  4. 抛受检异常时，外层方法要声明 throws X，或用 try-catch 包住；
 *  5. 与 get() 语义相同，但不要同时混用，保持风格统一。
 *
 * 【对比】
 *  get()                       -> 抛 NoSuchElementException（JDK 8）
 *  orElseThrow()               -> 抛 NoSuchElementException（JDK 10，官方推荐）
 *  orElseThrow(Exception::new) -> 抛自定义异常（JDK 8）
 *  orElse(defaultValue)        -> 给默认值，不抛异常
 *
 * 【相关 API】 get() / orElse() / orElseGet()
 * ============================================================================
 */
public class orElseThrow {

    /** 自定义业务异常，用于演示抛受检异常 */
    static class UserNotFoundException extends Exception {
        UserNotFoundException(String id) {
            super("用户不存在: " + id);
        }
    }

    public static void main(String[] args) {
        // ① 有值：两种重载都直接返回
        Optional<String> present = Optional.of("hello");
        System.out.println("无参版有值: " + present.orElseThrow());                 // hello
        System.out.println("带参版有值: "
                + present.orElseThrow(IllegalStateException::new));                  // hello

        // ② 无参版空容器：抛 NoSuchElementException
        try {
            Optional.empty().orElseThrow();
        } catch (NoSuchElementException e) {
            System.out.println("无参版抛出: " + e.getClass().getSimpleName()
                    + "，消息: " + e.getMessage());
        }

        // ③ 带参版空容器：抛自定义运行时异常
        try {
            Optional.<String>empty().orElseThrow(() -> new IllegalArgumentException("参数不能为空"));
        } catch (IllegalArgumentException e) {
            System.out.println("自定义运行时异常: " + e.getMessage());
        }

        // ④ 抛受检异常：外层需要 try-catch 或声明 throws
        try {
            String name = Optional.<String>empty()
                    .orElseThrow(() -> new UserNotFoundException("u-100"));
            System.out.println("这行不会输出: " + name);
        } catch (UserNotFoundException e) {
            System.out.println("自定义受检异常: " + e.getMessage());
        }

        // ⑤ supplier 惰性：有值时不会创建异常对象（这里不会打印）
        present.orElseThrow(() -> {
            System.out.println("  [异常对象被创建]");
            return new IllegalStateException();
        });
    }

    @Test
    public void testOrElseThrow() {
        assertEquals("hello", Optional.of("hello").orElseThrow());
        assertThrows(NoSuchElementException.class, () -> Optional.empty().orElseThrow());
        assertEquals("hello", Optional.of("hello").orElseThrow(IllegalStateException::new));
        assertThrows(IllegalArgumentException.class,
                () -> Optional.empty().orElseThrow(() -> new IllegalArgumentException("bad")));
    }
}
