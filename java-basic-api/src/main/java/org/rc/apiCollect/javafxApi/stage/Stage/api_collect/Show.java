package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：Stage.show() —— 显示窗口
 *
 * show() 让窗口可见。调用前必须已通过 setScene() 设置场景，否则抛异常。
 * 它是 start() 中搭建完界面后的最后一步。
 */
public class Show {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setTitle("Show 示例");
            primaryStage.setScene(new Scene(new Label("窗口已显示"), 300, 120));

            System.out.println("调用 show() 之前，窗口不可见");
            primaryStage.show();
            System.out.println("调用 show() 之后，窗口可见");

            /* ===== 观察要点 =====
             * 1. 只有调用 show() 后窗口才出现
             * 2. 控制台输出两行，中间窗口弹出
             */
        }
    }
}
