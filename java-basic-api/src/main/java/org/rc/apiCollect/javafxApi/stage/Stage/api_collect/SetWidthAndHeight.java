package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：Stage.setWidth() / setHeight() —— 设置窗口尺寸
 *
 * 设置窗口的宽度和高度（像素）。注意：如果已设置 Scene，
 * Scene 的尺寸会随之调整；也可反过来由 Scene 尺寸决定窗口大小。
 */
public class SetWidthAndHeight {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setScene(new Scene(new Label("宽 600 × 高 400"), 300, 150));
            primaryStage.setWidth(600);
            primaryStage.setHeight(400);
            System.out.println("当前宽度: " + primaryStage.getWidth());
            System.out.println("当前高度: " + primaryStage.getHeight());

            primaryStage.setTitle("SetWidthAndHeight 示例");
            primaryStage.show();

            /* ===== 运行结果（示例）=====
             * 当前宽度: 600.0
             * 当前高度: 400.0
             * —— 窗口以 600x400 显示
             */
        }
    }
}
