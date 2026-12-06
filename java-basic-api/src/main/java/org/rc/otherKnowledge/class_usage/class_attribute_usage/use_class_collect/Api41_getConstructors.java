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
 * Class 对象 API 第 41 个：getConstructors
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Constructor<?>[] getConstructors()
 *
 * 【作用】
 *   返回本类所有 public 构造器。
 *
 * 【返回值 / 语义】
 *   String.class 有多个 public 构造器；私有构造器不会出现。
 *
 * 【典型场景】
 *   反射工厂、依赖注入容器选择可用构造器、框架自动装配。
 *
 * 【注意事项】
 *   只返回 public；私有/默认权限构造器请用 getDeclaredConstructors()。
 *
 * 【演示文件】
 *     Api41_getConstructors.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api41_getConstructors {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 41：getConstructors ==========");
        Constructor<?>[] cs = String.class.getConstructors();
        System.out.println("String 的 public 构造器数量 → " + cs.length);
        for (Constructor<?> c : cs) {
            System.out.println("  " + c + "，参数个数=" + c.getParameterCount());
        }
        System.out.println("Integer 的 public 构造器数量 → " + Integer.class.getConstructors().length);
    }
}
