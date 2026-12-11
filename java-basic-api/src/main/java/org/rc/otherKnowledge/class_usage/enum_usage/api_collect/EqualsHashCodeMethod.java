package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.util.HashMap;
import java.util.Map;

/**
 * 知识点：equals() / hashCode() —— Enum 中二者都是 final。
 *
 * equals 等价于 ==（引用相等），hashCode 基于对象标识（identity），
 * 而枚举常量全局唯一，所以可直接用 == 比较，也可安全地作为 Map 的 key。
 */
public class EqualsHashCodeMethod {

    enum Color {
        RED, GREEN
    }

    public static void main(String[] args) {
        Color a = Color.RED;
        Color b = Color.valueOf("RED"); // 同一个实例

        System.out.println("a == b : " + (a == b));                       // true
        System.out.println("a.equals(b) : " + a.equals(b));               // true
        System.out.println("hashCode 相同 : " + (a.hashCode() == b.hashCode())); // true
        System.out.println("与字符串比较 : " + a.equals("RED"));          // false

        // 枚举作为 Map key
        Map<Color, String> map = new HashMap<>();
        map.put(Color.RED, "红色");
        System.out.println("按同一常量取回 : " + map.get(b)); // 红色
    }
}


/*
 * ===== 运行结果 =====
 * a == b : true
 * a.equals(b) : true
 * hashCode 相同 : true
 * 与字符串比较 : false
 * 按同一常量取回 : 红色
 */
