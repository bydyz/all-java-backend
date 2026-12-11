package org.rc.apiCollect.javafxApi.scene.Scene.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Scene.addEventHandler() —— 在场景上监听事件
 *
 * Scene 是键盘事件的汇聚点，常在这里监听全局快捷键。
 * 语法：addEventHandler(EventType, EventHandler)
 */
public class AddEventHandler {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label label = new Label("按任意键试试");
            VBox root = new VBox(10, label);
            Scene scene = new Scene(root, 300, 130);

            // 在场景上监听按键按下事件
            scene.addEventHandler(KeyEvent.KEY_PRESSED, e -> {
                label.setText("按下了: " + e.getCode());
                System.out.println("按键: " + e.getCode());
            });

            primaryStage.setTitle("AddEventHandler 示例");
            primaryStage.setScene(scene);
            primaryStage.show();

            /* ===== 观察要点 =====
             * 窗口获得焦点后按任意键，标签和控制台显示按下的键。
             */
        }
    }
}
