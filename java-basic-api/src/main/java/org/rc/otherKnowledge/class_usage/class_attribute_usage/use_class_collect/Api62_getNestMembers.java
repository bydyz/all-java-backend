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
 * Class 对象 API 第 62 个：getNestMembers
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public Class<?>[] getNestMembers()
 *
 * 【作用】
 *   返回同一 nest 中的全部类：第一个元素固定是 nest host（宿主类本身）。
 *
 * 【返回值 / 语义】
 *   Map.class.getNestMembers() → Map 以及它的嵌套类型。
 *
 * 【典型场景】
 *   分析类文件中的 NestMembers 属性、反序列化权限判断。
 *
 * 【注意事项】
 *   JDK 11+ 才有；数组第一个元素是宿主；孤立类返回只含自己的数组。
 *
 * 【演示文件】
 *     Api62_getNestMembers.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api62_getNestMembers {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 62：getNestMembers ==========");
        Class<?>[] members = Map.class.getNestMembers();
        System.out.println("Map 的 nest 成员数量 → " + members.length);
        System.out.println("第一个元素是否为宿主 → " + (members[0] == Map.class));
        System.out.println("全部成员 → " + Arrays.toString(members));
    }
}
