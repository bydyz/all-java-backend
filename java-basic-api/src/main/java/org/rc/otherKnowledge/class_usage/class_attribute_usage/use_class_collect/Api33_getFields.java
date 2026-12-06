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
 * Class 对象 API 第 33 个：getFields
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Field[] getFields()
 *
 * 【作用】
 *   返回所有 public 字段，包括从父类和接口继承来的 public 字段。
 *
 * 【返回值 / 语义】
 *   Integer.class → MAX_VALUE、MIN_VALUE、SIZE、TYPE 等；private 字段不会出现。
 *
 * 【典型场景】
 *   公开 API 扫描、按字段名配置映射、框架收集可写属性。
 *
 * 【注意事项】
 *   只返回 public；要拿私有字段必须用 getDeclaredFields()；数组顺序不保证。
 *
 * 【演示文件】
 *     Api33_getFields.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api33_getFields {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 33：getFields ==========");
        Field[] fields = Integer.class.getFields();
        System.out.println("Integer 的 public 字段数量 → " + fields.length);
        for (int i = 0; i < Math.min(6, fields.length); i++) {
            System.out.println("  " + fields[i].getName() + " : " + fields[i].getType().getSimpleName());
        }
        System.out.println("String 的 public 字段数量 → " + String.class.getFields().length);
    }
}
