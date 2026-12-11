package org.rc.apiCollect.javafxApi.application.Application.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：Application.launch() —— 启动 JavaFX 应用
 *
 * launch 是静态方法，负责创建 Application 实例并驱动生命周期。
 * JavaFX 11+ 推荐把 main 放在不继承 Application 的普通类中，
 * 通过 launch(App.class, args) 显式启动，避免 runtime components missing 错误。
 */
public class Launch {
    public static void main(String[] args) {
        System.out.println("准备启动 JavaFX 应用...");
        Application.launch(App.class, args);
        System.out.println("应用已退出（所有窗口关闭后 launch 才返回）");
    }

    /** 真正的 JavaFX 应用类 */
    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setTitle("Launch 示例");
            primaryStage.setScene(new Scene(new Label("应用已启动"), 300, 120));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 1. 窗口出现，标签显示“应用已启动”
             * 2. 关闭窗口后，main 中 launch() 之后的那行才会打印
             */
        }
    }
}
