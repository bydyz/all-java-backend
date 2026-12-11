package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：Stage.setResizable(boolean) —— 是否允许用户调整窗口大小
 *
 * setResizable(false) 后窗口大小固定，标题栏的最大化按钮和边框拖拽缩放失效。
 */
public class SetResizable {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setTitle("SetResizable 示例（不可调整大小）");
            primaryStage.setScene(new Scene(new Label("试着拖动窗口边框，无法缩放"), 350, 150));
            primaryStage.setResizable(false); // 固定窗口大小
            primaryStage.show();

            /* ===== 观察要点 =====
             * 拖动窗口边框无法改变大小，最大化按钮通常也不可用。
             */
        }
    }
}
