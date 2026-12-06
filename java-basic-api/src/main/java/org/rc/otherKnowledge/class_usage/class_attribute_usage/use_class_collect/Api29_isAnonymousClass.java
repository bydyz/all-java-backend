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
 * Class 对象 API 第 29 个：isAnonymousClass
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isAnonymousClass()
 *
 * 【作用】
 *   判断当前 Class 是否是匿名类（new 接口/类() {} 创建的无名字类）。
 *
 * 【返回值 / 语义】
 *   匿名 Runnable 的 getClass() → true；局部类、成员类 → false。
 *
 * 【典型场景】
 *   日志中过滤匿名内部类、反射扫描时区分类的声明形式。
 *
 * 【注意事项】
 *   匿名类的 getSimpleName() 为空串、getCanonicalName() 为 null；Lambda 表达式不是匿名类（它是隐藏类）。
 *
 * 【演示文件】
 *     Api29_isAnonymousClass.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api29_isAnonymousClass {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 29：isAnonymousClass ==========");
        Runnable anonymous = new Runnable() { public void run() {} };
        System.out.println("匿名 Runnable → " + anonymous.getClass().isAnonymousClass());
        class Local {}
        System.out.println("局部类 Local  → " + Local.class.isAnonymousClass());
        System.out.println("嵌套类 Map.Entry → " + Map.Entry.class.isAnonymousClass());
        System.out.println("匿名类名字   → [" + anonymous.getClass().getName() + "]");
    }
}
