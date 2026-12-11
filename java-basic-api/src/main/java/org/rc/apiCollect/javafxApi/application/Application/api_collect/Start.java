package org.rc.apiCollect.javafxApi.application.Application.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：start(Stage) —— 搭建界面的主战场
 *
 * start 是 Application 中唯一的抽象方法，必须重写。
 * 系统传入的 Stage 是主舞台（primaryStage），由 JavaFX 运行时创建。
 * start 运行在 JavaFX 应用线程，可安全操作 UI 节点。
 */
public class Start {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label label = new Label("还没点击");
            Button button = new Button("点我");

            // 按钮点击回调也运行在 JavaFX 应用线程，可直接改 UI
            button.setOnAction(e -> label.setText("已点击！"));

            VBox root = new VBox(10, label, button);
            primaryStage.setScene(new Scene(root, 250, 120));
            primaryStage.setTitle("Start 示例");
            primaryStage.show();

            /* ===== 观察要点 =====
             * 1. 窗口出现，展示一个标签和一个按钮
             * 2. 点击按钮，标签文字变为“已点击！”
             */
        }
    }
}
