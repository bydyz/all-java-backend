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
 * Class 对象 API 第 67 个：newInstance
 * 分类：H. 实例化与类型转换
 * ============================================================================
 *
 * 【方法签名】
 *     public T newInstance() throws InstantiationException, IllegalAccessException
 *
 * 【作用】
 *   调用无参构造器创建该类的实例，等价于 clazz.getDeclaredConstructor().newInstance()。
 *
 * 【返回值 / 语义】
 *   成功返回新对象；无无参构造器抛 InstantiationException；构造器不可访问抛 IllegalAccessException。
 *
 * 【典型场景】
 *   历史代码中的反射工厂（JDK 9 起已废弃，新代码请使用 Constructor.newInstance）。
 *
 * 【注意事项】
 *   自 JDK 9 起标记为 @Deprecated；只支持无参构造器；异常信息不如 Constructor.newInstance 清晰。
 *
 * 【演示文件】
 *     Api67_newInstance.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api67_newInstance {

    // ===== 本示例专用的辅助类型 =====
    public static class PublicNoArg { public PublicNoArg() {} }
    static class PrivateNoArg { private PrivateNoArg() {} }

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 67：newInstance ==========");
        PublicNoArg a = PublicNoArg.class.newInstance();
        System.out.println("public 无参类创建成功 → " + a);
        try { PrivateNoArg.class.newInstance(); }
        catch (IllegalAccessException e) { System.out.println("private 构造器 → " + e.getClass().getSimpleName()); }
        try { Runnable.class.newInstance(); }
        catch (InstantiationException e) { System.out.println("接口无法实例化 → " + e.getClass().getSimpleName()); }
        System.out.println("推荐写法：" + PublicNoArg.class.getDeclaredConstructor().newInstance());
    }
}
