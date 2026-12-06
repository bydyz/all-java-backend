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
 * Class 对象 API 第 68 个：cast
 * 分类：H. 实例化与类型转换
 * ============================================================================
 *
 * 【方法签名】
 *     public T cast(Object obj)
 *
 * 【作用】
 *   把 obj 强制转换为当前 Class 表示的类型，等价于 (T) obj，但可以在运行时动态指定目标类型。
 *
 * 【返回值 / 语义】
 *   成功返回转换后的对象；类型不兼容抛 ClassCastException；obj 为 null 时返回 null。
 *
 * 【典型场景】
 *   泛型容器中安全取对象、框架按配置类型转换。
 *
 * 【注意事项】
 *   不做任何类型转换或装箱；失败抛 ClassCastException；null 永远安全返回 null。
 *
 * 【演示文件】
 *     Api68_cast.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api68_cast {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 68：cast ==========");
        Object obj = Integer.valueOf(7);
        Number n = Number.class.cast(obj);
        System.out.println("Number.class.cast(7) → " + n + "，类型=" + n.getClass().getSimpleName());
        System.out.println("String.class.cast(null) → " + String.class.cast(null));
        try { String.class.cast(obj); }
        catch (ClassCastException e) { System.out.println("类型不匹配 → " + e.getClass().getSimpleName()); }
    }
}
