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
 * Class 对象 API 第 05 个：toString
 * 分类：A. 名称与字符串表示
 * ============================================================================
 *
 * 【方法签名】
 *     public String toString()
 *
 * 【作用】
 *   Class 重写了 Object.toString()，用 "class " 或 "interface " 加二进制名描述自身；数组和基本类型则用特殊写法。
 *
 * 【返回值 / 语义】
 *   返回便于调试的字符串，例如 "class java.lang.String"、"interface java.util.Map"、"int"。
 *
 * 【典型场景】
 *   打印日志、IDE 调试器展示、拼接错误信息。
 *
 * 【注意事项】
 *   这是调试显示用的字符串，不是可解析的 API；需要精确名字请用 getName()。
 *
 * 【演示文件】
 *     Api05_toString.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api05_toString {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 05：toString ==========");
        System.out.println("String.class     → " + String.class.toString());
        System.out.println("List.class       → " + List.class.toString());
        System.out.println("int.class        → " + int.class.toString());
        System.out.println("void.class       → " + void.class.toString());
        System.out.println("String[].class   → " + String[].class.toString());
        System.out.println("Map.Entry.class  → " + Map.Entry.class.toString());
    }
}
