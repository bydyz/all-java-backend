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
 * Class 对象 API 第 77 个：describeConstable
 * 分类：I. 资源 / 安全 / 常量描述
 * ============================================================================
 *
 * 【方法签名】
 *     public Optional<ClassDesc> describeConstable()
 *
 * 【作用】
 *   返回该 Class 的 ConstantDesc 描述（JDK 12 加入的 Constable 接口方法），用于 class-file API 常量池。
 *
 * 【返回值 / 语义】
 *   返回 Optional<ClassDesc>；正常类有值，隐藏类等特殊情况可能为空。
 *
 * 【典型场景】
 *   与 java.lang.classfile / ConstantDesc 体系对接、生成常量池条目。
 *
 * 【注意事项】
 *   JDK 12+ 才有；返回 Optional，需要判空；ClassDesc.descriptorString() 可再取描述符。
 *
 * 【演示文件】
 *     Api77_describeConstable.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api77_describeConstable {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 77：describeConstable ==========");
        Optional<ClassDesc> d1 = String.class.describeConstable();
        System.out.println("String → " + d1);
        d1.ifPresent(d -> System.out.println("  描述符 → " + d.descriptorString()));
        System.out.println("int[]  → " + int[].class.describeConstable());
        System.out.println("void   → " + void.class.describeConstable());
    }
}
