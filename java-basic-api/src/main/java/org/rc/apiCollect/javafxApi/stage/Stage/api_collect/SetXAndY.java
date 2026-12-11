package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：Stage.setX() / setY() —— 设置窗口位置
 *
 * 设置窗口左上角在屏幕上的坐标（像素，屏幕左上角为 0,0）。
 * 常与 setWidth/setHeight 一起用于记忆窗口位置。
 */
public class SetXAndY {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setScene(new Scene(new Label("左上角 (100, 80)"), 300, 150));
            primaryStage.setX(100);
            primaryStage.setY(80);
            System.out.println("X: " + primaryStage.getX() + ", Y: " + primaryStage.getY());

            primaryStage.setTitle("SetXAndY 示例");
            primaryStage.show();

            /* ===== 运行结果（示例）=====
             * X: 100.0, Y: 80.0
             * —— 窗口出现在屏幕左上角起 (100,80) 的位置
             */
        }
    }
}
