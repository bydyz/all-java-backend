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
 * Class 对象 API 第 03 个：getCanonicalName
 * 分类：A. 名称与字符串表示
 * ============================================================================
 *
 * 【方法签名】
 *     public String getCanonicalName()
 *
 * 【作用】
 *   返回“规范名”：Java 源码中可书写的全限定名，嵌套类用点号分隔，数组用 [] 写法。
 *
 * 【返回值 / 语义】
 *   String：返回 "java.lang.String"；Map.Entry：返回 "java.util.Map.Entry"；局部类/匿名类/无规范名的数组返回 null。
 *
 * 【典型场景】
 *   需要把 Class 转回源码可编译的名字时（例如代码生成器、文档生成）；与 getName() 做对比展示。
 *
 * 【注意事项】
 *   规范名可能为 null，务必判空；JVM 二进制名（getName）与规范名（getCanonicalName）对嵌套类和数组的表现不同。
 *
 * 【演示文件】
 *     Api03_getCanonicalName.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api03_getCanonicalName {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 03：getCanonicalName ==========");
        System.out.println("String          → " + String.class.getCanonicalName());
        System.out.println("Map.Entry       → " + Map.Entry.class.getCanonicalName());
        System.out.println("String[]        → " + String[].class.getCanonicalName());
        System.out.println("int[][]         → " + int[][].class.getCanonicalName());
        System.out.println("int             → " + int.class.getCanonicalName());

        class LocalClass {}
        Runnable anonymous = new Runnable() { public void run() {} };
        System.out.println("局部类 → " + LocalClass.class.getCanonicalName());
        System.out.println("匿名类 → " + anonymous.getClass().getCanonicalName());
    }
}
