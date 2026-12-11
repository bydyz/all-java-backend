package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Stage.setIconified(boolean) —— 最小化/还原窗口
 *
 * setIconified(true) 把窗口最小化到任务栏，false 则还原。
 * 可用 isIconified() 查询当前是否最小化。
 */
public class SetIconified {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Button btn = new Button("最小化");
            btn.setOnAction(e -> {
                primaryStage.setIconified(true);
                System.out.println("已最小化: " + primaryStage.isIconified());
            });

            primaryStage.setTitle("SetIconified 示例");
            primaryStage.setScene(new Scene(
                    new VBox(10, new Label("点击按钮最小化到任务栏"), btn), 320, 130));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击按钮窗口最小化到任务栏，从任务栏可还原。
             */
        }
    }
}
