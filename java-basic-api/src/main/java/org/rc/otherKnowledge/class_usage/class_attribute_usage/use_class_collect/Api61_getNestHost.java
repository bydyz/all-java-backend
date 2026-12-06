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
 * Class 对象 API 第 61 个：getNestHost
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?> getNestHost()
 *
 * 【作用】
 *   返回“嵌套宿主”：同一 nest 中的内外类共享私有访问权限（JDK 11 引入 nestmates）。
 *
 * 【返回值 / 语义】
 *   Map.Entry → Map.class；顶层类 → 自身；lambda 隐藏类 → null。
 *
 * 【典型场景】
 *   理解私有成员跨嵌套类访问、反射框架处理 nest 结构。
 *
 * 【注意事项】
 *   JDK 11+ 才有；非嵌套类返回自身而不是 null；隐藏类可能返回 null。
 *
 * 【演示文件】
 *     Api61_getNestHost.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api61_getNestHost {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 61：getNestHost ==========");
        System.out.println("Map.Entry 的 nest host → " + Map.Entry.class.getNestHost());
        System.out.println("String 的 nest host    → " + String.class.getNestHost());
        System.out.println("String 本身就是宿主吗  → " + (String.class.getNestHost() == String.class));
        class Local {}
        System.out.println("局部类的 nest host     → " + Local.class.getNestHost());
    }
}
