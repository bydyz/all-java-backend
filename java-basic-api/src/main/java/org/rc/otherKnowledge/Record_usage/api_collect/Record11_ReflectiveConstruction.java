package org.rc.otherKnowledge.Record_usage.api_collect;

import java.lang.reflect.Constructor;

/**
 * ============================================================================
 * Record 知识点 11：通过反射调用规范构造器创建 record
 * ============================================================================
 *
 * 【要点】
 *   record 的规范构造器签名 = 组件列表类型，可用 getDeclaredConstructor(...) 拿到。
 *   newInstance(...) 时同样会执行紧凑构造器里的校验逻辑。
 *
 * 【演示文件】
 *     Record11_ReflectiveConstruction.java —— 直接运行 main
 */
public class Record11_ReflectiveConstruction {

    record Point(int x, int y) {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Record 11：反射构造 ==========");
        Constructor<Point> ctor = Point.class.getDeclaredConstructor(int.class, int.class);
        Point p = ctor.newInstance(7, 8);
        System.out.println("反射创建: " + p);
        System.out.println("构造器参数个数 = " + ctor.getParameterCount());

        // 反射拿到所有构造器
        Constructor<?>[] all = Point.class.getDeclaredConstructors();
        System.out.println("构造器总数 = " + all.length);
        for (Constructor<?> c : all) {
            System.out.println("  " + c);
        }

        // ========== Record 11：反射构造 ==========
        // 反射创建: Point[x=7, y=8]
        // 构造器参数个数 = 2
        // 构造器总数 = 1
        //   org.rc.otherKnowledge.Record_usage.api_collect.Record11_ReflectiveConstruction$Point(int,int)
    }
}
