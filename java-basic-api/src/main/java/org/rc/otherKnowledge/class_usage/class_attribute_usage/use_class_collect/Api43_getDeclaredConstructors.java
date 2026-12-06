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
 * Class 对象 API 第 43 个：getDeclaredConstructors
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Constructor<?>[] getDeclaredConstructors()
 *
 * 【作用】
 *   返回本类声明的全部构造器，包括 private/protected/默认权限。
 *
 * 【返回值 / 语义】
 *   常规类通常能看到多个构造器；构造器不会被继承。
 *
 * 【典型场景】
 *   单例类反射漏洞分析、框架扫描所有可用构造方式。
 *
 * 【注意事项】
 *   构造器不继承，因此不需要像 getMethods() 那样递归父类；私有构造器需 setAccessible(true) 才能 newInstance。
 *
 * 【演示文件】
 *     Api43_getDeclaredConstructors.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api43_getDeclaredConstructors {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 43：getDeclaredConstructors ==========");
        Constructor<?>[] cs = String.class.getDeclaredConstructors();
        System.out.println("String 声明的构造器数量 → " + cs.length);
        for (Constructor<?> c : cs) {
            System.out.println("  " + (Modifier.isPrivate(c.getModifiers()) ? "[private] " : "") + c);
        }
        System.out.println("构造器会不会被继承？→ 不会，故无“父类构造器”出现在结果中");
    }
}
