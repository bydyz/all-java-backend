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
 * Class 对象 API 第 16 个：getComponentType
 * 分类：C. 继承 / 泛型 / 数组类型
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?> getComponentType()
 *
 * 【作用】
 *   若 Class 表示数组，返回数组元素类型；否则返回 null。
 *
 * 【返回值 / 语义】
 *   String[] → String；int[][] → int[]；非数组类 → null。
 *
 * 【典型场景】
 *   反射创建数组（java.lang.reflect.Array.newInstance）、递归解析多维数组元素类型。
 *
 * 【注意事项】
 *   只拆一层：int[][] 的组件类型是 int[] 而不是 int；非数组务必判空。
 *
 * 【演示文件】
 *     Api16_getComponentType.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api16_getComponentType {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 16：getComponentType ==========");
        System.out.println("String[].class  → " + String[].class.getComponentType());
        System.out.println("int[][].class   → " + int[][].class.getComponentType());
        System.out.println("int[][][].class → " + int[][][].class.getComponentType());
        System.out.println("String.class    → " + String.class.getComponentType());
        Class<?> ct = int[][].class.getComponentType();
        System.out.println("再拆一层 → " + ct.getComponentType());
    }
}
