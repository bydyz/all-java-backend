package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

/**
 * 知识点：Stage.close() —— 关闭窗口
 *
 * close() 关闭窗口并触发 onCloseRequest 事件。
 * 可通过设置 onCloseRequest 拦截关闭动作（如弹出确认框）。
 */
public class Close {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            // 拦截关闭请求
            primaryStage.setOnCloseRequest((WindowEvent e) -> {
                System.out.println("onCloseRequest 触发：可以拦截或确认退出");
                // e.consume(); // 取消注释可阻止窗口关闭
            });

            Button btn = new Button("关闭窗口");
            btn.setOnAction(e -> primaryStage.close());

            primaryStage.setTitle("Close 示例");
            primaryStage.setScene(new Scene(
                    new VBox(10, new Label("点击按钮或右上角关闭"), btn), 320, 130));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 关闭窗口（点按钮或点 X）都会触发 onCloseRequest，控制台打印提示。
             */
        }
    }
}
