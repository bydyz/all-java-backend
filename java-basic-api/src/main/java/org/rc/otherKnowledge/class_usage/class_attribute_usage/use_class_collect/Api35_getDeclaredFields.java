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
 * Class 对象 API 第 35 个：getDeclaredFields
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public Field[] getDeclaredFields()
 *
 * 【作用】
 *   返回本类声明的全部字段（public/protected/默认/private），但不包含父类字段。
 *
 * 【返回值 / 语义】
 *   String.class 能看到 value、hash、coder 等私有字段。
 *
 * 【典型场景】
 *   ORM 映射所有属性、序列化框架字段扫描、调试对象内部结构。
 *
 * 【注意事项】
 *   不含继承字段；反射读取/修改私有值还需要 field.setAccessible(true)（模块化下可能需要 open 包）。
 *
 * 【演示文件】
 *     Api35_getDeclaredFields.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api35_getDeclaredFields {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 35：getDeclaredFields ==========");
        Field[] fields = String.class.getDeclaredFields();
        System.out.println("String 声明的字段数量 → " + fields.length);
        for (int i = 0; i < Math.min(6, fields.length); i++) {
            System.out.println("  " + fields[i].getName() + "，private=" + Modifier.isPrivate(fields[i].getModifiers()));
        }
        System.out.println("Integer 声明的字段数量 → " + Integer.class.getDeclaredFields().length);
    }
}
