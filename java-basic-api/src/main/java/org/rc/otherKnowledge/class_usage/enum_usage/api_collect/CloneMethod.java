package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/**
 * 知识点：clone() —— Enum 中用 protected final 修饰，且其实现直接抛出
 * CloneNotSupportedException，因此枚举常量永远不可被克隆。
 *
 * 这与"构造器私有 + 无 public clone"一起，保证了枚举实例的全局唯一性
 * （也是枚举实现单例模式天然防克隆的原因）。
 *
 * 注意：Java 9+ 模块系统下，对 java.lang.Enum 的 protected 方法
 * setAccessible(true) 会因 java.base 未开放 java.lang 包而抛
 * InaccessibleObjectException，因此这里改用查看方法修饰符的方式来佐证。
 */
public class CloneMethod {

    enum Color {
        RED
    }

    public static void main(String[] args) throws Exception {
        Method clone = Enum.class.getDeclaredMethod("clone");
        int m = clone.getModifiers();
        System.out.println("Enum.clone() 修饰符 : " + Modifier.toString(m)); // protected final
        System.out.println("是否 protected : " + Modifier.isProtected(m));  // true
        System.out.println("是否 final : " + Modifier.isFinal(m));          // true
        System.out.println("枚举是否实现 Cloneable : " + Cloneable.class.isAssignableFrom(Color.class)); // false
        System.out.println("结论 : final 修饰不可重写 + 实现直接抛 CloneNotSupportedException → 枚举不可克隆");
    }
}


/*
 * ===== 运行结果 =====
 * Enum.clone() 修饰符 : protected final
 * 是否 protected : true
 * 是否 final : true
 * 枚举是否实现 Cloneable : false
 * 结论 : final 修饰不可重写 + 实现直接抛 CloneNotSupportedException → 枚举不可克隆
 */
