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
 * Class 对象 API 第 22 个：isArray
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isArray()
 *
 * 【作用】
 *   判断当前 Class 是否表示数组类型。
 *
 * 【返回值 / 语义】
 *   String[].class → true；String.class → false；多维数组同样 true。
 *
 * 【典型场景】
 *   反射处理未知对象时先判数组、再配合 getComponentType() 递归拆解。
 *
 * 【注意事项】
 *   数组类没有源码形式的声明，其 getName() 是 [Ljava.lang.String; 这类描述符。
 *
 * 【演示文件】
 *     Api22_isArray.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api22_isArray {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 22：isArray ==========");
        System.out.println("String[].class   → " + String[].class.isArray());
        System.out.println("int[][].class    → " + int[][].class.isArray());
        System.out.println("String.class     → " + String.class.isArray());
        System.out.println("int.class        → " + int.class.isArray());
    }
}
