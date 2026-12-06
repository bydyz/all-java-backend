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
 * Class 对象 API 第 71 个：getResourceAsStream
 * 分类：I. 资源 / 安全 / 常量描述
 * ============================================================================
 *
 * 【方法签名】
 *     public InputStream getResourceAsStream(String name)
 *
 * 【作用】
 *   与 getResource() 查找规则相同，但直接返回输入流，省去调用方自己 openStream()。
 *
 * 【返回值 / 语义】
 *   找到返回 InputStream，找不到返回 null；用完后必须关闭。
 *
 * 【典型场景】
 *   读取 classpath 配置文件、加载模板、读取类文件字节码。
 *
 * 【注意事项】
 *   返回 null 时不要直接把 null 传给其他 API；JDK 9+ 推荐 try-with-resources 关闭流。
 *
 * 【演示文件】
 *     Api71_getResourceAsStream.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api71_getResourceAsStream {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 71：getResourceAsStream ==========");
        try (InputStream in = Api71_getResourceAsStream.class.getResourceAsStream("Api71_getResourceAsStream.class")) {
            System.out.println("资源流为 null 吗 → " + (in == null));
            if (in != null) {
                byte[] magic = in.readNBytes(4);
                System.out.printf("class 文件魔数 → %02X %02X %02X %02X%n", magic[0], magic[1], magic[2], magic[3]);
            }
        }
        System.out.println("不存在的资源流 → " + Api71_getResourceAsStream.class.getResourceAsStream("no-such-file.txt"));
    }
}
