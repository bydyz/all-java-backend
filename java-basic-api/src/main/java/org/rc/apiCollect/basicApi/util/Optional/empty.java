package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.empty() —— 创建一个「不含值」的 Optional 容器
 * ============================================================================
 * 【方法签名】 public static &lt;T&gt; Optional&lt;T&gt; empty()
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 返回一个"空"的 Optional 实例，其内部 value 字段为 null。
 * 它是表达"明确无结果"的标准方式，用来替代随处可见的 null 返回值。
 *
 * 【JDK 17 源码】
 *   private static final Optional&lt;?&gt; EMPTY = new Optional&lt;&gt;(null);
 *
 *   public static &lt;T&gt; Optional&lt;T&gt; empty() {
 *       @SuppressWarnings("unchecked")
 *       Optional&lt;T&gt; t = (Optional&lt;T&gt;) EMPTY;
 *       return t;
 *   }
 *   -> 内部复用了一个静态常量，创建开销极小；但官方 API 文档明确说明
 *      "不保证是单例"，因此禁止用 == 比较来判断是否为空。
 *
 * 【泛型推断】
 * 该方法没有入参，编译器只能靠"目标类型"推断 T：
 *   Optional&lt;String&gt; o = Optional.empty();     // 由左侧变量类型推断
 *   Optional.empty().map(...)                    // 无上下文时可能推断为 Optional&lt;Object&gt;
 * 需要明确类型时可写成 Optional.&lt;String&gt;empty()。
 *
 * 【返回值】 一个空的 Optional&lt;T&gt;：isPresent() == false，isEmpty() == true
 * 【异常】   无
 *
 * 【使用场景】
 *  1. DAO / Service 查询无结果时返回 Optional.empty()，而不是返回 null；
 *  2. 作为链式调用的起点：Optional.empty().map(...).orElse(...)；
 *  3. 单元测试中构造"空值"场景。
 *
 * 【易错点】
 *  1. 不要用 opt == Optional.empty() 判断空 —— 用 isEmpty() / isPresent()；
 *  2. 不要让 Optional 类型的变量本身为 null —— Optional 变量应永远指向一个实例；
 *  3. empty() 表示"容器里没有值"，不等于"容器里装了一个 null"。
 *
 * 【相关 API】 of(T) / ofNullable(T) / isPresent() / isEmpty()
 * ============================================================================
 */
public class empty {

    public static void main(String[] args) {
        // ① 由左侧变量类型推断泛型 T
        Optional<String> emptyOpt = Optional.empty();
        System.out.println("空容器本身: " + emptyOpt);             // Optional.empty
        System.out.println("isPresent: " + emptyOpt.isPresent());  // false
        System.out.println("isEmpty:   " + emptyOpt.isEmpty());    // true

        // ② 显式指定泛型：在方法名后加 <类型>
        Optional<Integer> emptyInt = Optional.<Integer>empty();
        System.out.println("显式泛型: " + emptyInt);               // Optional.empty

        // ③ JDK 17 中两次 empty() 恰好是同一个对象，== 为 true；
        //    但规范不保证这一点，实际代码中必须使用 equals 或 isEmpty！
        System.out.println("== 比较（不可依赖）: " + (Optional.empty() == Optional.empty()));
        System.out.println("equals 比较（正确）: " + Optional.empty().equals(Optional.empty()));

        // ④ 空 Optional 的链式操作：map/filter 都不会执行，orElse 提供兜底值
        String result = Optional.<String>empty()
                .map(String::toUpperCase)   // 容器为空，映射函数根本不会被调用
                .filter(s -> s.length() > 0)
                .orElse("默认值");
        System.out.println("链式结果: " + result);                // 默认值
    }

    @Test
    public void testEmpty() {
        Optional<String> opt = Optional.empty();
        assertTrue(opt.isEmpty());
        assertFalse(opt.isPresent());
        assertEquals(Optional.empty(), opt);   // 空 Optional 之间相等
    }
}
