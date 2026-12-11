package org.rc.apiCollect.javafxApi.scene.control.Label.api_collect;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Label.setAlignment(Pos) —— 文字对齐方式
 *
 * 设置文字在标签区域内的对齐位置。要看到效果，需让标签有富余空间
 * （如设置 setMaxWidth 让标签宽于文字）。
 */
public class SetAlignment {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label label = new Label("居中文字");
            label.setMaxWidth(Double.MAX_VALUE); // 撑满可用宽度
            label.setAlignment(Pos.CENTER);      // 文字居中

            Label right = new Label("右对齐文字");
            right.setMaxWidth(Double.MAX_VALUE);
            right.setAlignment(Pos.CENTER_RIGHT);

            VBox root = new VBox(10, label, right);

            primaryStage.setTitle("SetAlignment 示例");
            primaryStage.setScene(new Scene(root, 280, 130));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 第一行文字居中，第二行文字靠右。
             */
        }
    }
}
