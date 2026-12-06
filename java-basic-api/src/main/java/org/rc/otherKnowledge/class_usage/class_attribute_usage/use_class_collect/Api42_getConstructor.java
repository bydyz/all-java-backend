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
 * Class 对象 API 第 42 个：getConstructor
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Constructor<T> getConstructor(Class<?>... parameterTypes)
 *
 * 【作用】
 *   按参数类型返回本类的 public 构造器，找不到抛 NoSuchMethodException。
 *
 * 【返回值 / 语义】
 *   String.class.getConstructor(String.class) 对应 new String(String)。
 *
 * 【典型场景】
 *   按配置反射创建对象、框架选择构造器注入。
 *
 * 【注意事项】
 *   只找 public；参数类型要精确匹配；无参构造器传空参数或不传参数均可。
 *
 * 【演示文件】
 *     Api42_getConstructor.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api42_getConstructor {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 42：getConstructor ==========");
        Constructor<String> c1 = String.class.getConstructor();
        Constructor<String> c2 = String.class.getConstructor(String.class);
        System.out.println("无参构造器 → " + c1);
        System.out.println("String 参数构造器 → " + c2);
        System.out.println("反射创建对象 → [" + c2.newInstance("hello") + "]");
        try { String.class.getConstructor(StringBuilder.class); }
        catch (NoSuchMethodException e) { System.out.println("参数不匹配 → " + e.getClass().getSimpleName()); }
    }
}
