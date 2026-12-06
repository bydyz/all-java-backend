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
 * Class 对象 API 第 45 个：getClasses
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?>[] getClasses()
 *
 * 【作用】
 *   返回本类及其父类中所有 public 成员类/接口（含继承的 public 嵌套类型）。
 *
 * 【返回值 / 语义】
 *   Thread.class.getClasses() → Thread.State、Thread.UncaughtExceptionHandler。
 *
 * 【典型场景】
 *   扫描公开嵌套类型、配置驱动的插件发现。
 *
 * 【注意事项】
 *   只返回 public 且是成员类型；局部类/匿名类不在其中；与 getDeclaredClasses() 的范围不同。
 *
 * 【演示文件】
 *     Api45_getClasses.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api45_getClasses {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 45：getClasses ==========");
        System.out.println("Thread 的 public 成员类 → " + Arrays.toString(Thread.class.getClasses()));
        System.out.println("Map 的 public 成员类型  → " + Arrays.toString(Map.class.getClasses()));
        System.out.println("String 的 public 成员类 → " + Arrays.toString(String.class.getClasses()));
    }
}
