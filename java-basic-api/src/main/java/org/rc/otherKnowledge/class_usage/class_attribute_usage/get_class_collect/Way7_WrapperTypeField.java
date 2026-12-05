package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

/**
 * ============================================================================
 * 获取 Class 对象的方式七：包装类的 TYPE 静态常量（基本类型专用）
 * ============================================================================
 *
 * 【语法】
 *     Class<?> c = Integer.TYPE;   // 等价于 int.class
 *
 * 【原理】
 *     每个包装类内部都定义了一个公开静态常量：
 *         public static final Class<Integer> TYPE = int.class;  // Integer 中
 *     它在包装类初始化时指向对应基本类型的 Class 对象。
 *     这是 JDK 为了在反射/泛型场景下拿到基本类型 Class 而提供的标准入口。
 *
 * 【8 种包装类与 TYPE 的对应】
 *     Boolean.TYPE   → boolean.class
 *     Byte.TYPE      → byte.class
 *     Character.TYPE → char.class
 *     Short.TYPE     → short.class
 *     Integer.TYPE   → int.class
 *     Long.TYPE      → long.class
 *     Float.TYPE     → float.class
 *     Double.TYPE    → double.class
 *     （void 没有包装类，用 Void.TYPE 或 void.class；Void.TYPE == void.class）
 *
 * 【特点】
 *     1. Integer.TYPE == int.class 恒为 true（同一个对象）。
 *     2. 它拿到的是【基本类型】的 Class，不是包装类自身的 Class：
 *        Integer.TYPE != Integer.class。
 *     3. 是 static final 常量，编译期可见，不触发额外初始化副作用。
 *
 * 【适用场景】
 *     - 反射框架判断方法参数/字段是否为基本类型。
 *     - 泛型签名中无法直接写 int.class 语义时的替代（如某些注解 API）。
 *     - 历史代码兼容（早期 JDK 常见写法）。
 *
 * 【提示】
 *     现代代码更推荐直接写 int.class，更直观；TYPE 主要用于框架底层和 JDK API。
 */
public class Way7_WrapperTypeField {

    public static void main(String[] args) {
        System.out.println("===== 方式七：包装类.TYPE 静态常量 =====\n");

        // ① 包装类 TYPE 与基本类型字面量的关系
        System.out.println("Integer.TYPE  → " + Integer.TYPE);
        System.out.println("Integer.TYPE == int.class      ? " + (Integer.TYPE == int.class));      // true
        System.out.println("Integer.TYPE == Integer.class  ? " + (Integer.TYPE == Integer.class));  // false

        // ② 8 种包装类的 TYPE 全部列出
        Class<?>[] typeFields = {
                Boolean.TYPE, Byte.TYPE, Character.TYPE, Short.TYPE,
                Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Void.TYPE
        };
        System.out.println("\n8 种包装类 TYPE + Void.TYPE：");
        for (Class<?> c : typeFields) {
            System.out.println("  " + c + "  isPrimitive=" + c.isPrimitive());
        }
        System.out.println("Void.TYPE == void.class ? " + (Void.TYPE == void.class)); // true

        // ③ 典型用途：判断字段类型是不是基本类型
        System.out.println("\nInteger.TYPE.isPrimitive() → " + Integer.TYPE.isPrimitive());
        System.out.println("Integer.class.isPrimitive() → " + Integer.class.isPrimitive()); // false

        // ④ 泛型角度：TYPE 也是 Class<Integer> 类型
        Class<Integer> ci = Integer.TYPE;
        System.out.println("\nClass<Integer> ci = Integer.TYPE → " + ci);
    }
}
