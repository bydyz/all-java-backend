package org.rc.apiCollect.javafxApi.scene.control.Button.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Button.getText() —— 获取按钮文字
 *
 * getText() 返回按钮当前显示的文字（String）。
 */
public class GetText {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Button btn = new Button("我是按钮");
            Label label = new Label("点击下方按钮读取文字");

            btn.setOnAction(e -> {
                String text = btn.getText();
                label.setText("getText() = " + text);
                System.out.println("按钮文字: " + text);
            });

            primaryStage.setTitle("GetText 示例");
            primaryStage.setScene(new Scene(new VBox(10, btn, label), 320, 140));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击按钮，标签显示“getText() = 我是按钮”。
             */
        }
    }
}
