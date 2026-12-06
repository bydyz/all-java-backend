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
 * Class 对象 API 第 51 个：getDeclaredAnnotation
 * 分类：F. 注解相关
 * ============================================================================
 *
 * 【方法签名】
 *     public <A extends Annotation> A getDeclaredAnnotation(Class<A> annotationClass)
 *
 * 【作用】
 *   只返回本类上直接声明的指定注解，不查找父类（即使注解带 @Inherited）。
 *
 * 【返回值 / 语义】
 *   找到返回注解实例，否则返回 null。
 *
 * 【典型场景】
 *   精确判断“本类自己有没有写这个注解”，避免继承带来的干扰。
 *
 * 【注意事项】
 *   JDK 8 加入；与 getAnnotation() 的唯一区别是对继承注解的处理。
 *
 * 【演示文件】
 *     Api51_getDeclaredAnnotation.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api51_getDeclaredAnnotation {

    // ===== 本示例专用的辅助类型 =====
    /** 被 @Deprecated 标注的类，用于演示反射读取注解 */
    @Deprecated
    static class Annotated {
        @Deprecated public void oldMethod() {}
    }
    /** 未标注任何注解的对照类 */
    static class Plain {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 51：getDeclaredAnnotation ==========");
        Deprecated d = Annotated.class.getDeclaredAnnotation(Deprecated.class);
        System.out.println("Annotated 直接声明的 @Deprecated → " + d);
        System.out.println("Plain → " + Plain.class.getDeclaredAnnotation(Deprecated.class));
        System.out.println("与 getAnnotation 结果一致 → "
                + (Annotated.class.getDeclaredAnnotation(Deprecated.class) == Annotated.class.getAnnotation(Deprecated.class)));
        System.out.println("若注解标注在父类，本方法不会返回它");
    }
}
