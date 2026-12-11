package org.rc.apiCollect.javafxApi.util.Callback.api_collect;

import javafx.util.Callback;

/**
 * 知识点：Callback 的 lambda 实现
 *
 * Callback<P,R> 只有一个方法 R call(P)，是函数式接口，可用 lambda 直接实现。
 */
public class CallbackLambda {
    public static void main(String[] args) {
        // 输入 String，返回其长度
        Callback<String, Integer> length = s -> s.length();
        System.out.println("hello 长度 = " + length.call("hello"));

        // 输入整数，返回它的平方
        Callback<Integer, Integer> square = n -> n * n;
        System.out.println("5 的平方 = " + square.call(5));

        /* ===== 运行结果 =====
         * hello 长度 = 5
         * 5 的平方 = 25
         */
    }
}
