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
 * Class 对象 API 第 32 个：isHidden
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isHidden()
 *
 * 【作用】
 *   判断当前 Class 是否是“隐藏类”：由 Lookup.defineHiddenClass 或 Lambda 表达式运行时生成、不能被其他类按名字引用的类（JDK
 *   15+）。
 *
 * 【返回值 / 语义】
 *   Lambda 表达式的类通常是隐藏类 → true；普通类 → false。
 *
 * 【典型场景】
 *   反射扫描过滤 VM 生成的类、理解 Lambda 与字节码增强框架的运行时产物。
 *
 * 【注意事项】
 *   JDK 15+ 才有；隐藏类无法通过 Class.forName 找到，getName() 中含 /0x... 后缀。
 *
 * 【演示文件】
 *     Api32_isHidden.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api32_isHidden {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 32：isHidden ==========");
        Supplier<String> lambda = () -> "lambda";
        System.out.println("Lambda 类 → " + lambda.getClass().getName());
        System.out.println("isHidden() → " + lambda.getClass().isHidden());
        System.out.println("本示例类 → " + Api32_isHidden.class.isHidden());
        System.out.println("String   → " + String.class.isHidden());
    }
}
