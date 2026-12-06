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
 * Class 对象 API 第 69 个：asSubclass
 * 分类：H. 实例化与类型转换
 * ============================================================================
 *
 * 【方法签名】
 *     public <U> Class<? extends U> asSubclass(Class<U> clazz)
 *
 * 【作用】
 *   把当前 Class 对象“收窄”为指定父类的子类 Class，用于泛型工程中保留类型信息。
 *
 * 【返回值 / 语义】
 *   Integer.class.asSubclass(Number.class) → Class<? extends Number>；不兼容抛
 *   ClassCastException。
 *
 * 【典型场景】
 *   框架接收 Class<?> 参数但内部要求它是某接口的实现时做校验。
 *
 * 【注意事项】
 *   只是类型转换，不改变 Class 对象本身；校验失败抛 ClassCastException。
 *
 * 【演示文件】
 *     Api69_asSubclass.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api69_asSubclass {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 69：asSubclass ==========");
        Class<?> raw = Integer.class;
        Class<? extends Number> narrowed = raw.asSubclass(Number.class);
        System.out.println(" narrowing 结果 → " + narrowed);
        System.out.println("还是同一个对象 → " + (narrowed == raw));
        try { String.class.asSubclass(Number.class); }
        catch (ClassCastException e) { System.out.println("不是 Number 的子类 → " + e.getClass().getSimpleName()); }
    }
}
