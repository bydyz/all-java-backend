package org.rc.apiCollect.javafxApi.scene.control.Label.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Label 的构造
 *
 * 常用构造器：new Label() 空标签；new Label("文字") 带文字。
 */
public class LabelInit {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label l1 = new Label();
            l1.setText("构造后设置文字");
            Label l2 = new Label("构造时带文字");

            primaryStage.setTitle("LabelInit 示例");
            primaryStage.setScene(new Scene(new VBox(10, l1, l2), 300, 120));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 展示两个标签，文字分别由构造时和构造后设置。
             */
        }
    }
}
