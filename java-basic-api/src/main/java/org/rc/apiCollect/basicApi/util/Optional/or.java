package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.or(Supplier) —— 空容器时惰性获取"备选 Optional"（JDK 9）
 * ============================================================================
 * 【方法签名】
 *   public Optional&lt;T&gt; or(Supplier&lt;? extends Optional&lt;? extends T&gt;&gt; supplier)
 * 【引入版本】 JDK 9
 *
 * 【核心作用】
 * 有值就返回自己；没值就调用 supplier 拿一个备选 Optional 返回。
 * 与 orElse/orElseGet 的区别：这里返回的是"容器"，而不是具体的值，
 * 因此适合串联多个"都可能无结果"的数据源。
 *
 * 【JDK 17 源码】
 *   public Optional&lt;T&gt; or(Supplier&lt;? extends Optional&lt;? extends T&gt;&gt; supplier) {
 *       Objects.requireNonNull(supplier);              // 无论是否为空都检查
 *       if (isPresent()) {
 *           return this;
 *       } else {
 *           @SuppressWarnings("unchecked")
 *           Optional&lt;T&gt; r = (Optional&lt;T&gt;) supplier.get();
 *           return Objects.requireNonNull(r);          // supplier 返回值也不能为 null
 *       }
 *   }
 *   -> 惰性求值：supplier 只在容器为空时被调用。
 *
 * 【参数】 supplier —— 提供备选 Optional 的供给函数，不能返回 null
 * 【返回】 当前 Optional（有值时）或备选 Optional（无值时）
 * 【异常】 NullPointerException —— supplier 为 null，或 supplier 返回 null
 *
 * 【使用场景】
 *  1. 多级兜底：缓存 -&gt; 数据库 -&gt; 默认值，每层都返回 Optional；
 *  2. 与 stream()/flatMap() 组合，构造"第一个有结果的来源"；
 *  3. 需要保留"无结果"语义、不想过早拆箱成具体值时。
 *
 * 【易错点】
 *  1. Java 8 不可用（JDK 9 引入）；
 *  2. supplier 必须返回 Optional，不能返回普通值（那是 orElseGet 的职责）；
 *  3. supplier 返回 null 会抛 NPE，别用 () -&gt; null；
 *  4. 有值时 supplier 完全不会执行，适合放昂贵的兜底查询。
 *
 * 【相关 API】 orElse() / orElseGet() / stream()
 * ============================================================================
 */
public class or {

    public static void main(String[] args) {
        // ① 有值：直接返回自己，supplier 不执行
        Optional<String> present = Optional.of("来自缓存");
        Optional<String> r1 = present.or(() -> {
            System.out.println("这行不会输出（有值时 supplier 被跳过）");
            return Optional.of("来自数据库");
        });
        System.out.println("有值结果: " + r1);            // Optional[来自缓存]

        // ② 空值：调用 supplier 获取备选
        Optional<String> empty = Optional.empty();
        Optional<String> r2 = empty.or(() -> Optional.of("来自数据库"));
        System.out.println("空值结果: " + r2);            // Optional[来自数据库]

        // ③ 多级兜底链
        Optional<String> r3 = Optional.<String>empty()
                .or(() -> Optional.empty())              // 第一层兜底仍无结果
                .or(() -> Optional.of("最终兜底"));       // 第二层兜底
        System.out.println("多级兜底: " + r3);            // Optional[最终兜底]

        // ④ supplier 返回 null -> NPE
        try {
            Optional.empty().or(() -> null);
        } catch (NullPointerException e) {
            System.out.println("or 返回 null 抛出: NullPointerException");
        }

        // ⑤ 对比 orElseGet：or 返回容器，orElseGet 返回值
        String value = Optional.<String>empty().orElseGet(() -> "默认值");
        System.out.println("orElseGet 结果: " + value);   // 默认值
    }

    @Test
    public void testOr() {
        assertEquals("a", Optional.of("a").or(() -> Optional.of("b")).get());
        assertEquals("b", Optional.<String>empty().or(() -> Optional.of("b")).get());
        assertTrue(Optional.<String>empty().or(Optional::empty).isEmpty());
        assertThrows(NullPointerException.class, () -> Optional.empty().or(() -> null));
    }
}
