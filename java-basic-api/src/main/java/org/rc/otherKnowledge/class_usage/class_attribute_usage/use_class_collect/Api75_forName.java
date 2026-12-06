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
 * Class 对象 API 第 75 个：forName
 * 分类：I. 资源 / 安全 / 常量描述
 * ============================================================================
 *
 * 【方法签名】
 *     public static Class<?> forName(String name) throws ClassNotFoundException
 *     public static Class<?> forName(String name, boolean initialize, ClassLoader loader) throws ClassNotFoundException
 *     public static Class<?> forName(Module module, String name)
 *
 * 【作用】
 *   按全限定名在运行时加载类，返回对应 Class 对象。三个重载分别控制：是否初始化、用哪个加载器、在哪个模块中查找。
 *
 * 【返回值 / 语义】
 *   加载成功返回 Class；找不到抛 ClassNotFoundException（第三个重载抛 LinkageError 等）。
 *
 * 【典型场景】
 *   JDBC 驱动加载、配置文件驱动的插件工厂、按字符串反射创建对象。
 *
 * 【注意事项】
 *   单参数版本 initialize=true，会执行 static 块；参数用二进制名（内部类写 $）；数组可写 [Ljava.lang.String; 形式。
 *
 * 【演示文件】
 *     Api75_forName.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api75_forName {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 75：forName ==========");
        Class<?> c1 = Class.forName("java.lang.String");
        Class<?> c2 = Class.forName("java.util.ArrayList", false, Api75_forName.class.getClassLoader());
        Class<?> c3 = Class.forName(String.class.getModule(), "java.lang.String");
        System.out.println("forName(String)        → " + c1);
        System.out.println("forName(name,false,loader) → " + c2);
        System.out.println("forName(Module,name)   → " + c3);
        System.out.println("三者是同一个 Class 对象 → " + (c1 == c3));
        try { Class.forName("no.such.Type"); }
        catch (ClassNotFoundException e) { System.out.println("类不存在 → " + e.getClass().getSimpleName()); }
    }
}
