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
 * Class 对象 API 第 30 个：isLocalClass
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isLocalClass()
 *
 * 【作用】
 *   判断当前 Class 是否是局部类：在方法或构造器内部声明的类。
 *
 * 【返回值 / 语义】
 *   方法内声明的 class Local {} → true；成员内部类 → false。
 *
 * 【典型场景】
 *   分析类的声明位置、反射工具过滤局部类。
 *
 * 【注意事项】
 *   局部类没有规范名（getCanonicalName() 为 null），getDeclaringClass() 也返回 null，但 getEnclosingClass()
 *   有值。
 *
 * 【演示文件】
 *     Api30_isLocalClass.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api30_isLocalClass {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 30：isLocalClass ==========");
        class LocalInMain {}
        System.out.println("main 中的局部类 → " + LocalInMain.class.isLocalClass());
        System.out.println("局部类简单名    → " + LocalInMain.class.getSimpleName());
        System.out.println("局部类规范名    → " + LocalInMain.class.getCanonicalName());
        System.out.println("成员类 Map.Entry → " + Map.Entry.class.isLocalClass());
        System.out.println("局部类的 getDeclaringClass() → " + LocalInMain.class.getDeclaringClass());
    }
}
