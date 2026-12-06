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
 * Class 对象 API 第 36 个：getDeclaredField
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Field getDeclaredField(String name)
 *
 * 【作用】
 *   按名字返回本类声明的字段（不限访问权限），找不到抛 NoSuchFieldException。
 *
 * 【返回值 / 语义】
 *   String.class.getDeclaredField("value") 可拿到真正存储字符的私有字段。
 *
 * 【典型场景】
 *   读取私有配置字段、序列化框架、单元测试探查内部状态。
 *
 * 【注意事项】
 *   只看本类，不看父类；拿到 Field 后想读值仍需 setAccessible(true)；父类字段要递归 getSuperclass()。
 *
 * 【演示文件】
 *     Api36_getDeclaredField.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api36_getDeclaredField {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 36：getDeclaredField ==========");
        Field value = String.class.getDeclaredField("value");
        System.out.println("String.value → " + value);
        System.out.println("  类型 → " + value.getType() + "，private → " + Modifier.isPrivate(value.getModifiers()));
        System.out.println("  注意：java.base 未 open java.lang，不能对 JDK 内部私有字段 setAccessible");

        class Target { private String secret = "abc"; }
        Field secret = Target.class.getDeclaredField("secret");
        secret.setAccessible(true);
        System.out.println("本类私有字段反射读取 → " + secret.get(new Target()));
        try { String.class.getDeclaredField("noSuchField"); }
        catch (NoSuchFieldException e) { System.out.println("不存在时抛 → " + e.getClass().getSimpleName()); }
    }
}
