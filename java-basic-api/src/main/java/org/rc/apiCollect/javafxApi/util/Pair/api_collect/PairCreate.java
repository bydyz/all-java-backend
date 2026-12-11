package org.rc.apiCollect.javafxApi.util.Pair.api_collect;

import javafx.util.Pair;

/**
 * 知识点：Pair 的构造与 getKey/getValue —— 创建并读取键值对
 *
 * 构造器：new Pair<>(key, value)，泛型 K、V 可为任意引用类型。
 * Pair 不可变：构造后 key/value 不能再改。
 */
public class PairCreate {
    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("age", 18);

        System.out.println("key   = " + p.getKey());
        System.out.println("value = " + p.getValue());
        System.out.println("toString = " + p);

        /* ===== 运行结果 =====
         * key   = age
         * value = 18
         * toString = age=18
         */
    }
}
