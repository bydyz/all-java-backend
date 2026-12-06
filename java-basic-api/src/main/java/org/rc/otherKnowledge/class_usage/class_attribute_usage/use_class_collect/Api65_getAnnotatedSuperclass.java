package org.rc.otherKnowledge.class_usage.class_attribute_usage.use_class_collect;

import java.io.InputStream;
import java.lang.annotation.*;
import java.lang.constant.ClassDesc;
import java.lang.constant.ConstantDesc;
import java.lang.reflect.*;
import java.net.URL;
import java.security.ProtectionDomain;
import java.util.*;
import java.util.function.Supplier;

/**
 * ============================================================================
 * Class 对象 API 第 65 个：getAnnotatedSuperclass
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public AnnotatedType getAnnotatedSuperclass()
 *
 * 【作用】
 *   返回带类型注解的父类信息；JDK 8 类型注解体系的一部分，可读取 extends 子句上的注解。
 *
 * 【返回值 / 语义】
 *   返回 AnnotatedType，getType() 得到父类 Type，getAnnotations() 得到类型注解。
 *
 * 【典型场景】
 *   类型注解框架（如 Nullness Checker）、生成带注解的源码。
 *
 * 【注意事项】
 *   类型注解必须 RUNTIME 保留且目标是 TYPE_USE；Object 或接口没有父类时返回 null。
 *
 * 【演示文件】
 *     Api65_getAnnotatedSuperclass.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api65_getAnnotatedSuperclass {

    // ===== 本示例专用的辅助类型 =====
    @Target({ElementType.TYPE, ElementType.TYPE_USE}) @Retention(RetentionPolicy.RUNTIME)
    @interface TypeMark {}
    static class Parent {}
    @TypeMark static class Child extends @TypeMark Parent {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 65：getAnnotatedSuperclass ==========");
        AnnotatedType at = Child.class.getAnnotatedSuperclass();
        System.out.println("Child 的带注解父类 → " + at);
        System.out.println("实际 Type → " + at.getType());
        System.out.println("类型注解 → " + Arrays.toString(at.getAnnotations()));
        System.out.println("Object 的父类 → " + Object.class.getAnnotatedSuperclass());
    }
}
