package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：valueOf(String) 与 Enum.valueOf(Class, String)。
 *
 * 按常量名（即 name()）精确匹配，大小写敏感；
 * 找不到抛 IllegalArgumentException，传 null 抛 NullPointerException。
 */
public class ValueOfMethod {

    enum Color {
        RED, GREEN, BLUE
    }

    public static void main(String[] args) {
        Color c = Color.valueOf("RED");
        System.out.println(c); // RED

        // 底层等价的泛型写法：Enum.valueOf(Class, String)
        Color c2 = Enum.valueOf(Color.class, "GREEN");
        System.out.println(c2); // GREEN

        // 大小写敏感，找不到抛 IllegalArgumentException
        try {
            Color.valueOf("red");
        } catch (IllegalArgumentException e) {
            System.out.println("大小写敏感 -> " + e.getMessage());
        }

        // 传 null 抛 NullPointerException（不是返回 null）
        try {
            Color.valueOf(null);
        } catch (NullPointerException e) {
            System.out.println("null 参数 -> NullPointerException");
        }
    }
}


/*
 * ===== 运行结果 =====
 * RED
 * GREEN
 * 大小写敏感 -> No enum constant org.rc.otherKnowledge.class_usage.enum_usage.api_collect.ValueOfMethod.Color.red
 * null 参数 -> NullPointerException
 */
