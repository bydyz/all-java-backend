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
 * Class 对象 API 第 18 个：componentType
 * 分类：C. 继承 / 泛型 / 数组类型
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?> componentType()
 *
 * 【作用】
 *   Constable/TypeDescriptor 体系中的方法（JDK 12 加入），功能与 getComponentType() 相同：取数组的元素类型。
 *
 * 【返回值 / 语义】
 *   String[].class.componentType() → String；非数组返回 null。
 *
 * 【典型场景】
 *   与 descriptorString()、arrayType() 配套使用，构成 DescribeConstable 类型描述 API。
 *
 * 【注意事项】
 *   JDK 12+ 才有；javap 会看到编译器生成的桥接方法，源码层面直接按 Class<?> 接收即可。
 *
 * 【演示文件】
 *     Api18_componentType.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api18_componentType {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 18：componentType ==========");
        System.out.println("String[].class.componentType() → " + String[].class.componentType());
        System.out.println("int[][].class.componentType()  → " + int[][].class.componentType());
        System.out.println("String.class.componentType()   → " + String.class.componentType());
        System.out.println("对照 getComponentType() → " + String[].class.getComponentType());
        System.out.println("两者是同一 Class 对象 → " + (String[].class.componentType() == String[].class.getComponentType()));
    }
}
