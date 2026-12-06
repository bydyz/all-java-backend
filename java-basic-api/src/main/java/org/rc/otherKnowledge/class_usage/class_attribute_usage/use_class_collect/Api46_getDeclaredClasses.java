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
 * Class 对象 API 第 46 个：getDeclaredClasses
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?>[] getDeclaredClasses()
 *
 * 【作用】
 *   返回本类声明的全部成员类/接口（含 private），不含从父类继承的成员类型。
 *
 * 【返回值 / 语义】
 *   Integer.class.getDeclaredClasses() 能看到私有的 IntegerCache。
 *
 * 【典型场景】
 *   完整扫描类内部结构、序列化库发现嵌套类型。
 *
 * 【注意事项】
 *   不含局部类和匿名类；private 成员类照样返回 Class 对象，但访问其内容仍需 setAccessible。
 *
 * 【演示文件】
 *     Api46_getDeclaredClasses.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api46_getDeclaredClasses {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 46：getDeclaredClasses ==========");
        System.out.println("Integer 声明的成员类 → " + Arrays.toString(Integer.class.getDeclaredClasses()));
        System.out.println("Thread 声明的成员类 → " + Arrays.toString(Thread.class.getDeclaredClasses()));
        System.out.println("对比 getClasses()   → " + Arrays.toString(Thread.class.getClasses()));
        System.out.println("局部类/匿名类不会出现在此结果中");
    }
}
