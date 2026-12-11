package org.rc.otherKnowledge.Record_usage.api_collect;

import java.lang.annotation.*;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.RecordComponent;

/**
 * ============================================================================
 * Record 知识点 14：组件注解的传播（总述仅在速查表提了一句，此处补全）
 * ============================================================================
 *
 * 【@Target(ElementType.RECORD_COMPONENT)】
 *   专门作用于 record 组件的注解目标类型（Java 16+）。
 *
 * 【传播规则】
 *   标注在组件上的注解，会按 @Target 中声明的目标，自动传播到：
 *     - 对应的 private final 字段      (FIELD)
 *     - 对应的访问器方法               (METHOD)
 *     - 规范构造器对应参数             (PARAMETER)
 *   前提是注解的 @Target 包含这些目标类型。
 *
 * 【演示文件】
 *     Record14_ComponentAnnotation.java —— 直接运行 main
 */
public class Record14_ComponentAnnotation {

    @Target({ElementType.RECORD_COMPONENT, ElementType.FIELD,
             ElementType.METHOD, ElementType.PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    @interface Label {
        String value();
    }

    record User(@Label("用户名") String name, int age) {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Record 14：组件注解传播 ==========");
        RecordComponent rc = User.class.getRecordComponents()[0];

        // 1. 注解本身（AnnotatedElement）
        AnnotatedElement ae = rc;
        System.out.println("组件上 @Label = " + ae.getAnnotation(Label.class).value());

        // 2. 传播到字段
        Field field = User.class.getDeclaredField("name");
        System.out.println("字段上 @Label = "
                + (field.getAnnotation(Label.class) != null
                   ? field.getAnnotation(Label.class).value() : "无"));

        // 3. 传播到访问器方法
        Method accessor = User.class.getMethod("name");
        System.out.println("访问器上 @Label = "
                + (accessor.getAnnotation(Label.class) != null
                   ? accessor.getAnnotation(Label.class).value() : "无"));

        // ========== Record 14：组件注解传播 ==========
        // 组件上 @Label = 用户名
        // 字段上 @Label = 用户名
        // 访问器上 @Label = 用户名
    }
}
