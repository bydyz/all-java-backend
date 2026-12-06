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
 * Class 对象 API 第 54 个：getAnnotationsByType
 * 分类：F. 注解相关
 * ============================================================================
 *
 * 【方法签名】
 *     public <A extends Annotation> A[] getAnnotationsByType(Class<A> annotationClass)
 *
 * 【作用】
 *   按类型取注解数组，专门用于处理“可重复注解”：会把容器注解展开成多个实例。
 *
 * 【返回值 / 语义】
 *   @Tag("a") @Tag("b") 的类调用 getAnnotationsByType(Tag.class) 返回两个 Tag。
 *
 * 【典型场景】
 *   读取可重复注解（如多数据源、多路由规则配置）。
 *
 * 【注意事项】
 *   JDK 8 加入；普通注解也能用，此时等价于 getAnnotation() 后放入数组；没有则返回空数组。
 *
 * 【演示文件】
 *     Api54_getAnnotationsByType.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api54_getAnnotationsByType {

    // ===== 本示例专用的辅助类型 =====
    /** 可重复注解：同一个类上可以写多次 @Tag */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @Repeatable(Tags.class)
    @interface Tag { String value(); }
    /** 可重复注解的容器 */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @interface Tags { Tag[] value(); }
    /** 标注了两个 @Tag 的类 */
    @Tag("first") @Tag("second")
    static class Tagged {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 54：getAnnotationsByType ==========");
        Tag[] tags = Tagged.class.getAnnotationsByType(Tag.class);
        System.out.println("展开后的 @Tag 数量 → " + tags.length);
        for (Tag t : tags) { System.out.println("  value=" + t.value()); }
        System.out.println("底层容器 @Tags → " + Tagged.class.getAnnotation(Tags.class));
    }
}
