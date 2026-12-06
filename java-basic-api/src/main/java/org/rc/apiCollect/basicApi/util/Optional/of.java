package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.of(T value) —— 用一个「确定非 null」的值创建 Optional
 * ============================================================================
 * 【方法签名】 public static &lt;T&gt; Optional&lt;T&gt; of(T value)
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 把已知非 null 的值包装成 Optional。如果传入 null，会立即抛出 NullPointerException，
 * 也就是"快速失败"：问题在源头暴露，而不是等到后面某处莫名其妙地 NPE。
 *
 * 【JDK 17 源码】
 *   public static &lt;T&gt; Optional&lt;T&gt; of(T value) {
 *       return new Optional&lt;&gt;(Objects.requireNonNull(value));
 *   }
 *   -> Objects.requireNonNull(value) 在值为 null 时抛出 NPE；
 *      非 null 时直接 new 一个新实例（不会复用 EMPTY）。
 *
 * 【参数】 value —— 要包装的值，必须非 null
 * 【返回】 含值的 Optional&lt;T&gt;，isPresent() 一定为 true
 * 【异常】 NullPointerException —— 当 value == null 时
 *
 * 【使用场景】
 *  1. 值来自常量、字面量或已经校验过的参数：Optional.of("hello")；
 *  2. 在 map/flatMap 的回调里，明确知道结果不可能为 null 时；
 *  3. 希望用异常暴露"本不该为空却为空"的程序错误。
 *
 * 【易错点】
 *  1. 对可能为 null 的变量（如 DAO 查询结果）用 of() 会在源头抛 NPE，
 *     这种场景应使用 ofNullable()；
 *  2. 传入基本类型会自动装箱：of(100) 得到 Optional&lt;Integer&gt;；
 *  3. of() 不做任何"空值兜底"，它和 ofNullable() 的语义差异是面试常考点；
 *  4. 不要把 Optional 再传给 of()：Optional.of(Optional.of("x")) 会得到嵌套容器
 *     Optional&lt;Optional&lt;String&gt;&gt;，应使用 flatMap 展平。
 *
 * 【对比】
 *  of(value)         -> value 为 null 时抛 NPE
 *  ofNullable(value) -> value 为 null 时返回 Optional.empty()
 *
 * 【相关 API】 ofNullable(T) / empty() / get()
 * ============================================================================
 */
public class of {

    public static void main(String[] args) {
        // ① 包装一个非空字符串
        Optional<String> opt = Optional.of("hello");
        System.out.println("包装结果: " + opt);                 // Optional[hello]
        System.out.println("是否有值: " + opt.isPresent());     // true
        System.out.println("取值: " + opt.get());               // hello

        // ② 基本类型会自动装箱
        Optional<Integer> num = Optional.of(100);
        System.out.println("装箱后: " + num);                   // Optional[100]

        // ③ 传入 null 会立刻抛出 NullPointerException —— 快速失败
        try {
            Optional<String> bad = Optional.of(null);
            System.out.println("这行永远不会执行: " + bad);
        } catch (NullPointerException e) {
            System.out.println("of(null) 抛出异常: " + e.getClass().getSimpleName());
        }

        // ④ 正确姿势：可能为 null 时用 ofNullable
        String mayBeNull = null;
        Optional<String> safe = Optional.ofNullable(mayBeNull);
        System.out.println("ofNullable 结果: " + safe);         // Optional.empty

        // ⑤ 不要嵌套包装
        Optional<Optional<String>> nested = Optional.of(Optional.of("x"));
        System.out.println("嵌套容器（不推荐）: " + nested);     // Optional[Optional[x]]
    }

    @Test
    public void testOf() {
        assertEquals("hello", Optional.of("hello").get());
        assertTrue(Optional.of("hello").isPresent());
        assertThrows(NullPointerException.class, () -> Optional.of(null));
    }
}
