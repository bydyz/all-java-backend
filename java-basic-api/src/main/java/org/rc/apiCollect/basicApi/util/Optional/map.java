package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.map(Function) —— 对值做转换，并把结果"自动装箱"成 Optional
 * ============================================================================
 * 【方法签名】 public &lt;U&gt; Optional&lt;U&gt; map(Function&lt;? super T, ? extends U&gt; mapper)
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 有值时把值交给 mapper 计算，并把计算结果包装成新的 Optional；
 * 空值时直接返回空 Optional，mapper 不会被调用。
 * 它是 Optional 链式转换的核心 API。
 *
 * 【JDK 17 源码】
 *   public &lt;U&gt; Optional&lt;U&gt; map(Function&lt;? super T, ? extends U&gt; mapper) {
 *       Objects.requireNonNull(mapper);          // 无论是否为空都检查
 *       if (!isPresent()) {
 *           return empty();
 *       } else {
 *           return Optional.ofNullable(mapper.apply(value));   // 注意是 ofNullable
 *       }
 *   }
 *   -> mapper 返回 null 时结果是 empty()，不会抛 NPE。
 *
 * 【参数】 mapper —— 转换函数，输入 T，输出 U（U 允许为 null）
 * 【返回】 转换后值的 Optional&lt;U&gt;；容器为空或映射结果为 null 时为空
 * 【异常】 NullPointerException —— mapper 为 null 时
 *
 * 【使用场景】
 *  1. 取对象的某个属性：userOpt.map(User::getName)；
 *  2. 类型转换：Optional.of("123").map(Integer::parseInt)；
 *  3. 连续 map 形成流水线：opt.map(A::toB).map(B::toC)。
 *
 * 【关键对比：map vs flatMap】
 *  map     : T -> U       结果由 Optional 自动包装 -> Optional&lt;U&gt;
 *  flatMap : T -> Optional&lt;U&gt;  结果不再包装，避免 Optional&lt;Optional&lt;U&gt;&gt;
 *  当 mapper 本身返回 Optional 时，必须用 flatMap，否则会得到"套娃"容器。
 *
 * 【易错点】
 *  1. mapper 返回 null 时 map 会静默变成 empty，丢失"为什么是 null"的信息；
 *  2. 对 Optional 再 map 一个返回 Optional 的函数会得到 Optional&lt;Optional&lt;X&gt;&gt;；
 *  3. Java 类型推断在链式 lambda 中有时不够用，可显式写 map((String s) -&gt; ...)；
 *  4. mapper 中抛异常会直接中断链路，必要时在外部 try-catch。
 *
 * 【相关 API】 flatMap() / filter() / ofNullable()
 * ============================================================================
 */
public class map {

    public static void main(String[] args) {
        // ① 基本映射：字符串 -> 长度
        Optional<Integer> len = Optional.of("hello").map(String::length);
        System.out.println("长度: " + len);                       // Optional[5]

        // ② 映射为对象属性
        Optional<String> name = Optional.of("张三").map(s -> "用户:" + s);
        System.out.println("属性映射: " + name);                  // Optional[用户:张三]

        // ③ mapper 返回 null -> 结果为空容器（不会 NPE）
        Optional<Integer> nullResult = Optional.of("abc").map(s -> (Integer) null);
        System.out.println("映射为 null: " + nullResult);         // Optional.empty

        // ④ 空容器：mapper 不执行
        Optional.empty().map(s -> {
            System.out.println("这行不会输出");
            return s;
        });

        // ⑤ 链式 map
        String chain = Optional.of("  hello  ")
                .map(String::trim)
                .map(String::toUpperCase)
                .orElse("N/A");
        System.out.println("链式结果: " + chain);                // HELLO

        // ⑥ 套娃陷阱：mapper 返回 Optional 时 map 会再包一层
        Optional<Optional<String>> nested = Optional.of("x").map(Optional::of);
        System.out.println("套娃容器: " + nested);               // Optional[Optional[x]]
        // 正确做法见 flatMap.java
    }

    @Test
    public void testMap() {
        assertEquals(Integer.valueOf(5), Optional.of("hello").map(String::length).get());
        assertTrue(Optional.of("abc").map(s -> (Integer) null).isEmpty());
        assertTrue(Optional.<String>empty().map(String::length).isEmpty());
        assertThrows(NullPointerException.class, () -> Optional.of("x").map(null));
    }
}
