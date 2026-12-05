package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

/**
 * ============================================================================
 * 获取 Class 对象的方式一：类名.class（类字面常量 / class literal）
 * ============================================================================
 *
 * 【语法】
 *     Class<类名> 变量 = 类名.class;
 *     例：Class<String> c = String.class;
 *
 * 【底层原理】
 *     JVM 在类加载的“加载 + 链接”阶段，会为每一个类型（类/接口/数组/基本类型）
 *     在方法区（元空间）中创建唯一的一个 java.lang.Class 对象。
 *     “类名.class”只是拿到这个已存在对象的引用，属于“被动引用”。
 *     JVM 规范明确规定：访问类字面常量【不会触发类的初始化】，
 *     即 static 代码块、静态变量赋值都不会执行（见 LoadProbe 的演示）。
 *
 * 【特点】
 *     1. 编译期常量：类型必须在编译期就可见，否则编译不通过。
 *     2. 类型安全：泛型信息完整，String.class 的静态类型就是 Class<String>。
 *     3. 不触发初始化：static 块不执行，初始化被延迟到首次真正使用该类时。
 *     4. 无受检异常：不像 Class.forName() 需要捕获 ClassNotFoundException。
 *     5. 权限检查：对同一类型，任何地方写 类名.class 拿到的都是同一个对象。
 *
 * 【适用场景】
 *     编译期已知具体类型时的首选方式，例如：反射创建实例、类型判断、
 *     注解的 Class 类型成员（@Ann(value = String.class)）、泛型擦除后的类型令牌。
 *
 * 【唯一性验证】
 *     同一个类型在一个类加载器下只有一个 Class 对象：
 *         "abc".getClass() == String.class   → true
 *
 * 【包与目录说明】
 *     本文件所在目录 class_attribute_usage / get_class_collect 与 package 声明完全一致，
 *     符合 Java 包名规范，可直接在 IDE 中运行。
 */
public class Way1_ClassLiteral {

    /** 探针类：静态块一旦执行就说明类被初始化了 */
    static class LoadProbe {
        static {
            System.out.println("        [LoadProbe] 静态代码块执行了 —— 类被初始化");
        }
        static int value = 100;
    }

    public static void main(String[] args) {
        System.out.println("===== 方式一：类名.class（类字面常量）=====\n");

        // ① 引用类型：最常用写法
        Class<String> c1 = String.class;
        System.out.println("String.class      → " + c1);
        System.out.println("  getName()       → " + c1.getName());       // 全限定名
        System.out.println("  getSimpleName() → " + c1.getSimpleName()); // 简单名

        // ② 自定义类：注意此时 LoadProbe 的静态块【没有执行】
        Class<LoadProbe> c2 = LoadProbe.class;
        System.out.println("\nLoadProbe.class   → " + c2);
        System.out.println("  上面没有出现 [LoadProbe] 静态块输出，证明 .class 不触发初始化");

        // ③ 接口、注解、枚举类型同样适用
        Class<Runnable> c3 = Runnable.class;
        System.out.println("\nRunnable.class    → " + c3 + "，isInterface=" + c3.isInterface());

        // ④ 类型安全由编译器保证：下面这行会编译报错，因为 String 不是 Integer
        // Class<Integer> wrong = String.class;  // 编译错误：类型不匹配

        // ⑤ 真正使用静态成员时才会触发初始化
        System.out.println("\n--- 首次主动使用 LoadProbe.value ---");
        System.out.println("LoadProbe.value   → " + LoadProbe.value); // 此刻才打印静态块
    }
}
