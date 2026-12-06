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
 * Class 对象 API 第 60 个：getEnclosingConstructor
 * 分类：G. 声明边界 / 嵌套 / 封闭
 * ============================================================================
 *
 * 【方法签名】
 *     public Constructor<?> getEnclosingConstructor()
 *
 * 【作用】
 *   若当前类是定义在构造器内部的局部类/匿名类，返回该构造器；否则返回 null。
 *
 * 【返回值 / 语义】
 *   构造器内声明的局部类 → Constructor 对象；方法内声明 → null。
 *
 * 【典型场景】
 *   与 getEnclosingMethod() 配合，完整判断局部类的声明上下文。
 *
 * 【注意事项】
 *   成员类返回 null；要注意局部类捕获构造器作用域变量时编译器可能生成合成字段。
 *
 * 【演示文件】
 *     Api60_getEnclosingConstructor.java —— 直接运行 main 方法即可看到全部演示输出
 */
@SuppressWarnings({"deprecation", "rawtypes", "unchecked"})
public class Api60_getEnclosingConstructor {

    // ===== 本示例专用的辅助类型 =====
    /** 在构造器内部定义局部类，便于演示 getEnclosingConstructor */
    static class Holder {
        Class<?> captured;
        Holder() {
            class CtorLocal {}
            captured = CtorLocal.class;
        }
    }
    static Class<?> createLocalClass() {
        class MethodLocal {}
        return MethodLocal.class;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("========== Class API 60：getEnclosingConstructor ==========");
        Class<?> localInCtor = new Holder().captured;
        Constructor<?> ctor = localInCtor.getEnclosingConstructor();
        System.out.println("局部类 → " + localInCtor.getName());
        System.out.println("所在构造器 → " + ctor);
        System.out.println("构造器参数个数 → " + (ctor == null ? "null" : ctor.getParameterCount()));
        System.out.println("方法内局部类 → " + createLocalClass().getEnclosingConstructor());
    }
}
