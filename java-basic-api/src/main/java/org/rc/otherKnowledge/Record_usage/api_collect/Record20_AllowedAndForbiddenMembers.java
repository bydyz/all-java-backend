package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 20：允许与禁止的成员（编译期约束）
 * ============================================================================
 *
 * 【允许】
 *   - 静态字段、静态方法、静态初始化块
 *   - 实例方法（不能修改组件）
 *   - 覆盖 equals/hashCode/toString
 *   - 覆盖组件访问器
 *   - 构造器（紧凑/规范/额外）
 *
 * 【禁止（编译错误）】
 *   - 声明实例字段（组件之外的非静态字段）
 *   - 实例初始化块
 *   - abstract / native 方法
 *   - extends 其他类（隐式继承 Record）
 *   - 组件名用 Object 的 final 方法名（如 toString/getClass/wait 等）
 *
 * 【演示文件】
 *     Record20_AllowedAndForbiddenMembers.java —— 直接运行 main
 *   禁止项用注释给出，取消注释会导致编译失败，故仅保留说明。
 */
public class Record20_AllowedAndForbiddenMembers {

    record Circle(double radius) {
        private static final double PI2 = Math.PI * 2;   // 允许：静态字段

        static Circle unit() {                            // 允许：静态方法
            return new Circle(1);
        }

        static {                                          // 允许：静态初始化块
            System.out.println("  [静态初始化块] Circle 类加载");
        }

        public double circumference() {                   // 允许：实例方法
            return PI2 * radius;
        }

        @Override
        public String toString() {                        // 允许：覆盖 toString
            return "Circle(r=" + radius + ")";
        }

        // ❌ 以下均为编译错误，仅作说明：
        // private int cache;              // 不允许：实例字段
        // { cache = 1; }                  // 不允许：实例初始化块
        // abstract void foo();            // 不允许：abstract
        // native void bar();              // 不允许：native
    }

    public static void main(String[] args) {
        System.out.println("========== Record 20：允许/禁止的成员 ==========");
        Circle c = Circle.unit();
        System.out.println("c = " + c);
        System.out.println("周长 = " + c.circumference());

        // ========== Record 20：允许/禁止的成员 ==========
        //   [静态初始化块] Circle 类加载
        // c = Circle(r=1.0)
        // 周长 = 6.283185307179586
    }
}
