package org.rc.apiCollect.javafxApi.scene.Scene.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 知识点：Scene 的构造 —— 用根节点创建场景
 *
 * 最常用构造器：new Scene(Parent root, double width, double height)
 * root 是场景图的根，所有 UI 节点都挂在它下面。
 */
public class SceneInit {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            // 根节点：一个栈面板，里面放一个标签
            StackPane root = new StackPane(new Label("场景已创建"));

            // 用根节点 + 宽高创建场景
            Scene scene = new Scene(root, 320, 150);
            System.out.println("场景尺寸: " + scene.getWidth() + " x " + scene.getHeight());

            primaryStage.setTitle("SceneInit 示例");
            primaryStage.setScene(scene);
            primaryStage.show();

            /* ===== 运行结果（示例）=====
             * 场景尺寸: 320.0 x 150.0
             */
        }
    }
}
