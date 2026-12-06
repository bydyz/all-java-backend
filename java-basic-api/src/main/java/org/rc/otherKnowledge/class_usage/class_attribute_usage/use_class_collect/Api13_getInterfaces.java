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
 * Class 对象 API 第 13 个：getInterfaces
 * 分类：C. 继承 / 泛型 / 数组类型
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?>[] getInterfaces()
 *
 * 【作用】
 *   返回该类“直接实现/继承”的接口数组，不含父接口的上层接口。
 *
 * 【返回值 / 语义】
 *   ArrayList → [List, RandomAccess, Cloneable, Serializable]；接口也可返回其直接父接口。
 *
 * 【典型场景】
 *   判断类实现了哪些接口、代理对象能力检查、接口驱动的分发。
 *
 * 【注意事项】
 *   只返回直接接口，不含传递继承的接口；顺序不保证，不要依赖数组下标。
 *
 * 【演示文件】
 *     Api13_getInterfaces.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api13_getInterfaces {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 13：getInterfaces ==========");
        System.out.println("ArrayList → " + Arrays.toString(ArrayList.class.getInterfaces()));
        System.out.println("String    → " + Arrays.toString(String.class.getInterfaces()));
        System.out.println("List(接口)→ " + Arrays.toString(List.class.getInterfaces()));
        System.out.println("int.class → " + Arrays.toString(int.class.getInterfaces()));
    }
}
