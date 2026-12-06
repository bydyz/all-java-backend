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
 * Class 对象 API 第 27 个：isRecord
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isRecord()
 *
 * 【作用】
 *   判断当前 Class 是否是 record 记录类（JDK 16 正式加入）。
 *
 * 【返回值 / 语义】
 *   record Point(int x, int y) → true；普通类 → false。
 *
 * 【典型场景】
 *   序列化框架按 record 组件处理、反射工具识别不可变数据载体。
 *
 * 【注意事项】
 *   JDK 16+ 才有；示例使用 JDK 17 自带的 record 类型 jdk.net.UnixDomainPrincipal，因此源码级别为 8 时也能编译；record
 *   的父类固定是 java.lang.Record。
 *
 * 【演示文件】
 *     Api27_isRecord.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api27_isRecord {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 27：isRecord ==========");
        Class<?> point = jdk.net.UnixDomainPrincipal.class;
        System.out.println("内置 record 类 → " + point.getName());
        System.out.println("isRecord()    → " + point.isRecord());
        System.out.println("父类          → " + point.getSuperclass() + "（固定为 java.lang.Record）");
        System.out.println("String.class  → " + String.class.isRecord());
        System.out.println("说明：使用 JDK 自带 record，避免在源码级别为 8 的项目中声明 record 语法");
    }
}
