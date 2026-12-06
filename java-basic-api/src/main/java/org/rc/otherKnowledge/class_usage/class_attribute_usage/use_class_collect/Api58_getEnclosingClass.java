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
 * Class 对象 API 第 58 个：getEnclosingClass
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?> getEnclosingClass()
 *
 * 【作用】
 *   返回“包围当前类声明”的类：成员类、局部类、匿名类都有值。
 *
 * 【返回值 / 语义】
 *   成员类/局部类/匿名类 → 外部类；顶层类 → null。
 *
 * 【典型场景】
 *   日志打印局部类/匿名类的归属、反射工具还原声明结构。
 *
 * 【注意事项】
 *   比 getDeclaringClass() 范围更大：局部类和匿名类这里也能拿到外部类。
 *
 * 【演示文件】
 *     Api58_getEnclosingClass.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api58_getEnclosingClass {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 58：getEnclosingClass ==========");
        class Local {}
        Runnable anonymous = new Runnable() { public void run() {} };
        System.out.println("main 内局部类的 enclosing class → " + Local.class.getEnclosingClass());
        System.out.println("匿名类的 enclosing class        → " + anonymous.getClass().getEnclosingClass());
        System.out.println("Map.Entry 的 enclosing class    → " + Map.Entry.class.getEnclosingClass());
        System.out.println("String（顶层类）                → " + String.class.getEnclosingClass());
    }
}
