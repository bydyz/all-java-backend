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
 * Class 对象 API 第 20 个：isAssignableFrom
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isAssignableFrom(Class<?> cls)
 *
 * 【作用】
 *   判断当前类型是否可以接收 cls 类型的实例，即“当前类型 ← cls”的赋值是否合法。
 *
 * 【返回值 / 语义】
 *   Number.class.isAssignableFrom(Integer.class) → true；反之 false。
 *
 * 【典型场景】
 *   泛型容器赋值检查、插件类型兼容性校验、反射调用前参数类型预检。
 *
 * 【注意事项】
 *   方向极易写反：A.isAssignableFrom(B) 表示 B 的对象能赋给 A
 *   类型的变量；基本类型不做自动装箱，int.class.isAssignableFrom(Integer.class) 为 false。
 *
 * 【演示文件】
 *     Api20_isAssignableFrom.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api20_isAssignableFrom {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 20：isAssignableFrom ==========");
        System.out.println("Number ← Integer   → " + Number.class.isAssignableFrom(Integer.class));
        System.out.println("Integer ← Number   → " + Integer.class.isAssignableFrom(Number.class));
        System.out.println("Object ← String[]  → " + Object.class.isAssignableFrom(String[].class));
        System.out.println("List ← ArrayList   → " + List.class.isAssignableFrom(ArrayList.class));
        System.out.println("int ← Integer      → " + int.class.isAssignableFrom(Integer.class));
    }
}
