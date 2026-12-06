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
 * Class 对象 API 第 66 个：getAnnotatedInterfaces
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public AnnotatedType[] getAnnotatedInterfaces()
 *
 * 【作用】
 *   返回带类型注解的直接接口数组，对应 implements/extends 接口子句上的类型注解。
 *
 * 【返回值 / 语义】
 *   返回 AnnotatedType[]；未实现接口返回空数组。
 *
 * 【典型场景】
 *   读取接口上的 RUNTIME 类型注解、类型注解驱动的校验框架。
 *
 * 【注意事项】
 *   JDK 8 加入；注解需 TYPE_USE 目标且 RUNTIME 保留；只含直接接口。
 *
 * 【演示文件】
 *     Api66_getAnnotatedInterfaces.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api66_getAnnotatedInterfaces {

    // ===== 本示例专用的辅助类型 =====
    @Target({ElementType.TYPE, ElementType.TYPE_USE}) @Retention(RetentionPolicy.RUNTIME)
    @interface TypeMark {}
    interface Marker {}
    @TypeMark static class Impl implements @TypeMark Marker {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 66：getAnnotatedInterfaces ==========");
        AnnotatedType[] ats = Impl.class.getAnnotatedInterfaces();
        System.out.println("Impl 的直接接口数量 → " + ats.length);
        System.out.println("接口类型 → " + ats[0].getType());
        System.out.println("接口上的类型注解 → " + Arrays.toString(ats[0].getAnnotations()));
        System.out.println("String 的接口 → " + Arrays.toString(String.class.getAnnotatedInterfaces()));
    }
}
