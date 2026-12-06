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
 * Class 对象 API 第 04 个：getTypeName
 * 分类：A. 名称与字符串表示
 * ============================================================================
 *
 * 【方法签名】
 *     public String getTypeName()
 *
 * 【作用】
 *   Class 实现的 java.lang.reflect.Type 接口中的方法，返回“类型名”。JDK 8+ 中 Class 的实现等价于 getName()。
 *
 * 【返回值 / 语义】
 *   引用类型返回全限定名；数组返回 [I 等描述符形式；基本类型返回 int、void 等。
 *
 * 【典型场景】
 *   在泛型反射代码里统一调用 Type.getTypeName()，无需关心对象是 Class 还是 ParameterizedType。
 *
 * 【注意事项】
 *   对 Class 而言它与 getName() 结果相同；但对 ParameterizedType 等其他 Type 实现，getTypeName()
 *   会带泛型参数，不能混为一谈。
 *
 * 【演示文件】
 *     Api04_getTypeName.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api04_getTypeName {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 04：getTypeName ==========");
        System.out.println("String.class.getTypeName() → " + String.class.getTypeName());
        System.out.println("String[].class             → " + String[].class.getTypeName());
        System.out.println("int.class                  → " + int.class.getTypeName());
        System.out.println("void.class                 → " + void.class.getTypeName());
        System.out.println("与 getName() 一致 → " + String.class.getTypeName().equals(String.class.getName()));
    }
}
