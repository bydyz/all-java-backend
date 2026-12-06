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
 * Class 对象 API 第 31 个：isMemberClass
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isMemberClass()
 *
 * 【作用】
 *   判断当前 Class 是否是成员类：直接声明在另一个类内部的类（静态或非静态）。
 *
 * 【返回值 / 语义】
 *   Map.Entry → true；方法内的局部类 → false；顶层类 → false。
 *
 * 【典型场景】
 *   区分成员类/局部类/匿名类三种嵌套形式，配合 getDeclaringClass() 取外部类。
 *
 * 【注意事项】
 *   成员类可以是静态的也可以是内部类（持有外部实例引用），本方法不区分这两者。
 *
 * 【演示文件】
 *     Api31_isMemberClass.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api31_isMemberClass {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 31：isMemberClass ==========");
        System.out.println("Map.Entry    → " + Map.Entry.class.isMemberClass());
        System.out.println("Thread.State → " + Thread.State.class.isMemberClass());
        class Local {}
        System.out.println("局部类 Local → " + Local.class.isMemberClass());
        Runnable anon = new Runnable() { public void run() {} };
        System.out.println("匿名类       → " + anon.getClass().isMemberClass());
        System.out.println("Map.Entry 的外部类 → " + Map.Entry.class.getDeclaringClass());
    }
}
