package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.orElse(T other) —— 取值，为空则返回默认值（立即求值）
 * ============================================================================
 * 【方法签名】 public T orElse(T other)
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 有值就返回值；没值就返回参数 other。
 * 这是最直观的兜底方式，但要特别注意：other 是"急切求值"的 —— 无论容器是否有值，
 * other 表达式都会先算完再传进来。
 *
 * 【JDK 17 源码】
 *   public T orElse(T other) {
 *       return value != null ? value : other;
 *   }
 *   -> 十分简单，没有任何惰性机制；参数在进入方法前就已求值。
 *
 * 【参数】 other —— 默认值，允许为 null（但返回 null 会破坏 Optional 的语义）
 * 【返回】 容器中的值，或默认值
 * 【异常】 无
 *
 * 【使用场景】
 *  1. 默认值是常量或极廉价的表达式：opt.orElse("未知")；
 *  2. 一次性兜底：opt.orElse(0)、opt.orElse(false)；
 *  3. 与 map/filter 组合，作为链路终点。
 *
 * 【易错点 —— 重点】
 *  1. 急切求值陷阱：
 *     opt.orElse(expensiveQuery())  —— 即使 opt 有值，expensiveQuery() 也会执行！
 *     应改为 opt.orElseGet(() -&gt; expensiveQuery())；
 *  2. other 传 null 时方法会返回 null，调用方又得处理 null，违背使用 Optional 的初衷；
 *  3. orElse 只能返回"现成的值"，不能返回另一个 Optional（那是 or() 的职责）；
 *  4. 对泛型集合要注意类型匹配：Optional&lt;List&lt;String&gt;&gt;.orElse(Collections.emptyList())。
 *
 * 【对比】
 *  orElse(other)        -> 立即求值，默认值总是被计算
 *  orElseGet(supplier)  -> 惰性求值，只有空容器时才计算
 *
 * 【相关 API】 orElseGet() / orElseThrow() / or()
 * ============================================================================
 */
public class orElse {

    public static void main(String[] args) {
        // ① 有值：返回原值
        Optional<String> present = Optional.of("hello");
        System.out.println("有值: " + present.orElse("默认值"));  // hello

        // ② 空值：返回默认值
        Optional<String> empty = Optional.empty();
        System.out.println("空值: " + empty.orElse("默认值"));    // 默认值

        // ③ 与其他 API 组合
        Integer age = Optional.of("18")
                .map(Integer::parseInt)
                .filter(n -> n > 0)
                .orElse(0);
        System.out.println("链式兜底: " + age);                   // 18

        // ④ 急切求值验证：即使有值，other 表达式依然被执行！
        AtomicInteger counter = new AtomicInteger(0);
        String r = Optional.of("已有值").orElse(computeDefault(counter));
        System.out.println("结果: " + r + "，computeDefault 调用次数: " + counter.get());
        // 输出：结果: 已有值，computeDefault 调用次数: 1  <-- 注意是 1，不是 0

        // ⑤ 正确姿势：昂贵默认值用 orElseGet（惰性）
        AtomicInteger counter2 = new AtomicInteger(0);
        String r2 = Optional.of("已有值").orElseGet(() -> computeDefault(counter2));
        System.out.println("orElseGet 结果: " + r2 + "，调用次数: " + counter2.get());
        // 输出：调用次数: 0
    }

    private static String computeDefault(AtomicInteger counter) {
        counter.incrementAndGet();
        System.out.println("  [computeDefault 被调用，模拟昂贵计算]");
        return "计算出的默认值";
    }

    @Test
    public void testOrElse() {
        assertEquals("hello", Optional.of("hello").orElse("default"));
        assertEquals("default", Optional.<String>empty().orElse("default"));

        // 急切求值：有值时参数依然被计算
        AtomicInteger counter = new AtomicInteger();
        Optional.of("x").orElse("y" + counter.incrementAndGet());
        assertEquals(1, counter.get());
    }
}
