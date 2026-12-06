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
 * Class 对象 API 第 34 个：getField
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Field getField(String name)
 *
 * 【作用】
 *   按名字返回 public 字段（含继承字段），找不到抛 NoSuchFieldException。
 *
 * 【返回值 / 语义】
 *   System.class.getField("out") → public static final PrintStream out。
 *
 * 【典型场景】
 *   按配置读取公开常量、框架字段注入的第一步。
 *
 * 【注意事项】
 *   只能找 public；私有字段请用 getDeclaredField()；字段是 static final 时仍能通过反射读取元数据。
 *
 * 【演示文件】
 *     Api34_getField.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api34_getField {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 34：getField ==========");
        Field out = System.class.getField("out");
        System.out.println("System.class.getField(\"out\") → " + out);
        System.out.println("  类型 → " + out.getType() + "，修饰符 → " + Modifier.toString(out.getModifiers()));
        Field max = Integer.class.getField("MAX_VALUE");
        System.out.println("Integer.MAX_VALUE → " + max.get(null));
        try { Integer.class.getField("value"); }
        catch (NoSuchFieldException e) { System.out.println("私有字段 value 用 getField 找不到 → " + e.getClass().getSimpleName()); }
    }
}
