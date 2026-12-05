package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

/**
 * ============================================================================
 * 获取 Class 对象的方式五：ClassLoader.loadClass(String)
 * ============================================================================
 *
 * 【语法】
 *     ClassLoader loader = ClassLoader.getSystemClassLoader();
 *     Class<?> c = loader.loadClass("全限定类名");
 *
 * 【底层原理】
 *     loadClass() 遵循“双亲委派模型”，只把类加载到 JVM 并完成链接，
 *     【不会触发类的初始化】（属于被动引用），静态块不会执行。
 *     Class.forName(name) 之所以会初始化，是因为它在 loadClass 之后
 *     又主动调用了 initialize；而 loadClass 本身不做这一步。
 *
 * 【特点】
 *     1. 不触发初始化：只到加载 + 链接阶段。
 *     2. 受检异常：找不到类时抛 ClassNotFoundException。
 *     3. 与类加载器绑定：不同加载器加载同名类，会得到不同的 Class 对象
 *        （这正是热部署、插件隔离、Tomcat 多 WebApp 隔离的基础）。
 *     4. 加载器层级：启动类加载器（null）→ 扩展/平台类加载器 → 应用类加载器 → 自定义加载器。
 *
 * 【适用场景】
 *     - 自定义类加载器、模块化/插件化框架、热部署。
 *     - 只做类型探测而不希望执行静态块副作用的场景。
 *
 * 【对比】
 *     Class.forName(name)       → 加载 + 链接 + 初始化（默认）
 *     ClassLoader.loadClass()   → 加载 + 链接，不初始化
 *     类名.class                → 编译期引用，不初始化
 */
public class Way5_ClassLoaderLoadClass {

    static class Probe {
        static {
            System.out.println("        [Probe] 静态块执行 —— 类被初始化");
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("===== 方式五：ClassLoader.loadClass() =====\n");

        // ① 获取应用类加载器（系统类加载器）
        ClassLoader appLoader = ClassLoader.getSystemClassLoader();
        System.out.println("系统类加载器 → " + appLoader);

        Class<?> c1 = appLoader.loadClass("java.util.ArrayList");
        System.out.println("loadClass(java.util.ArrayList) → " + c1);

        // ② 自定义类：静态块不会被触发
        String probeName = "org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect.Way5_ClassLoaderLoadClass$Probe";
        System.out.println("\n--- loadClass(自定义 Probe) ---");
        Class<?> c2 = appLoader.loadClass(probeName);
        System.out.println("        上面【没有】[Probe] 静态块输出 → loadClass 不触发初始化");
        System.out.println("得到 Class → " + c2);

        // ③ 对比：Class.forName 默认会初始化，静态块此时才执行
        System.out.println("\n--- 对比 Class.forName(同一个 Probe) ---");
        Class<?> c3 = Class.forName(probeName);
        System.out.println("        上面【出现】[Probe] 静态块输出 → forName 触发初始化");
        System.out.println("c2 == c3 → " + (c2 == c3) + "（同一加载器下仍是同一个 Class 对象）");

        // ④ 获取当前类的加载器并加载类
        ClassLoader currentLoader = Way5_ClassLoaderLoadClass.class.getClassLoader();
        Class<?> c4 = currentLoader.loadClass("java.lang.String");
        System.out.println("\n当前类加载器.loadClass(String) → " + c4);

        // ⑤ 找不到类时抛异常
        try {
            appLoader.loadClass("com.notexist.Foo");
        } catch (ClassNotFoundException e) {
            System.out.println("找不到类时抛 ClassNotFoundException：" + e.getMessage());
        }
    }
}
