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
 * Class 对象 API 第 59 个：getEnclosingMethod
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public Method getEnclosingMethod()
 *
 * 【作用】
 *   若当前类是局部类或匿名类且定义在方法中，返回包围它的方法 Method；否则返回 null。
 *
 * 【返回值 / 语义】
 *   方法内的 class Local {} → 该方法的 Method 对象。
 *
 * 【典型场景】
 *   分析局部类来自哪个方法、反射工具定位代码位置。
 *
 * 【注意事项】
 *   构造器内定义的局部类请用 getEnclosingConstructor()；成员类返回 null。
 *
 * 【演示文件】
 *     Api59_getEnclosingMethod.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api59_getEnclosingMethod {

    // ===== 本示例专用的辅助类型 =====
    /** 在该方法内部定义局部类，便于演示 getEnclosingMethod */
    static Class<?> createLocalClass() {
        class MethodLocal {}
        return MethodLocal.class;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 59：getEnclosingMethod ==========");
        Class<?> localClass = createLocalClass();
        Method m = localClass.getEnclosingMethod();
        System.out.println("局部类 → " + localClass.getName());
        System.out.println("所在方法 → " + m);
        System.out.println("方法名 → " + (m == null ? "null" : m.getName()));
        System.out.println("成员类 Map.Entry → " + Map.Entry.class.getEnclosingMethod());
    }
}
