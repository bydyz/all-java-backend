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
 * Class 对象 API 第 23 个：isPrimitive
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isPrimitive()
 *
 * 【作用】
 *   判断当前 Class 是否表示基本类型（8 种基本类型 + void）。
 *
 * 【返回值 / 语义】
 *   int.class → true；void.class → true；Integer.class → false；int[].class → false。
 *
 * 【典型场景】
 *   区分基本类型与包装类、处理 ORM/JSON 框架的类型映射、避免对基本类型调用 newInstance()。
 *
 * 【注意事项】
 *   void.class 也被认为是基本类型；数组不是基本类型；包装类 Integer 不是基本类型。
 *
 * 【演示文件】
 *     Api23_isPrimitive.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api23_isPrimitive {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 23：isPrimitive ==========");
        System.out.println("int.class       → " + int.class.isPrimitive());
        System.out.println("void.class      → " + void.class.isPrimitive());
        System.out.println("boolean.class   → " + boolean.class.isPrimitive());
        System.out.println("Integer.class   → " + Integer.class.isPrimitive());
        System.out.println("int[].class     → " + int[].class.isPrimitive());
    }
}
