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
 * Class 对象 API 第 48 个：getEnumConstants
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public T[] getEnumConstants()
 *
 * 【作用】
 *   返回枚举类的全部常量数组，顺序按声明顺序；非枚举类返回 null。
 *
 * 【返回值 / 语义】
 *   Thread.State.class.getEnumConstants() → NEW、RUNNABLE、BLOCKED 等。
 *
 * 【典型场景】
 *   枚举下拉框生成、按序校验枚举值、JSON 反序列化枚举。
 *
 * 【注意事项】
 *   非枚举返回 null；对枚举常量对象的 getClass() 调用时若是有类体的常量（匿名子类）可能返回 null；示例使用 JDK 自带枚举，源码级别为 8 时也能编译。
 *
 * 【演示文件】
 *     Api48_getEnumConstants.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api48_getEnumConstants {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 48：getEnumConstants ==========");
        Thread.State[] states = Thread.State.class.getEnumConstants();
        System.out.println("Thread.State 常量 → " + Arrays.toString(states));
        java.time.DayOfWeek[] days = java.time.DayOfWeek.class.getEnumConstants();
        System.out.println("DayOfWeek 常量    → " + Arrays.toString(days));
        System.out.println("普通类返回       → " + String.class.getEnumConstants());
        System.out.println("说明：使用 JDK 自带枚举，避免源码级别为 8 时局部枚举语法报错");
    }
}
