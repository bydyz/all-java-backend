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
 * Class 对象 API 第 53 个：getDeclaredAnnotations
 * 分类：F. 注解相关
 * ============================================================================
 *
 * 【方法签名】
 *     public Annotation[] getDeclaredAnnotations()
 *
 * 【作用】
 *   返回本类上直接声明的全部注解，不含继承注解。
 *
 * 【返回值 / 语义】
 *   返回 Annotation[]；无注解返回空数组。
 *
 * 【典型场景】
 *   精确扫描本类声明、注解处理器的基础入口。
 *
 * 【注意事项】
 *   含 RUNTIME 保留的私有/默认成员注解吗？类注解只看类本身；JDK 返回的数组可以直接修改但不会影响原 Class。
 *
 * 【演示文件】
 *     Api53_getDeclaredAnnotations.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api53_getDeclaredAnnotations {

    // ===== 本示例专用的辅助类型 =====
    /** 被 @Deprecated 标注的类，用于演示反射读取注解 */
    @Deprecated
    static class Annotated {
        @Deprecated public void oldMethod() {}
    }
    /** 未标注任何注解的对照类 */
    static class Plain {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 53：getDeclaredAnnotations ==========");
        System.out.println("Annotated → " + Arrays.toString(Annotated.class.getDeclaredAnnotations()));
        System.out.println("Plain     → " + Arrays.toString(Plain.class.getDeclaredAnnotations()));
        System.out.println("包含继承注解吗？→ 不包含（这是与 getAnnotations 的区别）");
    }
}
