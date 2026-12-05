package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

/**
 * ============================================================================
 * 获取 Class 对象的方式三：Class.forName(String className)
 * ============================================================================
 *
 * 【语法】
 *     Class<?> c = Class.forName("全限定类名");
 *     例：Class<?> c = Class.forName("java.lang.String");
 *
 * 【底层原理】
 *     通过【字符串形式的全限定类名】在运行时查找并加载类，返回对应的 Class 对象。
 *     它本质上是调用三参数重载：
 *         Class.forName(className, true, 当前类的类加载器)
 *     第二个参数 initialize = true，因此默认【会触发类的初始化】，
 *     static 代码块会立即执行（与 类名.class 的核心区别）。
 *
 * 【特点】
 *     1. 运行时按字符串加载：类型不必在编译期可见，配置化、插件化场景的关键。
 *     2. 默认触发初始化：static 块执行、静态变量完成赋值。
 *     3. 受检异常：找不到类时抛 ClassNotFoundException，必须捕获或声明抛出。
 *     4. 参数是“二进制名”：内部类要用 外部类$内部类 的形式。
 *
 * 【适用场景】
 *     - 框架根据配置文件里的类名字符串加载类（如 JDBC 驱动 Class.forName("com.mysql.cj.jdbc.Driver")）。
 *     - 反射工厂、依赖注入容器按配置实例化对象。
 *
 * 【注意】
 *     若只想加载而不初始化，请使用三参数重载并传 initialize=false，
 *     或使用 ClassLoader.loadClass()（见 Way4、Way5）。
 */
public class Way3_ClassForName {

    /** 探针类：静态块执行即代表初始化发生 */
    static class DynamicProbe {
        static {
            System.out.println("        [DynamicProbe] 静态块执行 —— 类被初始化");
        }
    }

    public static void main(String[] args) {
        System.out.println("===== 方式三：Class.forName(String) =====\n");

        try {
            // ① JDK 内置类：按全限定名加载
            Class<?> c1 = Class.forName("java.lang.String");
            System.out.println("forName(\"java.lang.String\") → " + c1);

            // ② 自定义类：注意内部类的二进制名写法（外部类$内部类）
            String innerName =
                    "org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect.Way3_ClassForName$DynamicProbe";
            System.out.println("\n--- 调用 Class.forName(自定义探针类) ---");
            Class<?> c2 = Class.forName(innerName);
            System.out.println("        上面这一行会先打印 [DynamicProbe] 静态块 → 证明触发了初始化");
            System.out.println("forName(DynamicProbe) → " + c2);

            // ③ 与 .class 对比：拿到的是同一个 Class 对象
            System.out.println("\nc2 == DynamicProbe.class → " + (c2 == DynamicProbe.class));

            // ④ 类不存在时抛异常
            try {
                Class.forName("com.notexist.NoSuchClass");
            } catch (ClassNotFoundException e) {
                System.out.println("\n类不存在时抛出 ClassNotFoundException：" + e.getMessage());
            }

        } catch (ClassNotFoundException e) {
            System.err.println("加载类失败：" + e.getMessage());
        }
    }
}
