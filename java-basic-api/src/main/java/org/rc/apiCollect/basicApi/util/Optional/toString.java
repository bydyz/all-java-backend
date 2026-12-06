package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.toString() —— 用于调试的字符串表示
 * ============================================================================
 * 【方法签名】 public String toString()
 * 【引入版本】 JDK 1.8（重写 Object.toString）
 *
 * 【核心作用】
 * 返回 Optional 的可读字符串：
 *  · 有值时形如 Optional[值]
 *  · 空容器时固定为 Optional.empty
 * 主要用于日志输出和调试，官方明确说明具体格式未指定，可能随 JDK 版本变化。
 *
 * 【JDK 17 源码】
 *   @Override
 *   public String toString() {
 *       return value != null
 *           ? String.format("Optional[%s]", value)
 *           : "Optional.empty";
 *   }
 *   -> 有值时内部调用 String.format，最终会调用值的 toString()。
 *
 * 【参数】 无
 * 【返回】 非空的调试字符串
 * 【异常】 无（除非值的 toString() 自己抛异常）
 *
 * 【使用场景】
 *  1. 日志打印查询结果：log.info("user = {}", userOpt)；
 *  2. 调试时 System.out.println(opt)；
 *  3. 断言失败信息中展示 Optional 内容。
 *
 * 【易错点】
 *  1. 不要把 toString() 的结果当作数据格式来解析 —— 格式未承诺稳定；
 *  2. Optional.empty 与 Optional[null] 的区别：Optional 内部不允许装 null，
 *     所以"装了 null 字符串"会显示为 Optional[null]，但它确实是有值容器：
 *     Optional.of("null") / Optional.ofNullable("null") -> Optional[null]；
 *  3. 值的 toString() 可能很昂贵或包含敏感信息，日志中注意脱敏；
 *  4. 若值是数组，toString() 打印的是地址哈希，需用 Arrays.toString()。
 *
 * 【相关 API】 equals() / hashCode() / isPresent()
 * ============================================================================
 */
public class toString {

    public static void main(String[] args) {
        // ① 有值：Optional[值]
        Optional<String> opt = Optional.of("hello");
        System.out.println("有值: " + opt);                          // Optional[hello]
        System.out.println("显式调用: " + opt.toString());            // Optional[hello]

        // ② 空容器：Optional.empty
        System.out.println("空容器: " + Optional.empty());           // Optional.empty

        // ③ ofNullable(null) 与值为字符串 "null" 的区别
        System.out.println("ofNullable(null): " + Optional.ofNullable(null));       // Optional.empty
        System.out.println("包装字符串null: " + Optional.ofNullable("null"));        // Optional[null]
        System.out.println("后者是否有值: " + Optional.ofNullable("null").isPresent()); // true

        // ④ 对象值：调用对象自己的 toString()
        Optional<User> user = Optional.of(new User("张三", 18));
        System.out.println("对象值: " + user);                       // Optional[User{name='张三', age=18}]

        // ⑤ 数组值：只打印地址（需自行用 Arrays.toString）
        Optional<int[]> arr = Optional.of(new int[]{1, 2, 3});
        System.out.println("数组值: " + arr);                        // Optional[[I@....]
        System.out.println("数组内容: " + java.util.Arrays.toString(arr.get())); // [1, 2, 3]
    }

    static class User {
        private final String name;
        private final int age;
        User(String name, int age) { this.name = name; this.age = age; }
        @Override
        public String toString() {
            return "User{name='" + name + "', age=" + age + '}';
        }
    }

    @Test
    public void testToString() {
        assertEquals("Optional[hello]", Optional.of("hello").toString());
        assertEquals("Optional.empty", Optional.empty().toString());
        assertEquals("Optional[null]", Optional.ofNullable("null").toString());
        assertTrue(Optional.of("hello").toString().contains("hello"));
    }
}
