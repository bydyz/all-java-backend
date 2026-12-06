package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.ofNullable(T value) —— 兼容 null 的"安全"工厂方法
 * ============================================================================
 * 【方法签名】 public static &lt;T&gt; Optional&lt;T&gt; ofNullable(T value)
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 把"可能为 null"的值包装成 Optional：value 非 null 则等价于 of(value)，
 * value 为 null 则返回 empty()。这是日常业务代码中最常用的入口方法。
 *
 * 【JDK 17 源码】
 *   @SuppressWarnings("unchecked")
 *   public static &lt;T&gt; Optional&lt;T&gt; ofNullable(T value) {
 *       return value == null ? (Optional&lt;T&gt;) EMPTY
 *                            : new Optional&lt;&gt;(value);
 *   }
 *   -> null 时复用静态 EMPTY 常量，非 null 时新建实例。
 *
 * 【参数】 value —— 允许为 null 的值
 * 【返回】 非 null 时返回含值 Optional；null 时返回空 Optional
 * 【异常】 无（这正是它与 of() 的最大区别）
 *
 * 【使用场景】
 *  1. DAO / 远程调用 / Map.get() 等可能返回 null 的结果：
 *     Optional.ofNullable(userDao.findById(id))；
 *  2. 方法参数可能为 null 时做防御性包装；
 *  3. 替代三元表达式 Optional.of(x == null ? default : x) 这种啰嗦写法。
 *
 * 【易错点】
 *  1. ofNullable 只判断"传进来的值"，不会递归拆包：
 *     Optional.ofNullable(Optional.of("x")) 得到 Optional&lt;Optional&lt;String&gt;&gt;；
 *  2. 它能防止"包装时 NPE"，但取值时若直接 get() 仍可能抛 NoSuchElementException；
 *  3. 别为了用 Optional 而把方法的每个参数都包一层，Optional 最适合做返回值；
 *  4. 对集合不要用 ofNullable 判断空集合：空集合本身非 null，会得到"有值"的 Optional，
 *     想判断集合是否为空应使用 collection.isEmpty() 或 stream().findFirst()。
 *
 * 【对比】
 *  Optional.of(null)         -> 抛 NullPointerException
 *  Optional.ofNullable(null) -> 返回 Optional.empty()
 *
 * 【相关 API】 of(T) / empty() / isPresent()
 * ============================================================================
 */
public class ofNullable {

    public static void main(String[] args) {
        // ① 非 null 值：正常包装
        String name = "张三";
        Optional<String> opt1 = Optional.ofNullable(name);
        System.out.println("非 null: " + opt1);                  // Optional[张三]

        // ② null 值：得到空容器，而不是抛异常
        String missing = null;
        Optional<String> opt2 = Optional.ofNullable(missing);
        System.out.println("null: " + opt2);                     // Optional.empty
        System.out.println("是否有值: " + opt2.isPresent());     // false

        // ③ 模拟 DAO 查询，配合 orElse 提供兜底
        String dbResult = null;
        String userName = Optional.ofNullable(dbResult).orElse("匿名用户");
        System.out.println("查询结果兜底: " + userName);         // 匿名用户

        // ④ 空集合不会变成空 Optional（集合对象本身非 null）
        java.util.List<String> emptyList = java.util.Collections.emptyList();
        Optional<java.util.List<String>> listOpt = Optional.ofNullable(emptyList);
        System.out.println("空集合被包装为: " + (listOpt.isPresent() ? "有值" : "空"));
        // 输出"有值" —— 判断集合是否为空请用 list.isEmpty()

        // ⑤ 嵌套陷阱：ofNullable 不会自动拆掉已有 Optional
        Optional<Optional<String>> nested = Optional.ofNullable(Optional.of("x"));
        System.out.println("嵌套容器: " + nested);               // Optional[Optional[x]]
    }

    @Test
    public void testOfNullable() {
        assertTrue(Optional.ofNullable(null).isEmpty());
        assertEquals("abc", Optional.ofNullable("abc").get());
        assertEquals("默认", Optional.ofNullable((String) null).orElse("默认"));
    }
}
