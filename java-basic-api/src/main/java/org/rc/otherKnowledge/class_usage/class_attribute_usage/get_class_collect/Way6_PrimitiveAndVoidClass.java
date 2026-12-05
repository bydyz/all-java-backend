package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

/**
 * ============================================================================
 * 获取 Class 对象的方式六：基本数据类型（及 void）的 .class
 * ============================================================================
 *
 * 【语法】
 *     Class<?> c = int.class;
 *     Class<?> v = void.class;
 *
 * 【8 种基本类型 + void】
 *     boolean / byte / char / short / int / long / float / double / void
 *
 * 【底层原理】
 *     JVM 为 8 种基本类型和 void 也各自创建了一个 Class 对象，
 *     但它们【不代表某个类】，而是代表类型本身。
 *     基本类型的 Class 没有父类、没有构造器、不能 newInstance()。
 *
 * 【特点】
 *     1. getName() 返回类型关键字本身，如 int.class.getName() → "int"；
 *        toString() 同样打印 "int"，而不是 "class java.lang.Integer"。
 *     2. isPrimitive() 返回 true（void.class 也为 true）。
 *     3. int.class != Integer.class：一个是基本类型，一个是引用类型。
 *     4. 泛型细节（JLS 15.8.2）：int.class 的静态类型是 Class<Integer>，
 *        即编译期用包装类作为泛型参数，所以 Class<Integer> c = int.class; 合法。
 *     5. void.class 常用于反射判断方法返回值类型（Method.getReturnType()）。
 *
 * 【适用场景】
 *     - 反射中描述方法签名（参数类型 / 返回类型）。
 *     - 框架做类型转换时区分基本类型与包装类型。
 *
 * 【坑】
 *     基本类型不是对象，不能调用 getClass()；只能写 int.class
 *     或通过包装类的 TYPE 字段（见 Way7）。
 */
public class Way6_PrimitiveAndVoidClass {

    public static void main(String[] args) {
        System.out.println("===== 方式六：基本数据类型与 void 的 .class =====\n");

        // ① 8 种基本类型 + void 全部有 .class 字面量
        Class<?>[] classes = {
                boolean.class, byte.class, char.class, short.class,
                int.class, long.class, float.class, double.class, void.class
        };
        for (Class<?> c : classes) {
            System.out.printf("%-8s toString=%-8s isPrimitive=%-5s getName=%s%n",
                    c.getSimpleName(), c, c.isPrimitive(), c.getName());
        }

        // ② 基本类型 vs 包装类型：是完全不同的两个 Class 对象
        System.out.println("\nint.class == Integer.class ? " + (int.class == Integer.class)); // false
        System.out.println("int.class == Integer.TYPE  ? " + (int.class == Integer.TYPE));   // true

        // ③ 泛型细节：int.class 的静态类型可以写成 Class<Integer>
        Class<Integer> ci = int.class;  // JLS 规定合法
        System.out.println("\nClass<Integer> ci = int.class → " + ci);

        // ④ 基本类型 Class 的能力受限
        System.out.println("int.class.getSuperclass() → " + int.class.getSuperclass()); // null
        System.out.println("int.class.isArray()       → " + int.class.isArray());       // false
        // int.class.newInstance();  // 会抛 InstantiationException，基本类型无法实例化

        // ⑤ void.class 的典型用途：判断方法是否无返回值
        System.out.println("\nvoid.class.getName() → " + void.class.getName());
    }
}
