package org.rc.otherKnowledge.class_usage.class_attribute_usage.use_class_collect;

import java.io.InputStream;
import java.lang.annotation.*;
import java.lang.constant.ClassDesc;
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
 *   JDK 16+ 才有；record 的父类固定是 java.lang.Record；组件信息用 getRecordComponents() 获取。
 *
 * 【演示文件】
 *     Api27_isRecord.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api27_isRecord {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 27：isRecord ==========");
        record Point(int x, int y) {}
        System.out.println("Point.class   → " + Point.class.isRecord());
        System.out.println("String.class  → " + String.class.isRecord());
        System.out.println("Point 父类    → " + Point.class.getSuperclass());
        System.out.println("record 组件   → " + Arrays.toString(Point.class.getRecordComponents()));
    }
}
