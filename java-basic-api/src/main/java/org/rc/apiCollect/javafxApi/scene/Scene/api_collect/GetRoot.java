package org.rc.apiCollect.javafxApi.scene.Scene.api_collect;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 知识点：Scene.getRoot() —— 获取场景的根节点
 *
 * 根节点是场景图的根。通过它可以遍历/操作整个场景图。
 */
public class GetRoot {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            StackPane root = new StackPane(new Label("Hello"));
            Scene scene = new Scene(root, 300, 120);

            Parent got = scene.getRoot();
            System.out.println("根节点类型: " + got.getClass().getSimpleName());
            System.out.println("是否与创建时相同: " + (got == root));

            primaryStage.setTitle("GetRoot 示例");
            primaryStage.setScene(scene);
            primaryStage.show();

            /* ===== 运行结果（示例）=====
             * 根节点类型: StackPane
             * 是否与创建时相同: true
             */
        }
    }
}
