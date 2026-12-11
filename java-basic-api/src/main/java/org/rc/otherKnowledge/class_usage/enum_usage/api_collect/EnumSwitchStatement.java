package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：传统 switch 语句中使用枚举。
 *
 * switch 的表达式可以是枚举；case 后面直接写常量名（不带枚举类型前缀）。
 * 底层编译器按 ordinal 生成 $SwitchMap 合成表，因此非常高效。
 * 注意：case 中若遗漏枚举常量，编译器不会报错 —— 建议保留 default。
 */
public class EnumSwitchStatement {

    enum OrderStatus {
        CREATED, PAID, DELIVERED, CANCELLED
    }

    public static void main(String[] args) {
        printFlow(OrderStatus.PAID);
        printFlow(OrderStatus.DELIVERED);
    }

    static void printFlow(OrderStatus status) {
        switch (status) {
            case CREATED:
            case PAID:
                System.out.println(status + " -> 进行中");
                break;
            case DELIVERED:
                System.out.println(status + " -> 已完成");
                break;
            case CANCELLED:
                System.out.println(status + " -> 已关闭");
                break;
            default:
                throw new IllegalArgumentException("未知状态: " + status);
        }
    }
}


/*
 * ===== 运行结果 =====
 * PAID -> 进行中
 * DELIVERED -> 已完成
 */
