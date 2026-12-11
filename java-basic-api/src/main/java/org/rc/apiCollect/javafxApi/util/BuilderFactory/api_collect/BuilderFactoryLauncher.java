package org.rc.apiCollect.javafxApi.util.BuilderFactory.api_collect;

import javafx.util.Builder;
import javafx.util.BuilderFactory;

/**
 * 知识点：BuilderFactory 统一启动入口（Launcher）
 *
 * 汇总演示工厂按类型返回 Builder 的核心方法 getBuilder(Class)。
 */
public class BuilderFactoryLauncher {
    public static void main(String[] args) {
        System.out.println("=== JavaFX BuilderFactory 演示 ===");

        BuilderFactory factory = type -> {
            if (type == Integer.class) {
                return (Builder<Integer>) () -> 42; // 为 Integer 类型提供构建器
            }
            return null;
        };

        Builder<?> b = factory.getBuilder(Integer.class);
        System.out.println("Integer 的 Builder 构建结果 = " + (b == null ? "null" : b.build()));

        System.out.println("=== 演示结束 ===");
    }
}
