package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.flatMap(Function) —— 展平映射：mapper 返回 Optional，不再多包一层
 * ============================================================================
 * 【方法签名】
 *   public &lt;U&gt; Optional&lt;U&gt; flatMap(Function&lt;? super T, ? extends Optional&lt;? extends U&gt;&gt; mapper)
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 与 map() 类似，但要求 mapper 本身返回 Optional。flatMap 直接返回这个 Optional，
 * 不会再包一层，从而避免 Optional&lt;Optional&lt;T&gt;&gt; 这种"套娃"结构。
 *
 * 【JDK 17 源码】
 *   public &lt;U&gt; Optional&lt;U&gt; flatMap(Function&lt;? super T, ? extends Optional&lt;? extends U&gt;&gt; mapper) {
 *       Objects.requireNonNull(mapper);                 // 无论是否为空都检查
 *       if (!isPresent()) {
 *           return empty();
 *       } else {
 *           @SuppressWarnings("unchecked")
 *           Optional&lt;U&gt; r = (Optional&lt;U&gt;) mapper.apply(value);
 *           return Objects.requireNonNull(r);           // 返回值也不能为 null！
 *       }
 *   }
 *   -> 与 map 的关键差异：map 内部用 ofNullable(mapper.apply(...))，
 *      mapper 返回 null 会变成 empty；flatMap 用 requireNonNull，返回 null 会抛 NPE。
 *
 * 【参数】 mapper —— 转换函数，输入 T，必须返回 Optional（且不能返回 null）
 * 【返回】 mapper 的结果本身；空容器时返回 empty()
 * 【异常】 NullPointerException —— mapper 为 null，或 mapper 返回 null
 *
 * 【使用场景】
 *  1. 链式调用中每一步都可能"无结果"：
 *     userOpt.flatMap(User::getAddress).flatMap(Address::getCity)；
 *  2. 调用返回 Optional 的工具方法，如字符串解析：
 *     Optional.of("123").flatMap(ParseUtil::parseInt)；
 *  3. 修正 map 产生的嵌套 Optional：map(...).flatMap 或直接用 flatMap。
 *
 * 【关键对比】
 *   Optional.of("x").map(s -&gt; Optional.of(s))      -> Optional&lt;Optional&lt;String&gt;&gt;（套娃）
 *   Optional.of("x").flatMap(s -&gt; Optional.of(s))  -> Optional&lt;String&gt;（扁平）
 *
 * 【易错点】
 *  1. mapper 返回 null 会抛 NPE（不同于 map 的静默转 empty），
 *     务必保证回调里用 Optional.ofNullable(...) 而不是直接返回 null；
 *  2. 若回调只是简单取值/转换且不返回 Optional，用 map 更合适；
 *  3. 类型签名较复杂，IDE 报错时先检查回调返回类型是否是 Optional。
 *
 * 【相关 API】 map() / filter() / ofNullable()
 * ============================================================================
 */
public class flatMap {

    public static void main(String[] args) {
        // ① 基本用法：mapper 返回 Optional
        Optional<Integer> num = Optional.of("123")
                .flatMap(s -> parsePositiveInt(s));
        System.out.println("解析结果: " + num);                  // Optional[123]

        // ② 解析失败返回 empty，自动短路
        Optional<Integer> bad = Optional.of("abc")
                .flatMap(s -> parsePositiveInt(s));
        System.out.println("解析失败: " + bad);                  // Optional.empty

        // ③ 修正 map 的套娃问题
        Optional<Optional<String>> nested = Optional.of("x").map(Optional::of);
        Optional<String> flat = Optional.of("x").flatMap(Optional::of);
        System.out.println("map 套娃:   " + nested);             // Optional[Optional[x]]
        System.out.println("flatMap:    " + flat);              // Optional[x]

        // ④ 多级链式：每一层都可能为空
        Optional<String> city = Optional.of("u-1")
                .flatMap(User::findById)
                .flatMap(User::getAddress)
                .flatMap(Address::getCity);
        System.out.println("城市: " + city);                    // Optional[深圳]

        // ⑤ mapper 返回 null 会抛 NPE
        try {
            Optional.of("x").flatMap(s -> null);
        } catch (NullPointerException e) {
            System.out.println("flatMap 返回 null 抛出: NullPointerException");
        }
    }

    /** 模拟工具方法：解析正整数，失败返回空 Optional */
    private static Optional<Integer> parsePositiveInt(String s) {
        try {
            int value = Integer.parseInt(s);
            return value > 0 ? Optional.of(value) : Optional.empty();
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    // ---- 用于演示多级链式调用的简易模型 ----
    static class User {
        private final String id;
        User(String id) { this.id = id; }
        static Optional<User> findById(String id) {
            return "u-1".equals(id) ? Optional.of(new User(id)) : Optional.empty();
        }
        Optional<Address> getAddress() {
            return Optional.of(new Address());
        }
    }

    static class Address {
        Optional<String> getCity() {
            return Optional.of("深圳");
        }
    }

    @Test
    public void testFlatMap() {
        assertEquals(Integer.valueOf(123), Optional.of("123").flatMap(flatMap::parsePositiveInt).get());
        assertTrue(Optional.of("abc").flatMap(flatMap::parsePositiveInt).isEmpty());
        assertEquals("x", Optional.of("x").flatMap(Optional::of).get());
        assertThrows(NullPointerException.class, () -> Optional.of("x").flatMap(s -> null));
    }
}
