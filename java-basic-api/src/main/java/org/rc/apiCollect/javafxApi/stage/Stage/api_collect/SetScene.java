package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 知识点：Stage.setScene(Scene) —— 设置/切换场景
 *
 * 一个 Stage 同一时刻只有一个 Scene，但可随时用 setScene() 切换。
 * 常用于页面跳转：把不同界面做成不同 Scene，切换时直接替换。
 */
public class SetScene {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            // 第一个场景
            Button toB = new Button("去场景 B");
            Scene sceneA = new Scene(new StackPane(toB), 300, 150);

            // 第二个场景
            Button toA = new Button("回场景 A");
            Scene sceneB = new Scene(new StackPane(toA), 300, 150);

            toB.setOnAction(e -> primaryStage.setScene(sceneB));
            toA.setOnAction(e -> primaryStage.setScene(sceneA));

            primaryStage.setTitle("SetScene 示例");
            primaryStage.setScene(sceneA);
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击按钮在两个场景间切换，窗口尺寸随场景变化。
             */
        }
    }
}
