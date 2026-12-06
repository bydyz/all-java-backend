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
 * Class 对象 API 第 37 个：getMethods
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Method[] getMethods()
 *
 * 【作用】
 *   返回所有 public 方法，包括从父类/接口继承的 public 方法。
 *
 * 【返回值 / 语义】
 *   String.class.getMethods() 数量很大，因为包含 Object 的 wait/notify 等继承方法。
 *
 * 【典型场景】
 *   生成代理类、收集公开 API、按名字查找可调用方法。
 *
 * 【注意事项】
 *   只含 public；不包含构造器；接口默认方法也会出现；数量与 JDK 版本相关，不要硬编码。
 *
 * 【演示文件】
 *     Api37_getMethods.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api37_getMethods {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 37：getMethods ==========");
        Method[] methods = String.class.getMethods();
        System.out.println("String 的 public 方法数量 → " + methods.length);
        for (int i = 0; i < Math.min(6, methods.length); i++) {
            System.out.println("  " + methods[i].getName() + "()");
        }
        System.out.println("其中是否含继承的 wait() → " + Arrays.stream(methods).anyMatch(m -> m.getName().equals("wait")));
    }
}
