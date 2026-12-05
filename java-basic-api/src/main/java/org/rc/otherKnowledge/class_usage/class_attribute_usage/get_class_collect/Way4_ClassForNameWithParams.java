package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

/**
 * ============================================================================
 * 获取 Class 对象的方式四：Class.forName(名称, 是否初始化, 类加载器)
 * ============================================================================
 *
 * 【语法】
 *     Class<?> c = Class.forName(String name, boolean initialize, ClassLoader loader);
 *     例：Class.forName("com.X", false, X.class.getClassLoader());
 *
 * 【三个参数的含义】
 *     1. name       ：类的二进制名（全限定名，内部类用 外部类$内部类）。
 *     2. initialize ：true → 加载后立即初始化（执行 static 块）；
 *                     false → 只加载 + 链接，不初始化。
 *     3. loader     ：指定由哪个类加载器加载；传 null 表示使用启动类加载器
 *                     （bootstrap class loader），只能加载 JDK 核心类。
 *
 * 【底层原理】
 *     单参数 Class.forName(name) 内部正是调用本重载：
 *         Class.forName(name, true, Reflection.getCallerClass().getClassLoader())
 *     所以本方式是 forName 的完整形态，可控性最强。
 *
 * 【特点】
 *     1. 可控初始化：通过 initialize 参数精确选择是否执行 static 块。
 *     2. 可控类加载器：可指定自定义 ClassLoader，用于插件、热部署、隔离加载。
 *     3. 受检异常：类找不到时抛 ClassNotFoundException。
 *
 * 【适用场景】
 *     - 防注入/懒加载：只想拿到 Class 元数据，不想触发初始化副作用。
 *     - 框架按指定类加载器加载插件类。
 *     - 需要区分“加载完成”和“初始化完成”的底层框架开发。
 */
public class Way4_ClassForNameWithParams {

    static class LazyProbe {
        static {
            System.out.println("        [LazyProbe] 静态块执行 —— 类被初始化");
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("===== 方式四：Class.forName(name, initialize, loader) =====\n");

        String name = "org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect.Way4_ClassForNameWithParams$LazyProbe";
        ClassLoader loader = Way4_ClassForNameWithParams.class.getClassLoader();

        // ① initialize = false：只加载、不初始化，静态块不会执行
        System.out.println("--- forName(name, false, loader) ---");
        Class<?> c1 = Class.forName(name, false, loader);
        System.out.println("        此处应【没有】[LazyProbe] 静态块输出");
        System.out.println("得到 Class → " + c1);

        // ② initialize = true：立即初始化，静态块执行
        System.out.println("\n--- forName(name, true, loader) ---");
        Class<?> c2 = Class.forName(name, true, loader);
        System.out.println("        此处应【出现】[LazyProbe] 静态块输出");
        System.out.println("得到 Class → " + c2);

        // ③ 两种方式拿到的是同一个 Class 对象（同一个类加载器下）
        System.out.println("\nc1 == c2 → " + (c1 == c2));

        // ④ loader = null 表示启动类加载器，只能加载核心类
        Class<?> stringClass = Class.forName("java.lang.String", false, null);
        System.out.println("forName(String, false, null) → " + stringClass);

        // ⑤ 注意：加载器不同，即使类名相同也可能得到不同的 Class 对象
        //    （这里仅演示如何获取加载器，不做自定义加载器实现）
        ClassLoader appLoader = ClassLoader.getSystemClassLoader();
        System.out.println("当前类加载器 → " + loader);
        System.out.println("系统类加载器 → " + appLoader);
    }
}
