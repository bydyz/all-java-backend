package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * ============================================================================
 * 获取 Class 对象的方式九：通过反射 API 间接获取（扩展方式）
 * ============================================================================
 *
 * 【说明】
 *     严格来说这不是一种“独立”的获取方式，而是基于已经拿到的 Class 对象，
 *     通过反射 API 再获取关联的另一个 Class 对象。但在实际开发中非常常见，
 *     所以单列出来作为补充。
 *
 * 【常用 API】
 *     clazz.getSuperclass()        → 父类的 Class
 *     clazz.getInterfaces()        → 直接接口的 Class 数组
 *     clazz.getComponentType()     → 数组元素类型的 Class（非数组返回 null）
 *     clazz.getDeclaringClass()    → 声明该成员的类（Method/Field/Constructor）
 *     field.getType()              → 字段类型的 Class
 *     method.getReturnType()       → 方法返回类型的 Class
 *     method.getParameterTypes()   → 方法参数类型的 Class 数组
 *     method.getExceptionTypes()   → 方法声明异常类型的 Class 数组
 *     clazz.getEnclosingClass()    → 内部类所在的外部类 Class
 *
 * 【特点】
 *     1. 都是从已有 Class / 反射成员对象派生，不需要字符串或额外加载。
 *     2. 属于被动引用，不会额外触发目标类的初始化。
 *     3. 是框架分析类结构（Bean 属性、方法签名、泛型擦除后类型）的基础。
 *
 * 【适用场景】
 *     - 递归扫描类继承树、分析字段与方法签名。
 *     - 实现通用工具类（如对象拷贝、JSON 映射、依赖注入）。
 */
public class Way9_IndirectFromReflection {

    /** 演示用父类 */
    static class Parent {
        protected String parentField;
    }

    /** 演示用子类 */
    static class Child extends Parent implements Runnable {
        int age;
        String name;

        public String greet(String who) {
            return "hello " + who;
        }

        @Override
        public void run() {
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("===== 方式九：通过反射 API 间接获取 Class =====\n");

        Class<Child> childClass = Child.class;

        // ① 父类与接口
        System.out.println("getSuperclass()  → " + childClass.getSuperclass());
        System.out.print("getInterfaces()  → ");
        for (Class<?> i : childClass.getInterfaces()) {
            System.out.print(i + " ");
        }

        // ② 数组元素类型
        System.out.println("\n\nString[].class.getComponentType() → " + String[].class.getComponentType());
        System.out.println("int.class.getComponentType()      → " + int.class.getComponentType()); // 非数组返回 null

        // ③ 字段类型
        Field ageField = childClass.getDeclaredField("age");
        System.out.println("\nField age.getType()     → " + ageField.getType());
        System.out.println("Field age.getDeclaringClass() → " + ageField.getDeclaringClass());

        // ④ 方法返回类型与参数类型
        Method greet = childClass.getMethod("greet", String.class);
        System.out.println("\nMethod greet.getReturnType() → " + greet.getReturnType());
        for (Class<?> p : greet.getParameterTypes()) {
            System.out.println("Method greet 参数类型 → " + p);
        }

        // ⑤ 构造器所属类
        Constructor<Child> ctor = childClass.getDeclaredConstructor();
        System.out.println("\nConstructor.getDeclaringClass() → " + ctor.getDeclaringClass());

        // ⑥ 内部类的外部类
        System.out.println("Child.class.getEnclosingClass() → " + Child.class.getEnclosingClass());
    }
}
