package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：不带字段/方法的"纯常量"枚举（空枚举体）。
 *
 * 这是最简单的枚举形式，编译器会为它生成 values() 和 valueOf(String)。
 * 适合一组固定的标识值，例如线程状态、操作类型等。
 */
public class EnumEmptyConstant {

    enum Signal {
        RED, GREEN, YELLOW
    }

    public static void main(String[] args) {
        // values() 遍历
        for (Signal s : Signal.values()) {
            System.out.println(s.name() + " ordinal=" + s.ordinal());
        }

        // valueOf(String) 解析
        Signal s = Signal.valueOf("GREEN");
        System.out.println("解析得到 : " + s);

        // 直接 == 比较
        if (s == Signal.GREEN) {
            System.out.println("是绿灯");
        }
    }
}


/*
 * ===== 运行结果 =====
 * RED ordinal=0
 * GREEN ordinal=1
 * YELLOW ordinal=2
 * 解析得到 : GREEN
 * 是绿灯
 */
