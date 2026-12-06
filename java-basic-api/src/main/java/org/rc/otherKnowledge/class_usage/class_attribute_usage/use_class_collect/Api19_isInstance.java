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
 * Class 对象 API 第 19 个：isInstance
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isInstance(Object obj)
 *
 * 【作用】
 *   判断 obj 是否是当前 Class 所表示类型的实例，等价于运行时的 instanceof 运算符。
 *
 * 【返回值 / 语义】
 *   obj 为 null 时返回 false；支持接口、父类、数组类型；基本类型的 Class 永远返回 false。
 *
 * 【典型场景】
 *   框架做运行时类型过滤、反射工具替代 instanceof（类型来自配置时尤其有用）。
 *
 * 【注意事项】
 *   它是 native 方法；null 返回 false 而不是抛异常；对 int.class 调用永远 false，因为基本类型没有实例对象。
 *
 * 【演示文件】
 *     Api19_isInstance.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api19_isInstance {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 19：isInstance ==========");
        System.out.println("String.class.isInstance(\"abc\") → " + String.class.isInstance("abc"));
        System.out.println("Number.class.isInstance(1)      → " + Number.class.isInstance(Integer.valueOf(1)));
        System.out.println("CharSequence.class.isInstance(\"abc\") → " + CharSequence.class.isInstance("abc"));
        System.out.println("String.class.isInstance(null)   → " + String.class.isInstance(null));
        System.out.println("int.class.isInstance(1)         → " + int.class.isInstance(Integer.valueOf(1)));
    }
}
