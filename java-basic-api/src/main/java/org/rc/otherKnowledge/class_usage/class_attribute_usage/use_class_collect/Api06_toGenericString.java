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
 * Class 对象 API 第 06 个：toGenericString
 * 分类：A. 名称与字符串表示
 * ============================================================================
 *
 * 【方法签名】
 *     public String toGenericString()
 *
 * 【作用】
 *   返回包含修饰符、类型参数和泛型信息的完整声明式字符串，比 toString() 信息更全。
 *
 * 【返回值 / 语义】
 *   例如 List 会显示 public abstract interface java.util.List<E>；非泛型类与 toString() 接近。
 *
 * 【典型场景】
 *   反射调试、生成 API 文档、查看类型参数及边界。
 *
 * 【注意事项】
 *   输出格式由 JDK 定义，适合人阅读，不建议程序解析；泛型信息只在签名中保留时才可见。
 *
 * 【演示文件】
 *     Api06_toGenericString.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api06_toGenericString {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 06：toGenericString ==========");
        System.out.println("String.class    → " + String.class.toGenericString());
        System.out.println("List.class      → " + List.class.toGenericString());
        System.out.println("Map.Entry.class → " + Map.Entry.class.toGenericString());
        System.out.println("int.class       → " + int.class.toGenericString());
        class Box<T extends Number> {}
        System.out.println("泛型局部类 Box  → " + Box.class.toGenericString());
    }
}
