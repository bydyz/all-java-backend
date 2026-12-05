package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * ============================================================================
 * 汇总演示：Java 中获取 Class 对象的 9 种方式 + 初始化行为对比
 * ============================================================================
 *
 * 【9 种方式一览表】
 *   ┌────┬────────────────────────────────────────────┬──────────────┬────────────────┐
 *   │ 序 │ 方式                                        │ 是否触发初始化 │ 编译期/运行时   │
 *   ├────┼────────────────────────────────────────────┼──────────────┼────────────────┤
 *   │ 1  │ 类名.class（类字面常量）                     │ 否           │ 编译期         │
 *   │ 2  │ 对象.getClass()                              │ 是(已完成)    │ 运行时         │
 *   │ 3  │ Class.forName("全限定名")                    │ 是(默认)      │ 运行时         │
 *   │ 4  │ Class.forName(name,false,loader)             │ 可控          │ 运行时         │
 *   │ 5  │ ClassLoader.loadClass("全限定名")            │ 否           │ 运行时         │
 *   │ 6  │ 基本类型/void 的 .class（int.class 等）      │ 否           │ 编译期         │
 *   │ 7  │ 包装类.TYPE（Integer.TYPE 等）               │ 否           │ 编译期         │
 *   │ 8  │ 数组 .class（int[].class 等）                │ 否           │ 编译期         │
 *   │ 9  │ 反射 API 间接获取（getType/getSuperclass 等）│ 否           │ 运行时         │
 *   └────┴────────────────────────────────────────────┴──────────────┴────────────────┘
 *
 * 【核心结论】
 *   1. 无论哪种方式，同一个类在同一个类加载器下只有唯一的 Class 对象。
 *   2. 只有“主动引用”才会触发初始化：new、访问非常量静态字段、调用静态方法、
 *      Class.forName(name)（默认 initialize=true）、反射调用等。
 *   3. 类名.class、ClassLoader.loadClass()、forName(...,false,...) 都是被动引用，
 *      只加载和链接，不执行 static 块。
 *   4. 对象.getClass() 之所以“已初始化”，是因为对象创建（new）本身就是主动引用。
 */
public class GetClassSummary {

    /** 探针类：静态块执行即说明类被初始化 */
    static class InitProbe {
        static {
            System.out.println("        >>> InitProbe 静态块执行（类被初始化）");
        }
        static int value = 42;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("========== 汇总：获取 Class 对象的 9 种方式 ==========\n");

        // 1. 类名.class —— 编译期、不触发初始化
        System.out.println("【1】类名.class");
        Class<?> c1 = InitProbe.class;
        System.out.println("     " + c1 + "  （此时不应出现静态块输出）");

        // 2. 对象.getClass() —— 运行时、对象已存在则类已初始化
        System.out.println("\n【2】对象.getClass()");
        Class<?> c2 = "hello".getClass();
        System.out.println("     " + c2);

        // 3. Class.forName(String) —— 默认触发初始化
        String probeName = "org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect.GetClassSummary$InitProbe";
        System.out.println("\n【3】Class.forName(String) —— 即将触发初始化");
        Class<?> c3 = Class.forName(probeName);

        // 4. Class.forName(name, initialize, loader) —— 可控（此处先演示 false）
        System.out.println("\n【4】Class.forName(name, false, loader) —— 不触发初始化");
        Class<?> c4 = Class.forName(String.class.getName(), false, String.class.getClassLoader());
        System.out.println("     " + c4);

        // 5. ClassLoader.loadClass() —— 不触发初始化
        System.out.println("\n【5】ClassLoader.loadClass()");
        Class<?> c5 = ClassLoader.getSystemClassLoader().loadClass("java.util.HashMap");
        System.out.println("     " + c5);

        // 6. 基本类型 / void 的 .class
        System.out.println("\n【6】基本类型与 void 的 .class");
        System.out.println("     int.class → " + int.class + "，void.class → " + void.class);

        // 7. 包装类 TYPE
        System.out.println("\n【7】包装类.TYPE");
        System.out.println("     Integer.TYPE → " + Integer.TYPE + "，== int.class ? " + (Integer.TYPE == int.class));

        // 8. 数组 .class
        System.out.println("\n【8】数组 .class");
        System.out.println("     int[].class → " + int[].class + "，getName=" + int[].class.getName());

        // 9. 反射 API 间接获取
        System.out.println("\n【9】反射 API 间接获取");
        Method toUpperCase = String.class.getMethod("toUpperCase");
        Field field = InitProbe.class.getDeclaredField("value");
        System.out.println("     String.toUpperCase() 返回类型 → " + toUpperCase.getReturnType());
        System.out.println("     InitProbe.value 字段类型      → " + field.getType());

        // 唯一性验证
        System.out.println("\n========== 唯一性验证 ==========");
        System.out.println("c1 == c3（.class 与 forName）→ " + (c1 == c3));
        System.out.println("同一类型只有一个 Class 对象，与获取方式无关。");
    }
}
