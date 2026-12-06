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
 * Class 对象 API 第 09 个：getPackage
 * 分类：B. 类加载器 / 模块 / 包
 * ============================================================================
 *
 * 【方法签名】
 *     public Package getPackage()
 *
 * 【作用】
 *   返回该类所属的 Package 对象（含包名、规范标题、版本等元数据）。
 *
 * 【返回值 / 语义】
 *   java.lang.String 返回 package java.lang；基本类型、void、数组返回 null。
 *
 * 【典型场景】
 *   读取包级元信息（标题、版本、供应商）、按包做分类统计。
 *
 * 【注意事项】
 *   新代码若只要包名字符串，优先用 getPackageName()；getPackage() 在模块化场景下信息有限。
 *
 * 【演示文件】
 *     Api09_getPackage.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api09_getPackage {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 09：getPackage ==========");
        Package p = String.class.getPackage();
        System.out.println("String.class.getPackage() → " + p);
        System.out.println("getName()                 → " + (p == null ? "null" : p.getName()));
        System.out.println("int.class.getPackage()    → " + int.class.getPackage());
        System.out.println("String[].class.getPackage()→ " + String[].class.getPackage());
    }
}
