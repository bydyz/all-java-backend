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
 * Class 对象 API 第 72 个：getProtectionDomain
 * 分类：I. 资源 / 安全 / 常量描述
 * ============================================================================
 *
 * 【方法签名】
 *     public ProtectionDomain getProtectionDomain()
 *
 * 【作用】
 *   返回该类的保护域，包含 CodeSource（来自哪个 jar/目录）、权限集合、类加载器等安全信息。
 *
 * 【返回值 / 语义】
 *   应用类通常返回非空 ProtectionDomain；启动类加载的类可能返回 null。
 *
 * 【典型场景】
 *   安全审计、判断代码来源、自定义权限检查。
 *
 * 【注意事项】
 *   可能返回 null；安全管理器已逐渐被废弃，不要把它当作完整的鉴权手段。
 *
 * 【演示文件】
 *     Api72_getProtectionDomain.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api72_getProtectionDomain {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 72：getProtectionDomain ==========");
        ProtectionDomain pd = Api72_getProtectionDomain.class.getProtectionDomain();
        System.out.println("本类 ProtectionDomain → " + pd);
        System.out.println("CodeSource → " + (pd == null ? "null" : pd.getCodeSource()));
        System.out.println("String.class → " + String.class.getProtectionDomain());
    }
}
