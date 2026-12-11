package org.rc.otherKnowledge.Record_usage.api_collect;

import java.util.function.Function;
import java.util.function.ToIntFunction;

/**
 * ============================================================================
 * Record 知识点 07：访问器方法（总述未展开的 API 用法）
 * ============================================================================
 *
 * 【访问器本质】
 *   组件 x 自动生成 public int x()，是普通实例方法，可：
 *     1. 作为方法引用使用：Point::x
 *     2. 显式覆盖（override），在其中做计算/转换
 *
 * 【覆盖访问器的注意点】
 *   - 返回类型必须与组件类型一致（可协变返回其子类）
 *   - 覆盖后，equals/hashCode/toString 仍读取字段本身，而非访问器
 *
 * 【演示文件】
 *     Record07_AccessorMethods.java —— 直接运行 main
 */
public class Record07_AccessorMethods {

    record Point(int x, int y) {
        // 显式覆盖访问器：对 x 做放大返回
        @Override
        public int x() {
            return x * 10;
        }
    }

    public static void main(String[] args) {
        System.out.println("========== Record 07：访问器方法 ==========");
        Point p = new Point(3, 4);

        System.out.println("直接覆盖后的 p.x() = " + p.x());         // 30
        System.out.println("字段原值（toString）= " + p);             // Point[x=3, y=4]

        ToIntFunction<Point> xGetter = Point::x;                       // 方法引用
        Function<Point, Integer> yGetter = Point::y;
        System.out.println("方法引用 Point::x = " + xGetter.applyAsInt(p));
        System.out.println("方法引用 Point::y = " + yGetter.apply(p));

        System.out.println("equals 仍按字段: "
                + p.equals(new Point(3, 4)));                          // true（用字段 3，不是 30）

        // ========== Record 07：访问器方法 ==========
        // 直接覆盖后的 p.x() = 30
        // 字段原值（toString）= Point[x=3, y=4]
        // 方法引用 Point::x = 30
        // 方法引用 Point::y = 4
        // equals 仍按字段: true
    }
}
