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
 * Class 对象 API 第 17 个：arrayType
 * 分类：C. 继承 / 泛型 / 数组类型
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?> arrayType()
 *
 * 【作用】
 *   返回“以当前类型为元素”的数组类型 Class，是 getComponentType() 的逆操作（JDK 12 加入）。
 *
 * 【返回值 / 语义】
 *   String.class.arrayType() 等价于 String[].class；int.class.arrayType() 等价于 int[].class。
 *
 * 【典型场景】
 *   动态构造数组类型描述符、类型系统工具类中做数组包装。
 *
 * 【注意事项】
 *   JDK 12+ 才有；返回的是已有的 Class 对象，比较时用 == 即为 true。
 *
 * 【演示文件】
 *     Api17_arrayType.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api17_arrayType {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 17：arrayType ==========");
        System.out.println("String.class.arrayType() → " + String.class.arrayType());
        System.out.println("int.class.arrayType()    → " + int.class.arrayType());
        System.out.println("int[][].class.arrayType()→ " + int[][].class.arrayType());
        System.out.println("与 String[].class 是同一对象 → " + (String.class.arrayType() == String[].class));
    }
}
