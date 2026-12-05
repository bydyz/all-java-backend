package org.rc.otherKnowledge.class_usage.class_attribute_usage.use_class_collect;

import java.io.InputStream;
import java.lang.annotation.*;
import java.lang.constant.ClassDesc;
import java.lang.reflect.*;
import java.net.URL;
import java.security.ProtectionDomain;
import java.util.*;
import java.util.function.Supplier;

/**
 * ============================================================================
 * Class 对象 API 第 26 个：isEnum
 * 分类：D. 类型判定
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isEnum()
 *
 * 【作用】
 *   判断当前 Class 是否表示枚举类型。
 *
 * 【返回值 / 语义】
 *   枚举类本身 → true；枚举常量对象.getClass() 通常也是枚举类（若常量有类体则是匿名子类，会返回 false）。
 *
 * 【典型场景】
 *   枚举值反射处理、配置枚举转换器、JSON 序列化。
 *
 * 【注意事项】
 *   带常量特定类体的枚举常量，其 getClass() 是匿名子类，isEnum() 为 false，此时应取 getSuperclass()。
 *
 * 【演示文件】
 *     Api26_isEnum.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api26_isEnum {

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 26：isEnum ==========");
        System.out.println("Thread.State.class → " + Thread.State.class.isEnum());
        enum Color { RED, GREEN }
        System.out.println("Color.class        → " + Color.class.isEnum());
        System.out.println("Color.RED 的类     → " + Color.RED.getClass());
        System.out.println("Color.RED.getClass().isEnum() → " + Color.RED.getClass().isEnum());
        enum WithBody {
            A { public String say() { return "A"; } }, B;
            public String say() { return "B"; }
        }
        System.out.println("带类体的常量 A：isEnum=" + WithBody.A.getClass().isEnum()
                + "，父类=" + WithBody.A.getClass().getSuperclass());
    }
}
