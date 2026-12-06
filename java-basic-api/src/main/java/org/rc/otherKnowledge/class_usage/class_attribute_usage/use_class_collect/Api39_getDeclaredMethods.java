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
 * Class 对象 API 第 39 个：getDeclaredMethods
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Method[] getDeclaredMethods()
 *
 * 【作用】
 *   返回本类声明的全部方法（含 private/protected/默认权限），不含父类方法。
 *
 * 【返回值 / 语义】
 *   String.class.getDeclaredMethods() 能看到许多内部私有方法。
 *
 * 【典型场景】
 *   单元测试覆盖检查、AOP 增强点扫描、分析类自身实现。
 *
 * 【注意事项】
 *   不含继承方法（包括 Object 的方法）；合成/桥接方法也会出现，可用 isSynthetic()/isBridge() 过滤。
 *
 * 【演示文件】
 *     Api39_getDeclaredMethods.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api39_getDeclaredMethods {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 39：getDeclaredMethods ==========");
        Method[] methods = String.class.getDeclaredMethods();
        System.out.println("String 声明的方法数量 → " + methods.length);
        long privateCount = Arrays.stream(methods).filter(m -> Modifier.isPrivate(m.getModifiers())).count();
        System.out.println("其中 private 方法数量 → " + privateCount);
        System.out.println("是否包含继承的 wait() → " + Arrays.stream(methods).anyMatch(m -> m.getName().equals("wait")));
    }
}
