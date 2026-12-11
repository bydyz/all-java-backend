package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 17：java.lang.Record 基类（总述未讲解，此处补全）
 * ============================================================================
 *
 * 【是什么】
 *   java.lang.Record 是所有 record 的公共抽象父类（Java 14+）。
 *   编译器生成的 record 隐式 extends Record，因此不能再继承其他类。
 *
 * 【API】
 *   - protected Record()                       构造器（仅供编译器生成代码调用）
 *   - public abstract boolean equals(Object)   抽象，由编译器生成实现
 *   - public abstract int hashCode()           抽象，由编译器生成实现
 *   - public abstract String toString()        抽象，由编译器生成实现
 *
 * 【用途】
 *   可用 Record.class.isAssignableFrom(SomeRecord.class) 判断；但更推荐 Class.isRecord()。
 *
 * 【演示文件】
 *     Record17_JavaLangRecordBase.java —— 直接运行 main
 */
public class Record17_JavaLangRecordBase {

    record Point(int x, int y) {}

    public static void main(String[] args) {
        System.out.println("========== Record 17：java.lang.Record 基类 ==========");
        System.out.println("Point 父类 = " + Point.class.getSuperclass().getName());
        System.out.println("Record.class.isAssignableFrom(Point.class) = "
                + Record.class.isAssignableFrom(Point.class));
        System.out.println("Point.class.isRecord() = " + Point.class.isRecord());

        System.out.println("Record 是抽象类? "
                + java.lang.reflect.Modifier.isAbstract(Record.class.getModifiers()));
        System.out.println("Record 声明的方法:");
        for (java.lang.reflect.Method m : Record.class.getDeclaredMethods()) {
            System.out.println("  " + m.getReturnType().getSimpleName() + " " + m.getName());
        }

        // ========== Record 17：java.lang.Record 基类 ==========
        // Point 父类 = java.lang.Record
        // Record.class.isAssignableFrom(Point.class) = true
        // Point.class.isRecord() = true
        // Record 是抽象类? true
        // Record 声明的方法:
        //   boolean equals
        //   String toString
        //   int hashCode
    }
}
