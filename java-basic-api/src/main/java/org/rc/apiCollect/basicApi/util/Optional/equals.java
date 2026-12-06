package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.equals(Object obj) —— 按"容器内的值"判断两个 Optional 是否相等
 * ============================================================================
 * 【方法签名】 public boolean equals(Object obj)
 * 【引入版本】 JDK 1.8（重写 Object.equals）
 *
 * 【核心作用】
 * 两个 Optional 相等的条件：
 *  1. 都是 Optional 类型；
 *  2. 且都没有值（都是空容器）；
 *  3. 或者都有值，且两个值通过 equals() 判断相等。
 * 注意：Optional 与它包装的值本身永远不相等。
 *
 * 【JDK 17 源码】
 *   @Override
 *   public boolean equals(Object obj) {
 *       if (this == obj) return true;
 *       return obj instanceof Optional&lt;?&gt; other
 *               &amp;&amp; Objects.equals(value, other.value);
 *   }
 *   -> 内部用 Objects.equals，所以两边都为 null（空容器）时返回 true。
 *
 * 【参数】 obj —— 任意对象
 * 【返回】 相等返回 true，否则 false
 * 【异常】 无
 *
 * 【使用场景】
 *  1. 单元测试中断言两个 Optional 结果一致；
 *  2. 比较查询结果的 Optional 与期望值；
 *  3. 集合/Map 中把 Optional 当作元素或键时的相等性判断（谨慎使用）。
 *
 * 【重要背景：值基类（Value-based class）】
 *  Optional 被 @jdk.internal.ValueBased 标记，官方约定：
 *  · 相等的实例应视为可互换；
 *  · 不要对 Optional 实例做同步（synchronized），未来版本行为可能变化；
 *  · 不要依赖对象身份（==）做比较。
 *  另外 Optional 没有实现 Serializable，不建议作为 DTO 字段或缓存序列化对象。
 *
 * 【易错点】
 *  1. Optional.of("a").equals("a") 是 false —— 容器不等于值；
 *  2. Optional.empty().equals(null) 是 false —— 空容器不等于 null；
 *  3. 不要用 == 比较两个 Optional（引用比较，不可靠）；
 *  4. 数组值比较的是引用：Optional.of(new int[]{1}).equals(Optional.of(new int[]{1})) 为 false，
 *     需要自行用 Arrays.equals 比较内容。
 *
 * 【相关 API】 hashCode() / toString() / isEmpty()
 * ============================================================================
 */
public class equals {

    public static void main(String[] args) {
        Optional<String> a = Optional.of("hello");
        Optional<String> b = Optional.of("hello");
        Optional<String> c = Optional.of("world");

        // ① 同值容器相等
        System.out.println("Optional[hello] == Optional[hello]: " + a.equals(b)); // true

        // ② 不同值不相等
        System.out.println("Optional[hello] == Optional[world]: " + a.equals(c)); // false

        // ③ 两个空容器相等
        System.out.println("empty == empty: "
                + Optional.empty().equals(Optional.empty()));                     // true

        // ④ 容器 != 值本身，容器 != null
        System.out.println("容器等于值本身?: " + a.equals("hello"));              // false
        System.out.println("空容器等于 null?: " + Optional.empty().equals(null)); // false

        // ⑤ 用 == 比较引用（不可依赖！）
        System.out.println("== 引用比较: " + (a == b));                           // false

        // ⑥ 数组值比较的是引用，不是内容
        Optional<int[]> arr1 = Optional.of(new int[]{1, 2});
        Optional<int[]> arr2 = Optional.of(new int[]{1, 2});
        System.out.println("数组 Optional 相等: " + arr1.equals(arr2));           // false
        System.out.println("数组内容相等: " + java.util.Arrays.equals(arr1.get(), arr2.get())); // true
    }

    @Test
    public void testEquals() {
        assertEquals(Optional.of("a"), Optional.of("a"));
        assertNotEquals(Optional.of("a"), Optional.of("b"));
        assertEquals(Optional.empty(), Optional.empty());
        assertNotEquals(Optional.of("a"), "a");
        assertNotEquals(Optional.empty(), null);
        assertEquals(Optional.of("a").hashCode(), Optional.of("a").hashCode());
    }
}
