package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：ordinal() —— 返回常量声明序号，从 0 开始。
 *
 * 插入、删除或重排常量会改变序号，因此绝不能用于持久化存储或跨系统协议编号；
 * 业务编号应自定义 code 字段并配合 fromCode() 反查。
 */
public class OrdinalMethod {

    enum Before {
        SMALL, LARGE
    }

    enum After {
        SMALL, TINY, LARGE // 中间插入一个常量
    }

    public static void main(String[] args) {
        System.out.println("Before.SMALL=" + Before.SMALL.ordinal()
                + ", Before.LARGE=" + Before.LARGE.ordinal()); // 0, 1

        System.out.println("After.SMALL=" + After.SMALL.ordinal()
                + ", After.TINY=" + After.TINY.ordinal()
                + ", After.LARGE=" + After.LARGE.ordinal()); // 0, 1, 2

        // LARGE 的 ordinal 从 1 变成 2 —— 这正是不能用 ordinal 持久化的原因
    }
}


/*
 * ===== 运行结果 =====
 * Before.SMALL=0, Before.LARGE=1
 * After.SMALL=0, After.TINY=1, After.LARGE=2
 */
