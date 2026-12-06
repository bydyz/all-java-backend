package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.isEmpty() —— 判断容器中"是否没有值"（JDK 11 新增）
 * ============================================================================
 * 【方法签名】 public boolean isEmpty()
 * 【引入版本】 JDK 11
 *
 * 【核心作用】
 * isPresent() 的反向判断：容器为空时返回 true。
 * Java 11 引入它之后，"判空"语义可以直接写出来，不必再写 !isPresent()。
 *
 * 【JDK 17 源码】
 *   public boolean isEmpty() {
 *       return value == null;
 *   }
 *   -> 与 isPresent() 完全互补：isEmpty() == !isPresent()。
 *
 * 【参数】 无
 * 【返回】 true 表示没有值，false 表示有值
 * 【异常】 无
 *
 * 【使用场景】
 *  1. 早返回式校验：if (opt.isEmpty()) return;
 *  2. 替代可读性较差的 !opt.isPresent()；
 *  3. Java 11+ 项目中的新代码。
 *
 * 【版本注意】
 *  该方法在 Java 8 / 11 之前的运行时上不存在。若项目目标是 Java 8，
 *  只能用 !opt.isPresent()；Maven 的 compiler source/target 需设为 11 及以上
 *  才能编译本文件（当前环境 JDK 17 无此问题）。
 *
 * 【易错点】
 *  1. isEmpty() 判断的是"容器为空"，不是"值为空串/空集合"；
 *     Optional.of("") 的 isEmpty() 是 false；
 *  2. 不要与集合的 isEmpty() 混淆：Optional.of(Collections.emptyList()).isEmpty()
 *     返回 false，因为 Optional 里确实装了一个（空的）集合对象。
 *
 * 【相关 API】 isPresent()
 * ============================================================================
 */
public class isEmpty {

    public static void main(String[] args) {
        // ① 空容器
        Optional<String> empty = Optional.empty();
        System.out.println("empty().isEmpty(): " + empty.isEmpty());          // true

        // ② 有值容器
        Optional<String> present = Optional.of("hello");
        System.out.println("of(\"hello\").isEmpty(): " + present.isEmpty());  // false

        // ③ 与 isPresent() 完全互补
        System.out.println("互补关系验证: "
                + (empty.isEmpty() == !empty.isPresent()));                   // true

        // ④ 早返回写法
        Optional<String> result = Optional.ofNullable(null);
        if (result.isEmpty()) {
            System.out.println("结果为空，使用默认值");
            result = Optional.of("默认");
        }
        System.out.println("最终结果: " + result.get());

        // ⑤ 注意：装了空集合的 Optional 不是空 Optional
        Optional<java.util.List<String>> listOpt =
                Optional.of(java.util.Collections.emptyList());
        System.out.println("空集合 Optional.isEmpty(): " + listOpt.isEmpty()); // false
    }

    @Test
    public void testIsEmpty() {
        assertTrue(Optional.empty().isEmpty());
        assertFalse(Optional.of("x").isEmpty());
        assertFalse(Optional.of("").isEmpty());   // 空串不等于空 Optional
    }
}
