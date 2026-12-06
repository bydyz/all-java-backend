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
 * Class 对象 API 第 63 个：isNestmateOf
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isNestmateOf(Class<?> c)
 *
 * 【作用】
 *   判断两个类是否属于同一个 nest（可互相访问彼此 private 成员）。
 *
 * 【返回值 / 语义】
 *   Map.Entry.class.isNestmateOf(Map.class) → true；String 与 Map → false。
 *
 * 【典型场景】
 *   反射/字节码框架判断 private 访问是否合法。
 *
 * 【注意事项】
 *   JDK 11+ 才有；同一个类与自身比较返回 true。
 *
 * 【演示文件】
 *     Api63_isNestmateOf.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api63_isNestmateOf {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 63：isNestmateOf ==========");
        System.out.println("Map.Entry 与 Map 是 nestmate → " + Map.Entry.class.isNestmateOf(Map.class));
        System.out.println("Map 与自身                  → " + Map.class.isNestmateOf(Map.class));
        System.out.println("String 与 Map               → " + String.class.isNestmateOf(Map.class));
    }
}
