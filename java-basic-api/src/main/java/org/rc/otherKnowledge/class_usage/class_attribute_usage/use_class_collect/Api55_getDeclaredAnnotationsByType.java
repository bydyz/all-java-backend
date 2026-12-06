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
 * Class 对象 API 第 55 个：getDeclaredAnnotationsByType
 * 分类：F. 注解相关
 * ============================================================================
 *
 * 【方法签名】
 *     public <A extends Annotation> A[] getDeclaredAnnotationsByType(Class<A> annotationClass)
 *
 * 【作用】
 *   与 getAnnotationsByType() 类似，但只考虑本类直接声明的注解（含可重复注解展开），不查父类。
 *
 * 【返回值 / 语义】
 *   返回指定类型的注解数组，没有返回空数组。
 *
 * 【典型场景】
 *   精确读取本类上写的可重复注解配置。
 *
 * 【注意事项】
 *   JDK 8 加入；与 getAnnotationsByType() 的区别仅在是否考虑继承注解。
 *
 * 【演示文件】
 *     Api55_getDeclaredAnnotationsByType.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api55_getDeclaredAnnotationsByType {

    // ===== 本示例专用的辅助类型 =====
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.TYPE) @Repeatable(Tags.class)
    @interface Tag { String value(); }
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.TYPE)
    @interface Tags { Tag[] value(); }
    @Tag("first") @Tag("second") static class Tagged {}
    static class Plain {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 55：getDeclaredAnnotationsByType ==========");
        Tag[] tags = Tagged.class.getDeclaredAnnotationsByType(Tag.class);
        System.out.println("本类声明的 @Tag 数量 → " + tags.length);
        for (Tag t : tags) { System.out.println("  value=" + t.value()); }
        System.out.println("普通类 → " + Arrays.toString(Plain.class.getDeclaredAnnotationsByType(Tag.class)));
    }
}
