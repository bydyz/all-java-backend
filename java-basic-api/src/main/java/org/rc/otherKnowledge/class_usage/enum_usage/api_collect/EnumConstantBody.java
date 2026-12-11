package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：枚举常量体（常量特定的类实现）。
 *
 * 每个枚举常量可以在声明时用一对大括号重写枚举中的方法，
 * 编译器会为它生成一个匿名子类（如 Op$1）。
 * 这样不同常量可以拥有各自的行为，是"策略模式"的简洁实现。
 */
public class EnumConstantBody {

    enum Op {
        PLUS {
            @Override
            public int apply(int a, int b) {
                return a + b;
            }
        },
        MINUS {
            @Override
            public int apply(int a, int b) {
                return a - b;
            }
        },
        MULTIPLY {
            @Override
            public int apply(int a, int b) {
                return a * b;
            }
        };

        /** 抽象方法：强制每个常量必须提供自己的实现 */
        public abstract int apply(int a, int b);
    }

    public static void main(String[] args) {
        System.out.println("3 + 2 = " + Op.PLUS.apply(3, 2));       // 5
        System.out.println("3 - 2 = " + Op.MINUS.apply(3, 2));      // 1
        System.out.println("3 * 2 = " + Op.MULTIPLY.apply(3, 2));   // 6

        // 体现常量体是匿名子类
        System.out.println(Op.PLUS.getClass().getName()); // ...Op$1
    }
}


/*
 * ===== 运行结果 =====
 * 3 + 2 = 5
 * 3 - 2 = 1
 * 3 * 2 = 6
 * org.rc.otherKnowledge.class_usage.enum_usage.api_collect.EnumConstantBody$Op$1
 */
