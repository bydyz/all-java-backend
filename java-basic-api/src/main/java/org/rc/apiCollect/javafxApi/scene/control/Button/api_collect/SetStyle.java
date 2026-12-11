package org.rc.apiCollect.javafxApi.scene.control.Button.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Button.setStyle() —— 用 CSS 美化按钮
 *
 * JavaFX 使用 -fx- 前缀的 CSS 属性。可用 setStyle 内联设置，
 * 也可通过 Scene.getStylesheets() 加载外部样式表统一设置。
 */
public class SetStyle {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Button green = new Button("绿色按钮");
            green.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");

            Button rounded = new Button("圆角按钮");
            rounded.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; "
                    + "-fx-background-radius: 20; -fx-padding: 8 20;");

            VBox root = new VBox(12, green, rounded);

            primaryStage.setTitle("SetStyle 示例");
            primaryStage.setScene(new Scene(root, 300, 160));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 两个按钮分别呈现绿色和蓝色圆角样式。
             */
        }
    }
}
