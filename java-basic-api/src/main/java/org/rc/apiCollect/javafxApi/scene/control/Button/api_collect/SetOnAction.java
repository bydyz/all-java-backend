package org.rc.apiCollect.javafxApi.scene.control.Button.api_collect;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Button.setOnAction() —— 点击回调（最核心）
 *
 * 按钮被点击时触发，回调运行在 JavaFX 应用线程，可直接更新 UI。
 * Lambda 表达式是最常用的写法：btn.setOnAction(e -> {...});
 */
public class SetOnAction {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label countLabel = new Label("点击次数: 0");
            final int[] count = {0};

            Button btn = new Button("点我 +1");
            btn.setOnAction((ActionEvent e) -> {
                count[0]++;
                countLabel.setText("点击次数: " + count[0]);
            });

            primaryStage.setTitle("SetOnAction 示例");
            primaryStage.setScene(new Scene(new VBox(10, btn, countLabel), 280, 130));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 每点击一次按钮，计数加 1，标签实时更新。
             * —— 证明回调运行在 JavaFX 应用线程，可直接改 UI。
             */
        }
    }
}
