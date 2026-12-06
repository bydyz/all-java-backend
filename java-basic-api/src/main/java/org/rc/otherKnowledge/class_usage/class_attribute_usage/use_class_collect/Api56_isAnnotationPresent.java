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
 * Class 对象 API 第 56 个：isAnnotationPresent
 * 分类：F. 注解相关
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isAnnotationPresent(Class<? extends Annotation> annotationClass)
 *
 * 【作用】
 *   判断本类上是否存在指定类型的注解（等价于 getAnnotation(...) != null）。
 *
 * 【返回值 / 语义】
 *   Annotated.class.isAnnotationPresent(Deprecated.class) → true。
 *
 * 【典型场景】
 *   框架快速分流：有无某注解决定后续处理逻辑。
 *
 * 【注意事项】
 *   只识别 RUNTIME 保留注解；带 @Inherited 的注解在父类上也会返回 true。
 *
 * 【演示文件】
 *     Api56_isAnnotationPresent.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api56_isAnnotationPresent {

    // ===== 本示例专用的辅助类型 =====
    /** 被 @Deprecated 标注的类，用于演示反射读取注解 */
    @Deprecated
    static class Annotated {
        @Deprecated public void oldMethod() {}
    }
    /** 未标注任何注解的对照类 */
    static class Plain {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 56：isAnnotationPresent ==========");
        System.out.println("Annotated 有 @Deprecated 吗 → " + Annotated.class.isAnnotationPresent(Deprecated.class));
        System.out.println("Plain 有 @Deprecated 吗     → " + Plain.class.isAnnotationPresent(Deprecated.class));
        System.out.println("等价于 getAnnotation != null → "
                + (Annotated.class.getAnnotation(Deprecated.class) != null));
    }
}
