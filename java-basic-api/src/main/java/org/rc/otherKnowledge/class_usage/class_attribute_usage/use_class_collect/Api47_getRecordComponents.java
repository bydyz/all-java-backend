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
 * Class 对象 API 第 47 个：getRecordComponents
 * 分类：E. 反射：字段 / 方法 / 构造器
 * ============================================================================
 *
 * 【方法签名】
 *     public RecordComponent[] getRecordComponents()
 *
 * 【作用】
 *   返回 record 记录类的组件列表（JDK 16+），每个组件含名字、类型、getter、注解信息。
 *
 * 【返回值 / 语义】
 *   record Point(int x, int y) → 两个 RecordComponent。非 record 类返回 null。
 *
 * 【典型场景】
 *   序列化框架、ORM、数据校验框架按 record 组件处理字段。
 *
 * 【注意事项】
 *   JDK 16+ 才有；非 record 类返回 null 而不是空数组；顺序与声明顺序一致；示例使用 JDK 自带 record 类型，源码级别为 8 时也能编译。
 *
 * 【演示文件】
 *     Api47_getRecordComponents.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api47_getRecordComponents {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 47：getRecordComponents ==========");
        Class<?> point = jdk.net.UnixDomainPrincipal.class;
        RecordComponent[] components = point.getRecordComponents();
        System.out.println("内置 record 类 → " + point.getName());
        System.out.println("组件数量      → " + components.length);
        for (RecordComponent rc : components) {
            System.out.println("  组件 " + rc.getName() + "，类型=" + rc.getType().getSimpleName()
                    + "，访问器=" + rc.getAccessor().getName());
        }
        System.out.println("普通类返回   → " + String.class.getRecordComponents());
        System.out.println("说明：使用 JDK 自带 record，避免源码级别为 8 时 record 语法报错");
    }
}
