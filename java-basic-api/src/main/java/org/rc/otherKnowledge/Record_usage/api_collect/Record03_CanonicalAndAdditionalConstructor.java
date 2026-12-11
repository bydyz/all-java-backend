package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 03：规范构造器与额外构造器
 * ============================================================================
 *
 * 【规范构造器 canonical constructor】
 *   与 record 头部签名完全一致的构造器，必须显式为所有组件赋值：
 *       public Point(int x, int y) { this.x = x; this.y = y; }
 *   注意：它与紧凑构造器不能同时声明（二者都是对规范构造器的定义方式）。
 *
 * 【额外构造器 additional constructor】
 *   任意重载构造器，但第一条语句必须委托给另一个构造器（this(...)）：
 *       public Point() { this(0, 0); }
 *   不能直接给字段赋值（字段是 final 且只能由规范构造器赋值）。
 *
 * 【演示文件】
 *     Record03_CanonicalAndAdditionalConstructor.java —— 直接运行 main
 */
public class Record03_CanonicalAndAdditionalConstructor {

    record Point(int x, int y) {
        // 规范构造器：显式全写
        public Point(int x, int y) {
            System.out.println("  [规范构造器] 被调用");
            this.x = x;
            this.y = y;
        }

        // 额外构造器：必须委托
        public Point() {
            this(0, 0);
        }

        public Point(int v) {
            this(v, v);
        }
    }

    public static void main(String[] args) {
        System.out.println("========== Record 03：规范/额外构造器 ==========");
        System.out.println("new Point()    = " + new Point());
        System.out.println("new Point(5)   = " + new Point(5));
        System.out.println("new Point(1,2) = " + new Point(1, 2));

        // ========== Record 03：规范/额外构造器 ==========
        //     [规范构造器] 被调用
        // new Point()    = Point[x=0, y=0]
        //     [规范构造器] 被调用
        // new Point(5)   = Point[x=5, y=5]
        //     [规范构造器] 被调用
        // new Point(1,2) = Point[x=1, y=2]
    }
}
