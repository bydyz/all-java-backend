package org.rc.apiCollect.javafxApi.util.Builder.api_collect;

import javafx.util.Builder;

/**
 * 知识点：Builder 统一启动入口（Launcher）
 *
 * Builder 是构建器接口，本入口演示它的核心方法 build()。
 */
public class BuilderLauncher {
    public static void main(String[] args) {
        System.out.println("=== JavaFX Builder 演示 ===");

        // Builder 只有一个方法 build()，可用 lambda 实现
        Builder<String> greeting = () -> "Hello, Builder!";
        String result = greeting.build();
        System.out.println("build() = " + result);

        System.out.println("=== 演示结束 ===");
    }
}
