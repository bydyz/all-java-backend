package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.util.EnumSet;

/**
 * 知识点：枚举的泛型边界 <T extends Enum<T>> 与 Class<T> 令牌。
 *
 * Enum.valueOf 的签名是 static <T extends Enum<T>> T valueOf(Class<T>, String)，
 * 表示 T 必须是某个枚举类型本身。编写通用枚举工具方法时，
 * 常需传入 Class<T> 令牌，因为泛型擦除后无法直接拿到枚举类型。
 */
public class EnumGenericBound {

    enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /** 通用的"安全解析"工具：解析失败返回默认常量而不抛异常 */
    static <T extends Enum<T>> T parseSafely(Class<T> enumClass, String name, T defaultValue) {
        try {
            return Enum.valueOf(enumClass, name);
        } catch (IllegalArgumentException | NullPointerException e) {
            return defaultValue;
        }
    }

    /** 通用的"取补集"工具：返回除指定常量外的所有常量 */
    static <T extends Enum<T>> EnumSet<T> except(Class<T> enumClass, T exclude) {
        EnumSet<T> all = EnumSet.allOf(enumClass);
        all.remove(exclude);
        return all;
    }

    public static void main(String[] args) {
        Direction d = parseSafely(Direction.class, "UP", Direction.UP);
        System.out.println("解析 UP : " + d); // UP

        Direction bad = parseSafely(Direction.class, "up", Direction.UP);
        System.out.println("解析 up（失败回退）: " + bad); // UP

        System.out.println("除 UP 外 : " + except(Direction.class, Direction.UP)); // [DOWN, LEFT, RIGHT]
    }
}


/*
 * ===== 运行结果 =====
 * 解析 UP : UP
 * 解析 up（失败回退）: UP
 * 除 UP 外 : [DOWN, LEFT, RIGHT]
 */
