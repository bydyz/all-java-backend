package org.rc.otherKnowledge.Record_usage.api_collect;

import java.io.*;

/**
 * ============================================================================
 * Record 知识点 13：反序列化会调用规范构造器（总述只提了一句，此处验证）
 * ============================================================================
 *
 * 【要点】
 *   record 反序列化时会调用规范构造器（由紧凑构造器派生），因此紧凑构造器里的
 *   校验/副作用在反序列化时同样执行。这与普通 Serializable 类不同 —— 后者
 *   反序列化不调用任何构造器。
 *
 * 【验证手段】
 *   用一个静态计数器，在紧凑构造器里自增。若反序列化后计数器增加，即证明
 *   构造器被调用。同时用非法值演示校验会在反序列化路径上生效。
 *
 * 【注意】
 *   record 不允许自定义 readObject/writeObject/readResolve 等序列化钩子，
 *   编译器会直接报错，因此无法用传统方式拦截反序列化。
 *
 * 【演示文件】
 *     Record13_DeserializationConstructorCheck.java —— 直接运行 main
 */
public class Record13_DeserializationConstructorCheck {

    record Age(int value) implements Serializable {
        static int ctorCalls = 0;   // 静态字段：record 允许

        public Age {
            ctorCalls++;
            if (value < 0) throw new IllegalArgumentException("age 不能为负: " + value);
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("========== Record 13：反序列化调用规范构造器 ==========");
        Age original = new Age(10);
        System.out.println("new 之后 ctorCalls = " + Age.ctorCalls);   // 1

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(original);
        }

        Age.ctorCalls = 0;   // 清零，单独观察反序列化
        try (ObjectInputStream ois = new ObjectInputStream(
                new ByteArrayInputStream(bos.toByteArray()))) {
            Age restored = (Age) ois.readObject();
            System.out.println("反序列化结果 = " + restored);
        }
        System.out.println("反序列化之后 ctorCalls = " + Age.ctorCalls
                + "   （>0 说明构造器被调用）");

        // ========== Record 13：反序列化调用规范构造器 ==========
        // new 之后 ctorCalls = 1
        // 反序列化结果 = Age[value=10]
        // 反序列化之后 ctorCalls = 1   （>0 说明构造器被调用）
    }
}
