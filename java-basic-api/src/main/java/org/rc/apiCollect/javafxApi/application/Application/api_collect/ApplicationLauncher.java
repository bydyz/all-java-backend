package org.rc.apiCollect.javafxApi.application.Application.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Application 统一启动入口（Launcher）
 *
 * 本类是 application/Application 包的统一启动演示：
 * 展示一个完整的 Application 生命周期（构造 → init → start → stop），
 * 并验证各回调运行在哪个线程。
 *
 * 运行方式：直接运行本类的 main 方法。
 */
public class ApplicationLauncher {
    public static void main(String[] args) {
        System.out.println("=== JavaFX Application 生命周期演示 ===");
        Application.launch(LifeCycleApp.class, args);
        System.out.println("=== 应用结束 ===");
    }

    /** 完整的生命周期应用 */
    public static class LifeCycleApp extends Application {
        public LifeCycleApp() {
            System.out.println("[1] 构造器: " + Thread.currentThread().getName());
        }

        @Override
        public void init() throws Exception {
            System.out.println("[2] init(): " + Thread.currentThread().getName());
        }

        @Override
        public void start(Stage primaryStage) {
            System.out.println("[3] start(): " + Thread.currentThread().getName());
            VBox root = new VBox(10,
                    new Label("完整生命周期演示"),
                    new Label("关闭窗口观察 stop() 输出"));
            primaryStage.setTitle("Application Launcher");
            primaryStage.setScene(new Scene(root, 320, 140));
            primaryStage.show();
        }

        @Override
        public void stop() throws Exception {
            System.out.println("[4] stop(): " + Thread.currentThread().getName());
        }
    }
}
