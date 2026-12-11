package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：getDeclaringClass() —— 返回该常量所属的枚举类型本身。
 *
 * 当常量带"常量体"（即重写方法的匿名子类）时，getClass() 返回的是匿名子类
 * （如 Op$1），而 getDeclaringClass() 仍返回枚举类型（Op）。
 * 因此判断两个常量是否属于同一枚举类型，必须用 getDeclaringClass()。
 */
public class GetDeclaringClassMethod {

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
        };

        public abstract int apply(int a, int b);
    }

    public static void main(String[] args) {
        System.out.println("PLUS.getClass() = " + Op.PLUS.getClass().getName());             // ...Op$1
        System.out.println("PLUS.getDeclaringClass() = " + Op.PLUS.getDeclaringClass().getName()); // ...Op

        // 两个不同常量的匿名子类不同，但声明类型相同
        System.out.println("getClass 相等? " + (Op.PLUS.getClass() == Op.MINUS.getClass())); // false
        System.out.println("getDeclaringClass 相等? "
                + (Op.PLUS.getDeclaringClass() == Op.MINUS.getDeclaringClass())); // true

        System.out.println("PLUS.apply(3,2) = " + Op.PLUS.apply(3, 2)); // 5
    }
}


/*
 * ===== 运行结果 =====
 * PLUS.getClass() = org.rc.otherKnowledge.class_usage.enum_usage.api_collect.GetDeclaringClassMethod$Op$1
 * PLUS.getDeclaringClass() = org.rc.otherKnowledge.class_usage.enum_usage.api_collect.GetDeclaringClassMethod$Op
 * getClass 相等? false
 * getDeclaringClass 相等? true
 * PLUS.apply(3,2) = 5
 */
