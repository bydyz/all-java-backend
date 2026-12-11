package org.rc.apiCollect.javafxApi.scene.Scene.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * 知识点：Scene 统一启动入口（Launcher）
 *
 * 综合演示 Scene 的核心能力：根节点、背景色、运行时切换根节点。
 */
public class SceneLauncher {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Button toSecond = new Button("切换到第二个场景根节点");
            StackPane first = new StackPane(new Label("第一个根节点"), toSecond);
            StackPane second = new StackPane(new Label("第二个根节点"));

            Scene scene = new Scene(first, 320, 160);
            scene.setFill(Color.web("#f5f5dc")); // 米色背景

            toSecond.setOnAction(e -> scene.setRoot(second));

            primaryStage.setTitle("Scene Launcher");
            primaryStage.setScene(scene);
            primaryStage.show();
        }
    }
}
