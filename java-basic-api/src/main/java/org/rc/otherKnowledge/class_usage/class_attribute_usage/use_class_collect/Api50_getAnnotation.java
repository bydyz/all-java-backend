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
 * Class 对象 API 第 50 个：getAnnotation
 * 分类：F. 注解相关
 * ============================================================================
 *
 * 【方法签名】
 *     public <A extends Annotation> A getAnnotation(Class<A> annotationClass)
 *
 * 【作用】
 *   返回本类上指定类型的注解对象；若该注解具有 @Inherited 且父类上有，也会被返回。
 *
 * 【返回值 / 语义】
 *   找到返回注解实例（可继续读属性），找不到返回 null。
 *
 * 【典型场景】
 *   读取框架配置注解、判断类是否被标记、注解驱动的组件注册。
 *
 * 【注意事项】
 *   注解必须是 RUNTIME 保留（@Retention(RetentionPolicy.RUNTIME)）才能在运行时读到；返回值可能为 null，务必判空。
 *
 * 【演示文件】
 *     Api50_getAnnotation.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api50_getAnnotation {

    // ===== 本示例专用的辅助类型 =====
    /** 被 @Deprecated 标注的类，用于演示反射读取注解 */
    @Deprecated
    static class Annotated {
        @Deprecated public void oldMethod() {}
    }
    /** 未标注任何注解的对照类 */
    static class Plain {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 50：getAnnotation ==========");
        Deprecated d = Annotated.class.getAnnotation(Deprecated.class);
        System.out.println("Annotated 上的 @Deprecated → " + d);
        System.out.println("since 属性 → " + (d == null ? "无" : d.since()));
        System.out.println("Plain 无注解 → " + Plain.class.getAnnotation(Deprecated.class));
        System.out.println("getAnnotation 会沿 @Inherited 注解向父类查找");
    }
}
