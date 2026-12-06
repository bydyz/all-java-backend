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
 * Class 对象 API 第 44 个：getDeclaredConstructor
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Constructor<T> getDeclaredConstructor(Class<?>... parameterTypes)
 *
 * 【作用】
 *   按参数类型返回本类声明的构造器（含 private）。
 *
 * 【返回值 / 语义】
 *   私有构造器也能拿到 Constructor 对象。
 *
 * 【典型场景】
 *   单例、不可变对象的反射创建，测试私有构造逻辑。
 *
 * 【注意事项】
 *   拿到不代表能直接调用，private 构造器仍需 setAccessible(true)；模块化环境可能拒绝访问。
 *
 * 【演示文件】
 *     Api44_getDeclaredConstructor.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api44_getDeclaredConstructor {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 44：getDeclaredConstructor ==========");
        class PrivateCtor {
            private PrivateCtor(String tag) { System.out.println("  私有构造器执行：" + tag); }
        }
        Constructor<PrivateCtor> c = PrivateCtor.class.getDeclaredConstructor(String.class);
        System.out.println("private 构造器 → " + c + "，isPrivate=" + Modifier.isPrivate(c.getModifiers()));
        c.setAccessible(true);
        PrivateCtor obj = c.newInstance("reflect");
        System.out.println("创建对象 → " + obj);
        try { PrivateCtor.class.getDeclaredConstructor(int.class); }
        catch (NoSuchMethodException e) { System.out.println("参数不匹配 → " + e.getClass().getSimpleName()); }
    }
}
