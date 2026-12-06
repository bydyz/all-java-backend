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
 * Class 对象 API 第 07 个：getClassLoader
 * 分类：B. 类加载器 / 模块 / 包
 * ============================================================================
 *
 * 【方法签名】
 *     public ClassLoader getClassLoader()
 *
 * 【作用】
 *   返回加载该类的类加载器。每个 Class 都记着“是谁把自己加载进 JVM 的”。
 *
 * 【返回值 / 语义】
 *   应用类通常返回 AppClassLoader；JDK 核心类（如 String）由启动类加载器加载，返回 null（不是加载失败）。
 *
 * 【典型场景】
 *   排查类加载器冲突、自定义 ClassLoader 体系、框架隔离加载、判断类是否来自 Bootstrap。
 *
 * 【注意事项】
 *   返回 null 表示启动类加载器，不要据此判断类不存在；基本类型和数组的加载器与其元素类型一致。
 *
 * 【演示文件】
 *     Api07_getClassLoader.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api07_getClassLoader {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 07：getClassLoader ==========");
        System.out.println("本示例类 → " + Api07_getClassLoader.class.getClassLoader());
        System.out.println("String   → " + String.class.getClassLoader() + "（null = 启动类加载器）");
        System.out.println("int      → " + int.class.getClassLoader());
        System.out.println("String[] → " + String[].class.getClassLoader());
        System.out.println("本类是否由 AppClassLoader 加载 → " + (Api07_getClassLoader.class.getClassLoader() == ClassLoader.getSystemClassLoader()));
    }
}
