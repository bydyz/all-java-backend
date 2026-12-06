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
 * Class 对象 API 第 01 个：getName
 * 分类：A. 名称与字符串表示
 * ============================================================================
 *
 * 【方法签名】
 *     public String getName()
 *
 * 【作用】
 *   返回 Class 对象所表示实体的“二进制名”。这是最底层、最严格的名字形式，类名一律使用全限定名，嵌套类使用 $ 分隔，数组使用 JVM 描述符风格。
 *
 * 【返回值 / 语义】
 *   String：返回 String 的 Class 对象；int[]：返回 "[I"；void：返回 "void"。返回值永不为 null。
 *
 * 【典型场景】
 *   日志输出、按类名做唯一标识、拼接 Class.forName() 需要的字符串、序列化框架生成类型 ID。
 *
 * 【注意事项】
 *   getName() 返回的是 JVM 视角的二进制名，和源码写法不同：nested class 用 $，数组用 [ 和描述符字母。不要拿它直接当 Java
 *   源码里的类型名使用。
 *
 * 【演示文件】
 *     Api01_getName.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api01_getName {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 01：getName ==========");
        System.out.println("普通引用类型 String      → " + String.class.getName());
        System.out.println("基本类型 int             → " + int.class.getName());
        System.out.println("void                     → " + void.class.getName());
        System.out.println("一维数组 String[]        → " + String[].class.getName());
        System.out.println("二维数组 int[][]         → " + int[][].class.getName());
        System.out.println("嵌套类 Map.Entry         → " + Map.Entry.class.getName());
        System.out.println("注意 Map.Entry 中用 $ 而非 . ：" + Map.Entry.class.getName().contains("$"));
    }
}
