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
 * Class 对象 API 第 52 个：getAnnotations
 * 分类：F. 注解相关
 * ============================================================================
 *
 * 【方法签名】
 *     public Annotation[] getAnnotations()
 *
 * 【作用】
 *   返回本类上的全部注解，包括从父类继承来的 @Inherited 注解。
 *
 * 【返回值 / 语义】
 *   返回 Annotation[]；没有注解返回长度为 0 的数组（不是 null）。
 *
 * 【典型场景】
 *   打印类的完整注解清单、通用注解扫描器。
 *
 * 【注意事项】
 *   只含 RUNTIME 可见注解；包含继承来的注解；源级别/Class 级别保留的注解看不到。
 *
 * 【演示文件】
 *     Api52_getAnnotations.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api52_getAnnotations {

    // ===== 本示例专用的辅助类型 =====
    /** 被 @Deprecated 标注的类，用于演示反射读取注解 */
    @Deprecated
    static class Annotated {
        @Deprecated public void oldMethod() {}
    }
    /** 未标注任何注解的对照类 */
    static class Plain {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 52：getAnnotations ==========");
        System.out.println("Annotated 的注解 → " + Arrays.toString(Annotated.class.getAnnotations()));
        System.out.println("Plain 的注解     → " + Arrays.toString(Plain.class.getAnnotations()));
        System.out.println("String 的注解    → " + Arrays.toString(String.class.getAnnotations()));
        System.out.println("注意：只会返回 RUNTIME 保留的注解");
    }
}
