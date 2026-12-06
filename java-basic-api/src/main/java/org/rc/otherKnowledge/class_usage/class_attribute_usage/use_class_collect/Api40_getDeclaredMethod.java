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
 * Class 对象 API 第 40 个：getDeclaredMethod
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Method getDeclaredMethod(String name, Class<?>... parameterTypes)
 *
 * 【作用】
 *   按名字和参数类型返回本类声明的方法（不限访问权限）。
 *
 * 【返回值 / 语义】
 *   自定义类中的 private 方法也能拿到 Method 对象。
 *
 * 【典型场景】
 *   测试私有方法、框架内部回调注入、注解处理器。
 *
 * 【注意事项】
 *   不看父类；要调用私有方法需 setAccessible(true)；注意方法重载时参数类型必须完全一致。
 *
 * 【演示文件】
 *     Api40_getDeclaredMethod.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api40_getDeclaredMethod {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 40：getDeclaredMethod ==========");
        class Target {
            public void publicMethod() {}
            private int privateMethod(int x) { return x + 1; }
        }
        Method pub = Target.class.getDeclaredMethod("publicMethod");
        Method pri = Target.class.getDeclaredMethod("privateMethod", int.class);
        System.out.println("public 方法  → " + pub);
        System.out.println("private 方法 → " + pri + "，private=" + Modifier.isPrivate(pri.getModifiers()));
        pri.setAccessible(true);
        System.out.println("反射调用结果 → " + pri.invoke(new Target(), 41));
        Method fromString = String.class.getDeclaredMethod("length");
        System.out.println("String.length → " + fromString);
    }
}
