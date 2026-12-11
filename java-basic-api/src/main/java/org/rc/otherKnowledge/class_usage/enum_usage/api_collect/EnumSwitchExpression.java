package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：switch 表达式（Java 14 正式，Java 17 可用）—— 文档原文未覆盖。
 *
 * 与传统 switch 语句的区别：
 *  1. 用 "->" 箭头标签，无需 break，不会贯穿（fall-through）；
 *  2. 是一个表达式，有返回值，可直接赋给变量；
 *  3. 多标签用逗号分隔；需要多行逻辑时用代码块 + yield 返回值；
 *  4. 穷举所有常量时可不写 default（编译器会检查）。
 */
public class EnumSwitchExpression {

    enum OrderStatus {
        CREATED, PAID, DELIVERED, CANCELLED
    }

    public static void main(String[] args) {
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status + " -> " + describe(status));
        }
    }

    static String describe(OrderStatus status) {
        // switch 表达式：有返回值，case 用 ->，多标签用逗号
        return switch (status) {
            case CREATED, PAID -> "进行中";
            case DELIVERED -> {
                // 多行逻辑用代码块，必须用 yield 返回值
                yield "已完成";
            }
            case CANCELLED -> "已关闭";
            // 已穷举全部常量，可省略 default
        };
    }
}


/*
 * ===== 运行结果 =====
 * CREATED -> 进行中
 * PAID -> 进行中
 * DELIVERED -> 已完成
 * CANCELLED -> 已关闭
 */
