package org.rc.apiCollect.javafxApi.scene.control.Label.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Label.setText() —— 动态修改标签文字
 *
 * Label 的文字是可观察属性，setText 后界面立即更新。
 */
public class SetText {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label label = new Label("原始文字");
            Button btn = new Button("改成新文字");
            btn.setOnAction(e -> label.setText("文字已更新 ✓"));

            primaryStage.setTitle("SetText 示例");
            primaryStage.setScene(new Scene(new VBox(10, label, btn), 280, 120));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击按钮，标签文字立即变成“文字已更新 ✓”。
             */
        }
    }
}
