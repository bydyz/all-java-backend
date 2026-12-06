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
 * Class 对象 API 第 14 个：getGenericInterfaces
 * 分类：C. 继承 / 泛型 / 数组类型
 * ============================================================================
 *
 * 【方法签名】
 *     public Type[] getGenericInterfaces()
 *
 * 【作用】
 *   返回带泛型信息的直接接口 Type 数组。
 *
 * 【返回值 / 语义】
 *   List<E> 的父接口是 Collection<E>；自定义类实现 Comparable<T> 时可得知实参。
 *
 * 【典型场景】
 *   解析接口上的泛型实参，实现泛型的运行时推断。
 *
 * 【注意事项】
 *   元素类型是 Type，可能是 Class 或 ParameterizedType；只含直接接口。
 *
 * 【演示文件】
 *     Api14_getGenericInterfaces.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api14_getGenericInterfaces {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 14：getGenericInterfaces ==========");
        System.out.println("List.class → " + Arrays.toString(List.class.getGenericInterfaces()));
        class MyList<T> extends ArrayList<T> implements Comparable<T> {
            public int compareTo(T o) { return 0; }
        }
        System.out.println("MyList<T>  → " + Arrays.toString(MyList.class.getGenericInterfaces()));
        System.out.println("String     → " + Arrays.toString(String.class.getGenericInterfaces()));
    }
}
