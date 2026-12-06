package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.orElseGet(Supplier) —— 取值，为空时才惰性计算默认值
 * ============================================================================
 * 【方法签名】 public T orElseGet(Supplier&lt;? extends T&gt; supplier)
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 有值就返回值；没值才调用 supplier 计算默认值。
 * 相比 orElse()，它避免了默认值被"白算一次"，是兜底场景的推荐写法。
 *
 * 【JDK 17 源码】
 *   public T orElseGet(Supplier&lt;? extends T&gt; supplier) {
 *       return value != null ? value : supplier.get();
 *   }
 *   -> 三元表达式短路：有值时 supplier.get() 根本不会执行；
 *      注意源码没有对 supplier 提前做 requireNonNull，所以：
 *      · 有值且 supplier 为 null -> 不抛异常；
 *      · 空值且 supplier 为 null -> 调用 get() 时抛 NPE。
 *
 * 【参数】 supplier —— 默认值的供给函数，无参，返回 T
 * 【返回】 容器中的值，或 supplier 计算出的值
 * 【异常】 NullPointerException —— 容器为空且 supplier 为 null 时
 *
 * 【使用场景】
 *  1. 默认值需要查库、读文件、复杂计算等昂贵操作；
 *  2. 默认值依赖当前时间、随机数等每次都要新算的值；
 *  3. 希望"有值就完全跳过兜底逻辑"的任何场景。
 *
 * 【易错点】
 *  1. 别写成 orElseGet(computeDefault()) —— 那是立即求值，等价于 orElse；
 *     正确写法是 orElseGet(() -&gt; computeDefault())；
 *  2. 默认值特别廉价（常量、0、空串）时 orElse 更简洁，不必强行用 orElseGet；
 *  3. Supplier 不能抛受检异常，必要时在 lambda 内部 try-catch；
 *  4. supplier 可以返回 null，但这样又回到了 null 世界，不推荐。
 *
 * 【对比】
 *  orElse(defaultValue)          -> 无论是否有值，defaultValue 都会被计算
 *  orElseGet(() -&gt; defaultValue) -> 只有空容器时才计算
 *  orElseThrow(...)              -> 空容器时抛异常而不是给默认值
 *
 * 【相关 API】 orElse() / orElseThrow() / or()
 * ============================================================================
 */
public class orElseGet {

    public static void main(String[] args) {
        // ① 有值：supplier 不执行
        Optional<String> present = Optional.of("hello");
        System.out.println("有值: " + present.orElseGet(() -> "默认值")); // hello

        // ② 空值：调用 supplier
        Optional<String> empty = Optional.empty();
        System.out.println("空值: " + empty.orElseGet(() -> "默认值"));   // 默认值

        // ③ 惰性验证：有值时调用次数为 0
        AtomicInteger counter = new AtomicInteger(0);
        String r1 = Optional.of("已有值").orElseGet(() -> {
            counter.incrementAndGet();
            return "计算出的默认值";
        });
        System.out.println("结果: " + r1 + "，调用次数: " + counter.get()); // 0

        // ④ 空值时 supplier 才执行
        String r2 = Optional.<String>empty().orElseGet(() -> {
            counter.incrementAndGet();
            return "计算出的默认值";
        });
        System.out.println("结果: " + r2 + "，调用次数: " + counter.get()); // 1

        // ⑤ 注意常见误用：orElseGet(computeDefault()) 会立即执行！
        System.out.println("误用演示（orElse 立即计算）:");
        Optional.of("已有值").orElse(computeDefault());

        // ⑥ supplier 为 null 的行为差异
        Optional.of("x").orElseGet(null);   // 有值，不抛异常
        try {
            Optional.empty().orElseGet(null);
        } catch (NullPointerException e) {
            System.out.println("空容器 + null supplier 抛出 NullPointerException");
        }
    }

    private static String computeDefault() {
        System.out.println("  [computeDefault 被调用]");
        return "计算出的默认值";
    }

    @Test
    public void testOrElseGet() {
        assertEquals("hello", Optional.of("hello").orElseGet(() -> "default"));
        assertEquals("default", Optional.<String>empty().orElseGet(() -> "default"));

        AtomicInteger counter = new AtomicInteger();
        Optional.of("x").orElseGet(() -> { counter.incrementAndGet(); return "y"; });
        assertEquals(0, counter.get());   // 有值时不调用 supplier

        assertDoesNotThrow(() -> Optional.of("x").orElseGet(null));
        assertThrows(NullPointerException.class, () -> Optional.<String>empty().orElseGet(null));
    }
}
