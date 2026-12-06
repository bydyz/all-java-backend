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
 * Class 对象 API 第 25 个：isSynthetic
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isHidden() 的近亲：public boolean isSynthetic()
 *
 * 【作用】
 *   判断该类是否为编译器生成的“合成类”：源码中没有直接对应的声明，典型例子是 Lambda 表达式运行时生成的类。
 *
 * 【返回值 / 语义】
 *   手写类、普通内部类 → false；JDK 17 中 Lambda 表达式对应的类 → true。
 *
 * 【典型场景】
 *   反射扫描时过滤掉编译器产物、分析类文件来源。
 *
 * 【注意事项】
 *   合成类是编译器/运行时的实现细节，不同 JDK 版本行为可能不同；合成字段/方法也各有 isSynthetic()，不要与类的混淆。
 *
 * 【演示文件】
 *     Api25_isSynthetic.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api25_isSynthetic {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 25：isSynthetic ==========");
        Supplier<String> lambda = () -> "hello";
        System.out.println("本示例类 → " + Api25_isSynthetic.class.isSynthetic());
        System.out.println("Lambda 类 → " + lambda.getClass().isSynthetic());
        System.out.println("Lambda 类是不是隐藏类 → " + lambda.getClass().isHidden());
        System.out.println("Lambda 对象内容 → " + lambda.get());
        System.out.println("注意：合成标记由编译器/VM 决定，不属于业务语义。");
    }
}
