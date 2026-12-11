package org.rc.apiCollect.javafxApi.util.Callback.api_collect;

import javafx.util.Callback;

/**
 * 知识点：Callback 统一启动入口（Launcher）
 *
 * 汇总演示 Callback 的 lambda / 实现类写法（纯控制台，无需 GUI）。
 */
public class CallbackLauncher {
    public static void main(String[] args) {
        System.out.println("=== JavaFX Callback 演示 ===");

        Callback<String, Integer> length = s -> s.length();
        System.out.println("call(\"JavaFX\") = " + length.call("JavaFX"));

        Callback<Double, Double> half = n -> n / 2;
        System.out.println("call(9.0) = " + half.call(9.0));

        System.out.println("=== 演示结束 ===");
    }
}
