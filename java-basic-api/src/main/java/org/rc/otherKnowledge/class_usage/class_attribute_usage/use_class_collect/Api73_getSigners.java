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
 * Class 对象 API 第 73 个：getSigners
 * 分类：I. 资源 / 安全 / 常量描述
 * ============================================================================
 *
 * 【方法签名】
 *     public Object[] getSigners()
 *
 * 【作用】
 *   返回加载该类时记录的签名者数组（jar 签名证书持有者）；未签名返回 null。
 *
 * 【返回值 / 语义】
 *   未签名类 → null；已签名 jar 中的类 → 签名者对象数组。
 *
 * 【典型场景】
 *   代码来源校验、安全敏感场景确认 jar 是否被签名。
 *
 * 【注意事项】
 *   返回 null 表示“没有签名者”，不是空数组；签名验证发生在类加载阶段。
 *
 * 【演示文件】
 *     Api73_getSigners.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api73_getSigners {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 73：getSigners ==========");
        System.out.println("本类签名者 → " + Arrays.toString(Api73_getSigners.class.getSigners()));
        System.out.println("String 签名者 → " + Arrays.toString(String.class.getSigners()));
        System.out.println("未签名时返回 null，Arrays.toString(null) 打印为 null");
    }
}
