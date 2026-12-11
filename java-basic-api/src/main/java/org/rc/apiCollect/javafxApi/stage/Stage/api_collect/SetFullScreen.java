package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Stage.setFullScreen(boolean) —— 全屏切换
 *
 * 切换窗口的全屏状态。全屏时标题栏和边框隐藏，按 Esc 可退出全屏。
 * 可用 isFullScreen() 查询当前状态。
 */
public class SetFullScreen {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Button btn = new Button("进入全屏");
            btn.setOnAction(e -> {
                boolean next = !primaryStage.isFullScreen();
                primaryStage.setFullScreen(next);
                btn.setText(next ? "退出全屏" : "进入全屏");
            });

            primaryStage.setTitle("SetFullScreen 示例");
            primaryStage.setScene(new Scene(
                    new VBox(10, new Label("点击按钮切换全屏，Esc 退出"), btn), 320, 140));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击按钮进入全屏，此时按 Esc 或再次点击按钮退出全屏。
             */
        }
    }
}
