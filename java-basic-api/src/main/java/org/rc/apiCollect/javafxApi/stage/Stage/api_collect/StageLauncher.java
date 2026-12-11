package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Stage 统一启动入口（Launcher）
 *
 * 综合演示 Stage 的常用属性：标题、尺寸、位置、居中、不可调整大小，
 * 以及打开一个由开发者自己创建、带 owner 的子窗口（二级 Stage）。
 */
public class StageLauncher {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Button openChild = new Button("打开子窗口");
            openChild.setOnAction(e -> openChildStage(primaryStage));

            primaryStage.setTitle("Stage Launcher - 主窗口");
            primaryStage.setScene(new Scene(
                    new VBox(10,
                            new Label("演示 Stage 的常用属性"),
                            openChild), 360, 180));
            primaryStage.setResizable(true);
            primaryStage.show();
            primaryStage.centerOnScreen();
        }

        /** 创建一个属于自己的二级窗口 */
        private void openChildStage(Stage owner) {
            Stage child = new Stage();
            child.initOwner(owner); // 必须在 show() 之前
            child.setTitle("子窗口");
            child.setScene(new Scene(new Label("我是二级 Stage"), 240, 120));
            child.show();
        }
    }
}
