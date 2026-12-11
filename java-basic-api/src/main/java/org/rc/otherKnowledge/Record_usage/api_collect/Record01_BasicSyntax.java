package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 01：基本语法与编译器自动生成的内容
 * ============================================================================
 *
 * 【声明语法】
 *     public record Point(int x, int y) {}
 *
 * 【编译器自动生成】
 *     1. 隐式 final 类，且继承 java.lang.Record —— 因此不能再 extends 其他类
 *     2. 每个组件生成 private final 字段
 *     3. 每个组件生成同名访问器 x() / y() —— 注意不是 getX() / getY()
 *     4. 规范构造器（为所有字段赋值）
 *     5. equals / hashCode / toString，均按组件逐一计算
 *
 * 【演示文件】
 *     Record01_BasicSyntax.java —— 直接运行 main 即可看到全部输出
 */
public class Record01_BasicSyntax {

    record Point(int x, int y) {}

    public static void main(String[] args) {
        Point p = new Point(1, 2);

        System.out.println("========== Record 01：基本语法 ==========");
        System.out.println("访问器 p.x() = " + p.x());                       // 1，不是 getX()
        System.out.println("访问器 p.y() = " + p.y());                       // 2
        System.out.println("toString()   = " + p);                           // Point[x=1, y=2]
        System.out.println("equals       = " + p.equals(new Point(1, 2)));   // true
        System.out.println("hashCode     = " + p.hashCode());
        System.out.println("是否 final   = "
                + java.lang.reflect.Modifier.isFinal(Point.class.getModifiers()));
        System.out.println("父类         = " + Point.class.getSuperclass().getName());

        // ========== Record 01：基本语法 ==========
        // 访问器 p.x() = 1
        // 访问器 p.y() = 2
        // toString()   = Point[x=1, y=2]
        // equals       = true
        // hashCode     = 33
        // 是否 final   = true
        // 父类         = java.lang.Record
    }
}
