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
 * Class 对象 API 第 12 个：getGenericSuperclass
 * 分类：C. 继承 / 泛型 / 数组类型
 * ============================================================================
 *
 * 【方法签名】
 *     public Type getGenericSuperclass()
 *
 * 【作用】
 *   返回带泛型信息的直接父类 Type；若父类没有泛型，结果与 getSuperclass() 等价。
 *
 * 【返回值 / 语义】
 *   典型返回 ParameterizedType（如 ArrayList<String>）或 Class（如 Number）。
 *
 * 【典型场景】
 *   泛型擦除后仍能还原父类泛型实参，Spring 的泛型注入、MyBatis 泛型 DAO 解析都依赖它。
 *
 * 【注意事项】
 *   返回 Type 而非 Class，需要 instanceof ParameterizedType 才能取实际类型参数；接口要用 getGenericInterfaces()。
 *
 * 【演示文件】
 *     Api12_getGenericSuperclass.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api12_getGenericSuperclass {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 12：getGenericSuperclass ==========");
        class StringList extends ArrayList<String> {}
        System.out.println("StringList → " + StringList.class.getGenericSuperclass());
        System.out.println("ArrayList.class → " + ArrayList.class.getGenericSuperclass());
        System.out.println("Number.class    → " + Number.class.getGenericSuperclass());
        System.out.println("Object.class    → " + Object.class.getGenericSuperclass());
        System.out.println("它是 ParameterizedType 吗 → " + (StringList.class.getGenericSuperclass() instanceof java.lang.reflect.ParameterizedType));
    }
}
