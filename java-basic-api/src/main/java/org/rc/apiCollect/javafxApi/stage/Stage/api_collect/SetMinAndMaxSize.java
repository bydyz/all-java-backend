package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：Stage.setMinWidth/MinHeight/MaxWidth/MaxHeight —— 尺寸限制
 *
 * 设置窗口可调整的最小/最大宽高。拖拽缩放时窗口尺寸会被限制在这个范围内。
 */
public class SetMinAndMaxSize {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setTitle("SetMinAndMaxSize 示例");
            primaryStage.setScene(new Scene(new Label("最小 300x200，最大 600x400"), 400, 300));

            primaryStage.setMinWidth(300);
            primaryStage.setMinHeight(200);
            primaryStage.setMaxWidth(600);
            primaryStage.setMaxHeight(400);
            primaryStage.show();

            /* ===== 观察要点 =====
             * 拖拽窗口缩放时，尺寸被限制在 300x200 ~ 600x400 之间。
             */
        }
    }
}
