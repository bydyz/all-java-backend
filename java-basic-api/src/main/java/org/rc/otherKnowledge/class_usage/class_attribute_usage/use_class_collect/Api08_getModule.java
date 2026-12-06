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
 * Class 对象 API 第 08 个：getModule
 * 分类：B. 类加载器 / 模块 / 包
 * ============================================================================
 *
 * 【方法签名】
 *     public Module getModule()
 *
 * 【作用】
 *   返回该类所属的模块（JDK 9 引入模块化后的概念）。
 *
 * 【返回值 / 语义】
 *   JDK 类返回命名模块如 java.base；普通 classpath 应用类返回未命名模块 unnamed module。
 *
 * 【典型场景】
 *   判断模块归属、模块间开放性（opens/exports）检查、JPMS 迁移排查。
 *
 * 【注意事项】
 *   JDK 9 才加入此 API；基本类型和 void 的 getModule() 返回 null。
 *
 * 【演示文件】
 *     Api08_getModule.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api08_getModule {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 08：getModule ==========");
        System.out.println("String.class → " + String.class.getModule());
        System.out.println("模块名       → " + String.class.getModule().getName());
        System.out.println("本示例类     → " + Api08_getModule.class.getModule());
        System.out.println("int.class    → " + int.class.getModule());
    }
}
