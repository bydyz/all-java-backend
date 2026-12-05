package org.rc.otherKnowledge.class_usage.class_attribute_usage.use_class_collect;

import java.io.InputStream;
import java.lang.annotation.*;
import java.lang.constant.ClassDesc;
import java.lang.reflect.*;
import java.net.URL;
import java.security.ProtectionDomain;
import java.util.*;
import java.util.function.Supplier;

/**
 * ============================================================================
 * Class 对象 API 第 64 个：getPermittedSubclasses
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?>[] getPermittedSubclasses()
 *
 * 【作用】
 *   返回 sealed 类/接口显式允许的直接子类数组；非 sealed 类型返回 null。
 *
 * 【返回值 / 语义】
 *   sealed interface Shape permits Circle, Square → 返回 [Circle, Square]。
 *
 * 【典型场景】
 *   穷尽性检查、代码生成、框架发现所有合法实现。
 *
 * 【注意事项】
 *   JDK 17+ 才有；只返回直接允许的子类；非 sealed 返回 null 而不是空数组。
 *
 * 【演示文件】
 *     Api64_getPermittedSubclasses.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api64_getPermittedSubclasses {

    // ===== 本示例专用的辅助类型 =====
    sealed interface Shape permits Circle, Square {}
    record Circle(double radius) implements Shape {}
    record Square(double side) implements Shape {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 64：getPermittedSubclasses ==========");
        Class<?>[] permitted = Shape.class.getPermittedSubclasses();
        System.out.println("Shape 允许的子类 → " + Arrays.toString(permitted));
        System.out.println("数量 → " + (permitted == null ? 0 : permitted.length));
        System.out.println("Circle 是 sealed 吗 → " + Circle.class.isSealed());
        System.out.println("普通类的返回值 → " + String.class.getPermittedSubclasses());
    }
}
