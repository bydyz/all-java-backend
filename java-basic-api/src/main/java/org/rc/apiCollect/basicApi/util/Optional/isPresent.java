package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.isPresent() —— 判断容器中"是否有值"
 * ============================================================================
 * 【方法签名】 public boolean isPresent()
 * 【引入版本】 JDK 1.8（Java 11 后可用语义相反的 isEmpty()）
 *
 * 【核心作用】
 * 返回容器是否包装了一个非 null 的值。它是 Java 8 时代唯一的方向判断方法。
 *
 * 【JDK 17 源码】
 *   public boolean isPresent() {
 *       return value != null;
 *   }
 *   -> 等价于 !isEmpty()，二者完全互补。
 *
 * 【参数】 无
 * 【返回】 true 表示有值，false 表示空容器
 * 【异常】 无
 *
 * 【使用场景】
 *  1. 兼容 Java 8 的代码中做存在性判断；
 *  2. 需要在"有值/无值"两个分支中执行不同逻辑（但优先考虑 ifPresentOrElse）；
 *  3. 断言式检查：if (!opt.isPresent()) throw new ...;
 *
 * 【经典反模式】
 *   if (opt.isPresent()) { doSomething(opt.get()); }
 *   -> 应替换为 opt.ifPresent(this::doSomething);
 *
 *   if (opt.isPresent()) return opt.get(); else return defaultValue;
 *   -> 应替换为 return opt.orElse(defaultValue);
 *
 * 【易错点】
 *  1. isPresent() 只是"看一眼"，不会自动取值，判断后仍需 get()/orElse()；
 *  2. 不要把它当成"值非空"的业务校验，例如字符串空串 "" 仍然 isPresent() == true；
 *  3. Java 11+ 新代码更推荐 isEmpty()，读起来更直观：if (opt.isEmpty()) {...}。
 *
 * 【相关 API】 isEmpty() / ifPresent() / ifPresentOrElse() / get()
 * ============================================================================
 */
public class isPresent {

    public static void main(String[] args) {
        // ① 有值的容器
        Optional<String> present = Optional.of("hello");
        System.out.println("of(\"hello\").isPresent(): " + present.isPresent());  // true

        // ② 空容器
        Optional<String> empty = Optional.empty();
        System.out.println("empty().isPresent(): " + empty.isPresent());          // false

        // ③ ofNullable 的结果取决于传入值
        System.out.println("ofNullable(null).isPresent(): "
                + Optional.ofNullable(null).isPresent());                          // false
        System.out.println("ofNullable(\"x\").isPresent(): "
                + Optional.ofNullable("x").isPresent());                           // true

        // ④ 空串、0 等"业务空值"依然算有值
        System.out.println("空串 isPresent(): " + Optional.of("").isPresent());    // true
        System.out.println("数字0 isPresent(): " + Optional.of(0).isPresent());    // true

        // ⑤ 判断 + 取值（可用，但 ifPresent / orElse 更优雅）
        if (present.isPresent()) {
            System.out.println("判断后取值: " + present.get());
        }
        present.ifPresent(v -> System.out.println("ifPresent 方式: " + v));
    }

    @Test
    public void testIsPresent() {
        assertTrue(Optional.of("x").isPresent());
        assertFalse(Optional.empty().isPresent());
        assertTrue(Optional.of("").isPresent());   // 空串仍然是"有值"
        assertEquals(Optional.of("x").isEmpty(), !Optional.of("x").isPresent());
    }
}
