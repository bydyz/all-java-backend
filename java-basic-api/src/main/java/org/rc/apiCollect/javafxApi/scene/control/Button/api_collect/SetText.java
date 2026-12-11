package org.rc.apiCollect.javafxApi.scene.control.Button.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Button.setText() / getText() —— 设置/获取按钮文字
 *
 * 按钮显示的文字可通过 setText 修改，getText 读取。
 */
public class SetText {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Button btn = new Button("原始文字");
            System.out.println("初始文字: " + btn.getText());

            btn.setOnAction(e -> btn.setText("文字已改变 (" + (System.currentTimeMillis() % 100) + ")"));

            primaryStage.setTitle("SetText 示例");
            primaryStage.setScene(new Scene(new VBox(10, btn), 300, 120));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击按钮，按钮文字每次变化。
             */
        }
    }
}
