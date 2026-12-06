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
 * Class 对象 API 第 02 个：getSimpleName
 * 分类：A. 名称与字符串表示
 * ============================================================================
 *
 * 【方法签名】
 *     public String getSimpleName()
 *
 * 【作用】
 *   返回源码中的“简单名”：不带包名，嵌套类只取最后一段，数组保留 []，基本类型直接返回关键字。
 *
 * 【返回值 / 语义】
 *   String：返回 "String"；Map.Entry：返回 "Entry"；匿名类返回空字符串 ""（不是 null）。
 *
 * 【典型场景】
 *   日志和异常信息中展示人类可读的短类名、生成变量名、拼接提示文案。
 *
 * 【注意事项】
 *   匿名类的 getSimpleName() 是空串；局部类和匿名类没有规范名（getCanonicalName() 返回 null），不要假设返回值一定非空或一定有内容。
 *
 * 【演示文件】
 *     Api02_getSimpleName.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api02_getSimpleName {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 02：getSimpleName ==========");
        System.out.println("String        → " + String.class.getSimpleName());
        System.out.println("Map.Entry     → " + Map.Entry.class.getSimpleName());
        System.out.println("String[]      → " + String[].class.getSimpleName());
        System.out.println("int[][]       → " + int[][].class.getSimpleName());
        System.out.println("int           → " + int.class.getSimpleName());

        class LocalClass {}
        System.out.println("局部类 LocalClass → " + LocalClass.class.getSimpleName());

        Runnable anonymous = new Runnable() { public void run() {} };
        System.out.println("匿名类 → [" + anonymous.getClass().getSimpleName() + "]（空字符串）");
    }
}
