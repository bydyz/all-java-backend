package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 06：成员 record 与局部 record
 * ============================================================================
 *
 * 【成员 record】
 *   声明在另一个类内部，隐式 static（不像内部类那样持有外部类引用）。
 *
 * 【局部 record】
 *   Java 16+ 可在方法体内声明，用于方法内临时数据结构，作用域仅限该方法。
 *
 * 【演示文件】
 *     Record06_NestedAndLocal.java —— 直接运行 main
 */
public class Record06_NestedAndLocal {

    // 成员 record（隐式 static）
    record Inner(int v) {}

    public static void main(String[] args) {
        System.out.println("========== Record 06：嵌套与局部 record ==========");
        Inner inner = new Inner(10);
        System.out.println("成员 record: " + inner);

        // 局部 record：仅在 main 内可见
        record Local(int a, int b) {
            int sum() {
                return a + b;
            }
        }
        Local local = new Local(2, 3);
        System.out.println("局部 record: " + local + ", sum = " + local.sum());

        System.out.println("Inner 是否 static = "
                + java.lang.reflect.Modifier.isStatic(Inner.class.getModifiers()));

        // ========== Record 06：嵌套与局部 record ==========
        // 成员 record: Inner[v=10]
        // 局部 record: Local[a=2, b=3], sum = 5
        // Inner 是否 static = true
    }
}
