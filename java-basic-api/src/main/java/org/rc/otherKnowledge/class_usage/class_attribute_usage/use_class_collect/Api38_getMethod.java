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
 * Class 对象 API 第 38 个：getMethod
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Method getMethod(String name, Class<?>... parameterTypes)
 *
 * 【作用】
 *   按方法名 + 参数类型查找 public 方法（含继承方法），找不到抛 NoSuchMethodException。
 *
 * 【返回值 / 语义】
 *   String.class.getMethod("length")；String.class.getMethod("wait") 来自 Object。
 *
 * 【典型场景】
 *   反射调用前的定位、按字符串配置调用方法、框架方法路由。
 *
 * 【注意事项】
 *   参数类型必须精确匹配（不会做自动装箱/类型转换）；重载方法靠参数类型区分；私有方法请改用 getDeclaredMethod()。
 *
 * 【演示文件】
 *     Api38_getMethod.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api38_getMethod {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 38：getMethod ==========");
        Method length = String.class.getMethod("length");
        System.out.println("String.length() → " + length + "，返回类型 → " + length.getReturnType());
        Method wait = String.class.getMethod("wait");
        System.out.println("String.wait()（继承自 Object）→ " + wait.getDeclaringClass());
        try { String.class.getMethod("length", int.class); }
        catch (NoSuchMethodException e) { System.out.println("参数不匹配 → " + e.getClass().getSimpleName()); }
    }
}
