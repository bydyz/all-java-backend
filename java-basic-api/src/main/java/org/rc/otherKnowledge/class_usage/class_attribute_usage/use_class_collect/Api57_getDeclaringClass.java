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
 * Class 对象 API 第 57 个：getDeclaringClass
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?> getDeclaringClass()
 *
 * 【作用】
 *   返回声明当前类的外部类；只有“成员类/接口/enum/record”才有 declaring class。
 *
 * 【返回值 / 语义】
 *   Map.Entry.class → Map.class；局部类、匿名类、顶层类 → null。
 *
 * 【典型场景】
 *   从内部类反查外部类、生成嵌套类完整签名。
 *
 * 【注意事项】
 *   与 getEnclosingClass() 的区别：局部类和匿名类有 enclosing class 但没有 declaring class。
 *
 * 【演示文件】
 *     Api57_getDeclaringClass.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api57_getDeclaringClass {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 57：getDeclaringClass ==========");
        System.out.println("Map.Entry 的外部类 → " + Map.Entry.class.getDeclaringClass());
        System.out.println("Thread.State       → " + Thread.State.class.getDeclaringClass());
        System.out.println("String（顶层类）   → " + String.class.getDeclaringClass());
        class Local {}
        System.out.println("局部类 Local       → " + Local.class.getDeclaringClass() + "（null）");
    }
}
