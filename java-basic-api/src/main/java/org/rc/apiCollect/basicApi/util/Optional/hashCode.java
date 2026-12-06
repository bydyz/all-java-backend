package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.hashCode() —— 返回容器值的哈希码，空容器返回 0
 * ============================================================================
 * 【方法签名】 public int hashCode()
 * 【引入版本】 JDK 1.8（重写 Object.hashCode）
 *
 * 【核心作用】
 * 有值时返回所包装值的 hashCode；空值时返回 0。
 * 它与 equals() 保持一致：若两个 Optional equals 为 true，hashCode 必然相同。
 *
 * 【JDK 17 源码】
 *   @Override
 *   public int hashCode() {
 *       return Objects.hashCode(value);
 *   }
 *   -> Objects.hashCode(null) 返回 0，所以空容器的哈希码就是 0。
 *
 * 【参数】 无
 * 【返回】 值的哈希码，或 0（空容器）
 * 【异常】 无
 *
 * 【使用场景】
 *  1. 把 Optional 放入 HashSet / HashMap 作为元素或键时（需谨慎）；
 *  2. 单元测试中验证 equals/hashCode 契约；
 *  3. 调试时快速查看容器内容特征。
 *
 * 【易错点】
 *  1. 哈希码相同不代表对象相等，必须配合 equals() 使用；
 *  2. Optional 是值基类且不可序列化，不推荐作为 HashMap 的键或持久化字段；
 *  3. 空容器 hashCode 为 0，与包装了 hashCode 为 0 的对象（如 Integer 0）的 Optional
 *     哈希码相同，但两者 equals 为 false —— 这是正常的哈希碰撞；
 *  4. 数组值的 hashCode 是身份哈希，每次 new 都不同，别指望内容一致。
 *
 * 【相关 API】 equals() / toString()
 * ============================================================================
 */
public class hashCode {

    public static void main(String[] args) {
        // ① 有值：等于值本身的 hashCode
        Optional<String> opt = Optional.of("hello");
        System.out.println("Optional[hello].hashCode(): " + opt.hashCode());
        System.out.println("\"hello\".hashCode():        " + "hello".hashCode());
        System.out.println("两者相同: " + (opt.hashCode() == "hello".hashCode())); // true

        // ② 空容器：hashCode 为 0
        System.out.println("empty().hashCode(): " + Optional.empty().hashCode());  // 0

        // ③ 哈希碰撞：Integer 0 的 hashCode 也是 0
        Optional<Integer> zero = Optional.of(0);
        System.out.println("Optional[0].hashCode(): " + zero.hashCode());          // 0
        System.out.println("与空容器 equals?: " + zero.equals(Optional.empty()));  // false

        // ④ equals/hashCode 契约验证
        Optional<String> another = Optional.of("hello");
        System.out.println("equals: " + opt.equals(another)
                + "，hashCode 相同: " + (opt.hashCode() == another.hashCode())); // true, true
    }

    @Test
    public void testHashCode() {
        assertEquals("hello".hashCode(), Optional.of("hello").hashCode());
        assertEquals(0, Optional.empty().hashCode());
        assertEquals(Optional.of("a").hashCode(), Optional.of("a").hashCode());
        assertEquals(0, Optional.of(0).hashCode());   // Integer 0 的 hashCode 是 0
    }
}
