package org.rc.otherKnowledge.Record_usage.api_collect;

import java.io.*;

/**
 * ============================================================================
 * Record 知识点 12：序列化与反序列化 round-trip（总述仅一行声明，此处补全）
 * ============================================================================
 *
 * 【要点】
 *   - record 只需 implements Serializable，其余由编译器生成的机制完成。
 *   - 序列化在 Java 17 走的是「基于组件」的序列化机制，不调用访问器也不调用
 *     普通字段读取，而是直接按组件序列化。
 *   - 反序列化时会调用规范构造器（紧凑构造器的校验会生效，见下一个知识点）。
 *   - record 不能自定义 writeObject / readObject / writeReplace 等序列化钩子
 *     （编译器会报错）。
 *
 * 【演示文件】
 *     Record12_SerializationRoundTrip.java —— 直接运行 main
 */
public class Record12_SerializationRoundTrip {

    record Person(String name, int age) implements Serializable {}

    public static void main(String[] args) throws Exception {
        System.out.println("========== Record 12：序列化 round-trip ==========");
        Person original = new Person("Alice", 20);

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(original);
        }
        byte[] bytes = bos.toByteArray();
        System.out.println("序列化字节数 = " + bytes.length);

        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bytes))) {
            Person restored = (Person) ois.readObject();
            System.out.println("反序列化结果 = " + restored);
            System.out.println("内容相等 = " + original.equals(restored));
        }

        // ========== Record 12：序列化 round-trip ==========
        // 序列化字节数 = 140
        // 反序列化结果 = Person[name=Alice, age=20]
        // 内容相等 = true
    }
}
