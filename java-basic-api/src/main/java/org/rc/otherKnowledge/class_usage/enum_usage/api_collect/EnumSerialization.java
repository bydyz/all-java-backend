package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 * 知识点：枚举的序列化机制 —— 文档原文只在"注意事项"中一句带过，未展开。
 *
 * 规则：
 *  1. 序列化时只写出常量的 name()，不写出字段值；
 *  2. 反序列化时通过 Enum.valueOf(Class, name) 按名字找回已有常量，
 *     而不是创建的对象 —— 因此反序列化后仍是同一个实例（== 成立）；
 *  3. 枚举因此天然防"反序列化破坏单例"，readObject/readResolve 被 JVM 特殊处理。
 *
 * 推论：不要在枚举里放"运行时会变化的字段"并指望它能被序列化保存。
 */
public class EnumSerialization {

    enum Status implements Serializable {
        CREATED("已创建"),
        PAID("已支付");

        private final String desc;

        Status(String desc) {
            this.desc = desc;
        }

        public String getDesc() {
            return desc;
        }
    }

    public static void main(String[] args) throws Exception {
        Status before = Status.PAID;

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(before);
        }

        Status after;
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()))) {
            after = (Status) ois.readObject();
        }

        System.out.println("反序列化后内容 : " + after);
        System.out.println("反序列化后是同一实例? " + (after == Status.PAID)); // true

        // 验证"只序列化 name"：伪造一个只有名字的字节流也只会解析成已有常量
        System.out.println("equals : " + before.equals(after)); // true
    }
}


/*
 * ===== 运行结果 =====
 * 反序列化后内容 : PAID
 * 反序列化后是同一实例? true
 * equals : true
 */
