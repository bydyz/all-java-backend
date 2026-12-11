package org.rc.apiCollect.javafxApi.scene.control.Button.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Button 的构造
 *
 * 常用构造器：new Button() 无文字；new Button("文字") 带文字。
 */
public class ButtonInit {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Button b1 = new Button();
            b1.setText("构造后设置文字");
            Button b2 = new Button("构造时带文字");

            VBox root = new VBox(10, b1, b2);
            primaryStage.setTitle("ButtonInit 示例");
            primaryStage.setScene(new Scene(root, 300, 140));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 展示两个按钮，文字分别由构造时和构造后设置。
             */
        }
    }
}
