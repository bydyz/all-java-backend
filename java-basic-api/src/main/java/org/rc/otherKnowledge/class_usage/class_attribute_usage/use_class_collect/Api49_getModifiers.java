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
 * Class 对象 API 第 49 个：getModifiers
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public int getModifiers()
 *
 * 【作用】
 *   返回类声明的修饰符编码（int 位掩码），用 java.lang.reflect.Modifier 解码。
 *
 * 【返回值 / 语义】
 *   public class → 含 PUBLIC 位；接口 → 含 INTERFACE|ABSTRACT 位；内部类可能含 STATIC 位。
 *
 * 【典型场景】
 *   框架判断类是否 public/abstract/final、生成源码时还原声明。
 *
 * 【注意事项】
 *   返回的是位掩码，不能直接当布尔用；用 Modifier.isXxx(int) 或 Modifier.toString(int) 解析。
 *
 * 【演示文件】
 *     Api49_getModifiers.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api49_getModifiers {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 49：getModifiers ==========");
        System.out.println("String.class  → " + Modifier.toString(String.class.getModifiers()));
        System.out.println("List.class    → " + Modifier.toString(List.class.getModifiers()));
        System.out.println("Map.Entry     → " + Modifier.toString(Map.Entry.class.getModifiers()));
        System.out.println("int.class     → " + Modifier.toString(int.class.getModifiers()));
        System.out.println("String 是 final 吗 → " + Modifier.isFinal(String.class.getModifiers()));
        System.out.println("Object 是 abstract 吗 → " + Modifier.isAbstract(Object.class.getModifiers()));
    }
}
