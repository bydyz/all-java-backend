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
 * Class 对象 API 第 24 个：isAnnotation
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isAnnotation()
 *
 * 【作用】
 *   判断当前 Class 是否表示注解类型（@interface）。
 *
 * 【返回值 / 语义】
 *   Deprecated.class → true；String.class → false。
 *
 * 【典型场景】
 *   扫描类路径区分注解与普通接口、注解处理器基础判断。
 *
 * 【注意事项】
 *   注解类型在 JVM 中仍是接口，但 isInterface() 对它返回 false，需用本方法判断。
 *
 * 【演示文件】
 *     Api24_isAnnotation.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api24_isAnnotation {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 24：isAnnotation ==========");
        System.out.println("Deprecated.class        → " + Deprecated.class.isAnnotation());
        System.out.println("Override.class          → " + Override.class.isAnnotation());
        System.out.println("String.class            → " + String.class.isAnnotation());
        System.out.println("Deprecated.isInterface  → " + Deprecated.class.isInterface());
    }
}
