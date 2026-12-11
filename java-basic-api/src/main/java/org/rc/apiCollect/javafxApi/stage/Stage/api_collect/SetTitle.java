package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：Stage.setTitle(String) —— 设置窗口标题
 *
 * 设置标题栏显示的文字。可在窗口显示前后任意时刻调用。
 */
public class SetTitle {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setTitle("初始标题");
            primaryStage.setScene(new Scene(new Label("看标题栏"), 300, 120));
            primaryStage.show();

            // 显示后依然可以改标题
            primaryStage.setTitle("修改后的标题 ✓");

            /* ===== 观察要点 =====
             * 标题栏文字变为“修改后的标题 ✓”，说明显示后仍可修改。
             */
        }
    }
}
