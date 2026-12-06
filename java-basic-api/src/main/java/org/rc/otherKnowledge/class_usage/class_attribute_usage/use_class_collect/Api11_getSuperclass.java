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
 * Class 对象 API 第 11 个：getSuperclass
 * 分类：C. 继承 / 泛型 / 数组类型
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<? super T> getSuperclass()
 *
 * 【作用】
 *   返回直接父类的 Class 对象；接口、Object、基本类型返回 null。
 *
 * 【返回值 / 语义】
 *   Integer → Number；int[] → Object；Object → null。
 *
 * 【典型场景】
 *   遍历继承链、判断某个类是否间接继承某父类、框架解析层级结构。
 *
 * 【注意事项】
 *   接口没有父类（父接口要用 getInterfaces()）；数组类的父类固定是 Object；基本类型返回 null。
 *
 * 【演示文件】
 *     Api11_getSuperclass.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api11_getSuperclass {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 11：getSuperclass ==========");
        System.out.println("Integer.class     → " + Integer.class.getSuperclass());
        System.out.println("Object.class      → " + Object.class.getSuperclass());
        System.out.println("List.class(接口)  → " + List.class.getSuperclass());
        System.out.println("int.class         → " + int.class.getSuperclass());
        System.out.println("int[].class       → " + int[].class.getSuperclass());
        Class<?> c = Integer.class;
        while (c != null) { System.out.print(c.getSimpleName() + (c.getSuperclass()==null?"": " < ")); c = c.getSuperclass(); }
        System.out.println();
    }
}
