package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.lang.reflect.Constructor;

/**
 * 知识点：枚举与反射 —— 文档原文只提到"反射无法创建新实例"，未给出示例。
 *
 * 规则：
 *  1. 即使 setAccessible(true)，Constructor.newInstance() 对枚举也会抛
 *     IllegalArgumentException: Cannot reflectively create enum objects（JDK 内置防护）；
 *  2. 但可以通过 Enum.valueOf(Class, name) 反射式地按名字取得常量；
 *  3. Class.isEnum() 可判断是否为枚举；getEnumConstants() 可取回全部常量。
 */
public class EnumReflection {

    enum Color {
        RED, GREEN
    }

    public static void main(String[] args) throws Exception {
        Class<Color> clazz = Color.class;

        System.out.println("isEnum() : " + clazz.isEnum()); // true
        System.out.println("getEnumConstants() : " + java.util.Arrays.toString(clazz.getEnumConstants()));

        // 反射调用私有构造器会被 JDK 拦截
        Constructor<Color> ctor = clazz.getDeclaredConstructor(String.class, int.class);
        ctor.setAccessible(true);
        try {
            ctor.newInstance("FAKE", 99);
        } catch (IllegalArgumentException e) {
            System.out.println("newInstance 被拒绝 : " + e.getMessage());
            // Cannot reflectively create enum objects
        }

        // 正确做法：用 Enum.valueOf 按名字取得已存在的常量
        Color c = Enum.valueOf(clazz, "RED");
        System.out.println("valueOf 反射取得 : " + c); // RED
    }
}


/*
 * ===== 运行结果 =====
 * isEnum() : true
 * getEnumConstants() : [RED, GREEN]
 * newInstance 被拒绝 : Cannot reflectively create enum objects
 * valueOf 反射取得 : RED
 */
