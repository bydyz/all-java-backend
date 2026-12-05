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
 * Class 对象 API 第 28 个：isSealed
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isSealed()
 *
 * 【作用】
 *   判断当前类/接口是否是密封类型（JDK 17 正式加入），即用 sealed + permits 限制了子类型。
 *
 * 【返回值 / 语义】
 *   sealed interface Shape permits Circle, Square → true；普通 final 类 → false。
 *
 * 【典型场景】
 *   模式匹配穷尽性检查、框架生成许可子类列表、领域模型约束验证。
 *
 * 【注意事项】
 *   JDK 17+ 才有；final 类不等于 sealed，普通 final 类返回 false。
 *
 * 【演示文件】
 *     Api28_isSealed.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api28_isSealed {

    // ===== 本示例专用的辅助类型 =====
    /** 密封接口：只允许 Circle 与 Square 实现 */
    sealed interface Shape permits Circle, Square {}
    /** 被允许的实现类 */
    record Circle(double radius) implements Shape {}
    record Square(double side) implements Shape {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 28：isSealed ==========");
        System.out.println("Shape.class   → " + Shape.class.isSealed());
        System.out.println("Circle.class  → " + Circle.class.isSealed() + "（final 但不是 sealed）");
        System.out.println("String.class  → " + String.class.isSealed());
        System.out.println("允许的子类    → " + Arrays.toString(Shape.class.getPermittedSubclasses()));
    }
}
