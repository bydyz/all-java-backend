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
 * Class 对象 API 第 10 个：getPackageName
 * 分类：B. 类加载器 / 模块 / 包
 * ============================================================================
 *
 * 【方法签名】
 *     public String getPackageName()
 *
 * 【作用】
 *   返回包名的字符串形式（JDK 9 加入），不依赖 Package 对象。
 *
 * 【返回值 / 语义】
 *   String → "java.lang"；嵌套类取外部类的包；基本类型和 void → "java.lang"；数组取元素类型的包。
 *
 * 【典型场景】
 *   日志分类、按包过滤类、替代 Class.getPackage().getName()。
 *
 * 【注意事项】
 *   JDK 9+ 才有；不要误以为数组类没有包名——数组会返回其元素类型的包名。
 *
 * 【演示文件】
 *     Api10_getPackageName.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api10_getPackageName {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 10：getPackageName ==========");
        System.out.println("String.class      → " + String.class.getPackageName());
        System.out.println("Map.Entry.class   → " + Map.Entry.class.getPackageName());
        System.out.println("String[].class    → " + String[].class.getPackageName());
        System.out.println("int.class         → " + int.class.getPackageName());
        System.out.println("void.class        → " + void.class.getPackageName());
    }
}
