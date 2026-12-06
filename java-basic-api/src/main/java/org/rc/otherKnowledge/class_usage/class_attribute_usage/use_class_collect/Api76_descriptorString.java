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
 * Class 对象 API 第 76 个：descriptorString
 * 分类：I. 资源 / 安全 / 常量描述
 * ============================================================================
 *
 * 【方法签名】
 *     public String descriptorString()
 *
 * 【作用】
 *   返回 JVM 字段描述符字符串（JDK 12 加入，来自 TypeDescriptor 接口）。
 *
 * 【返回值 / 语义】
 *   String → "Ljava/lang/String;"；int → "I"；int[][] → "[[I"；void → "V"。
 *
 * 【典型场景】
 *   生成 JVM 签名、字节码工具、ConstantDesc 体系互操作。
 *
 * 【注意事项】
 *   JDK 12+ 才有；格式是 JVM 描述符而不是 Java 源码类型名。
 *
 * 【演示文件】
 *     Api76_descriptorString.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api76_descriptorString {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 76：descriptorString ==========");
        System.out.println("String     → " + String.class.descriptorString());
        System.out.println("int        → " + int.class.descriptorString());
        System.out.println("int[][]    → " + int[][].class.descriptorString());
        System.out.println("String[]   → " + String[].class.descriptorString());
        System.out.println("void       → " + void.class.descriptorString());
    }
}
