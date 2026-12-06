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
 * Class 对象 API 第 74 个：desiredAssertionStatus
 * 分类：I. 资源 / 安全 / 常量描述
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean desiredAssertionStatus()
 *
 * 【作用】
 *   返回“如果现在初始化该类，assert 语句是否会被启用”的期望状态。
 *
 * 【返回值 / 语义】
 *   默认 false；加 JVM 参数 -ea（或对本类 -ea:包名...）后通常为 true。
 *
 * 【典型场景】
 *   诊断断言是否生效、框架调试开关判断。
 *
 * 【注意事项】
 *   返回的是期望状态，类一旦初始化后断言开关就固定；对数组/基本类型调用会返回 false 或父类状态。
 *
 * 【演示文件】
 *     Api74_desiredAssertionStatus.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api74_desiredAssertionStatus {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 74：desiredAssertionStatus ==========");
        System.out.println("本类断言是否期望开启 → " + Api74_desiredAssertionStatus.class.desiredAssertionStatus());
        System.out.println("String.class → " + String.class.desiredAssertionStatus());
        System.out.println("说明：运行时加 -ea 参数后，应用类通常返回 true");
    }
}
