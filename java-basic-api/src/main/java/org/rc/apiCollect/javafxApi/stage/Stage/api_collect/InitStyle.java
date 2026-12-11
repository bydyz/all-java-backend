package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * 知识点：Stage.initStyle(StageStyle) —— 设置窗口样式
 *
 * 可选样式：DECORATED（默认带边框）、UNDECORATED（无边框）、
 * TRANSPARENT（透明）、UTILITY（工具窗）、UNIFIED。
 * 关键约束：initStyle() 必须在 show() 之前调用，否则抛 IllegalStateException。
 */
public class InitStyle {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            // 必须在 show() 之前设置样式
            primaryStage.initStyle(StageStyle.UNDECORATED);

            Button close = new Button("关闭（无边框窗口没有 X 按钮）");
            close.setOnAction(e -> primaryStage.close());

            primaryStage.setTitle("InitStyle 示例");
            primaryStage.setScene(new Scene(
                    new VBox(10, new Label("这是一个无边框窗口"), close), 320, 140));
            primaryStage.show();

            // primaryStage.initStyle(StageStyle.DECORATED); // 放到 show() 之后会抛异常

            /* ===== 观察要点 =====
             * 窗口没有标题栏和边框，只能点击按钮关闭。
             */
        }
    }
}
