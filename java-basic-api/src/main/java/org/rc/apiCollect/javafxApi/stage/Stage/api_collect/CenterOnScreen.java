package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：Stage.centerOnScreen() —— 窗口居中
 *
 * 把窗口移动到屏幕中央。应在 show() 之后调用，因为需要先知道窗口的实际尺寸。
 */
public class CenterOnScreen {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setTitle("CenterOnScreen 示例");
            primaryStage.setScene(new Scene(new Label("我在屏幕中央"), 300, 150));
            primaryStage.show();           // 先显示，才知道尺寸
            primaryStage.centerOnScreen(); // 再居中

            System.out.println("窗口已居中显示");
            /* ===== 观察要点 =====
             * 窗口出现在屏幕正中央。
             * 若把 centerOnScreen() 放到 show() 之前，居中可能不准。
             */
        }
    }
}
