package org.rc.apiCollect.javafxApi.scene.Scene.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 知识点：Scene.setRoot(Parent) —— 运行时整体替换根节点
 *
 * 根节点是场景图的根。用 setRoot() 可以在运行时整体换掉画面，
 * 相当于页面跳转（把不同界面做成不同 root，切换时直接替换）。
 */
public class SetRoot {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            // 画面 A
            Button toB = new Button("切换到画面 B");
            StackPane rootA = new StackPane(toB);

            // 画面 B
            Button toA = new Button("切回画面 A");
            StackPane rootB = new StackPane(new Label("这是画面 B"), toA);

            Scene scene = new Scene(rootA, 300, 150);
            toB.setOnAction(e -> scene.setRoot(rootB));
            toA.setOnAction(e -> scene.setRoot(rootA));

            primaryStage.setTitle("SetRoot 示例");
            primaryStage.setScene(scene);
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击按钮在两个画面间切换，实现“换页”效果。
             */
        }
    }
}
