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
 * Class 对象 API 第 21 个：isInterface
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isInterface()
 *
 * 【作用】
 *   判断当前 Class 是否表示接口。
 *
 * 【返回值 / 语义】
 *   List.class → true；ArrayList.class → false；注解类型 → false（注解用 isAnnotation() 判定）。
 *
 * 【典型场景】
 *   区分接口与具体类、决定用 getInterfaces() 还是 getSuperclass()、动态代理生成。
 *
 * 【注意事项】
 *   JDK 明确规定注解类型不是普通接口，Deprecated.class.isInterface() 返回 false。
 *
 * 【演示文件】
 *     Api21_isInterface.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api21_isInterface {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 21：isInterface ==========");
        System.out.println("List.class       → " + List.class.isInterface());
        System.out.println("ArrayList.class  → " + ArrayList.class.isInterface());
        System.out.println("Deprecated.class → " + Deprecated.class.isInterface() + "（注解类型返回 false）");
        System.out.println("int.class        → " + int.class.isInterface());
    }
}
