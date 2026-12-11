package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：name() —— Enum 的 final 方法，返回源码中声明的常量名。
 *
 * 该名字在编译期固定，不受 toString() 重写影响，
 * 适合作为日志、序列化、协议中稳定的标识。
 */
public class NameMethod {

    enum Status {
        PENDING("待处理"),
        DONE("完成");

        private final String label;

        Status(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    public static void main(String[] args) {
        for (Status s : Status.values()) {
            System.out.println("name=" + s.name() + " , toString=" + s);
        }
        // name=PENDING , toString=待处理
        // name=DONE    , toString=完成
    }
}


/*
 * ===== 运行结果 =====
 * name=PENDING , toString=待处理
 * name=DONE , toString=完成
 */
