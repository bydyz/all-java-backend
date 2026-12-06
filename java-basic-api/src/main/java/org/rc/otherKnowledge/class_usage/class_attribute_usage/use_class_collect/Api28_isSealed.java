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
 *   JDK 17+ 才有；final 类不等于 sealed，普通 final 类返回 false；示例使用 JDK 自带的 sealed 类型，源码级别为 8 时也能编译。
 *
 * 【演示文件】
 *     Api28_isSealed.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api28_isSealed {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 28：isSealed ==========");
        System.out.println("ClassDesc.class    → " + ClassDesc.class.isSealed());
        System.out.println("ConstantDesc.class → " + ConstantDesc.class.isSealed());
        System.out.println("ClassDesc 允许的子类 → " + Arrays.toString(ClassDesc.class.getPermittedSubclasses()));
        System.out.println("String.class       → " + String.class.isSealed() + "（final 但不是 sealed）");
        System.out.println("说明：使用 JDK 自带 sealed 类型，避免在源码级别为 8 的项目中声明 sealed 语法");
    }
}
