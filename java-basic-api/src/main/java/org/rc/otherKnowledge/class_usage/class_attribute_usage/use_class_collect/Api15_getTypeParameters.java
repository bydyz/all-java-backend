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
 * Class 对象 API 第 15 个：getTypeParameters
 * 分类：C. 继承 / 泛型 / 数组类型
 * ============================================================================
 *
 * 【方法签名】
 *     public TypeVariable<Class<T>>[] getTypeParameters()
 *
 * 【作用】
 *   返回类声明上的泛型类型变量（如 Map<K,V> 中的 K 和 V），来自 GenericDeclaration 接口。
 *
 * 【返回值 / 语义】
 *   每个 TypeVariable 可取得名字和上界；非泛型类返回空数组。
 *
 * 【典型场景】
 *   泛型元数据检查、代码生成、框架推导类型参数边界。
 *
 * 【注意事项】
 *   只能拿到声明的“变量”本身（K/V 及其边界），运行时具体实参需结合 getGenericSuperclass 等才能拿到。
 *
 * 【演示文件】
 *     Api15_getTypeParameters.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api15_getTypeParameters {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 15：getTypeParameters ==========");
        for (TypeVariable<?> tv : Map.class.getTypeParameters()) {
            System.out.println("Map 的类型变量 → " + tv.getName() + "，上界=" + Arrays.toString(tv.getBounds()));
        }
        System.out.println("String 的类型变量个数 → " + String.class.getTypeParameters().length);
    }
}
