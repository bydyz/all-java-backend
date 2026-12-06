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
 * Class 对象 API 第 70 个：getResource
 * 分类：I. 资源 / 安全 / 常量描述
 * ============================================================================
 *
 * 【方法签名】
 *     public URL getResource(String name)
 *
 * 【作用】
 *   按相对于当前类包路径的名字查找资源，返回 URL；名字以 / 开头表示从 classpath 根开始。
 *
 * 【返回值 / 语义】
 *   找到返回 URL，找不到返回 null。
 *
 * 【典型场景】
 *   读取 classpath 下的配置文件、模板、图片等资源。
 *
 * 【注意事项】
 *   相对路径以本类所在包为基准；命名模块中的资源受封装规则限制，可能返回 null；务必判空。
 *
 * 【演示文件】
 *     Api70_getResource.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api70_getResource {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 70：getResource ==========");
        URL self = Api70_getResource.class.getResource("Api70_getResource.class");
        System.out.println("本类 class 文件资源 → " + self);
        URL missing = Api70_getResource.class.getResource("not-exist.txt");
        System.out.println("不存在的资源 → " + missing);
        System.out.println("相对路径以本类所在包为基准，/ 开头表示 classpath 根目录");
    }
}
