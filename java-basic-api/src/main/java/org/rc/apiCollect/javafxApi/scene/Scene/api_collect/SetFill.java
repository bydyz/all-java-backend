package org.rc.apiCollect.javafxApi.scene.Scene.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * 知识点：Scene.setFill(Paint) —— 设置场景背景
 *
 * 支持纯色、web 颜色、渐变、图片等 Paint 类型。
 * 注意设置的是“场景背景”，不是某个控件的背景。
 */
public class SetFill {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            VBox root = new VBox(10, new Label("看背景颜色变化"));
            Button btn = new Button("切换背景色");
            root.getChildren().add(btn);

            Scene scene = new Scene(root, 320, 150);
            scene.setFill(Color.LIGHTBLUE); // 初始浅蓝色背景

            btn.setOnAction(e -> {
                // 在几个颜色间轮流切换
                Color cur = (Color) scene.getFill();
                scene.setFill(cur.equals(Color.LIGHTBLUE)
                        ? Color.web("#ffe0e0") : Color.LIGHTBLUE);
            });

            primaryStage.setTitle("SetFill 示例");
            primaryStage.setScene(scene);
            primaryStage.show();

            /* ===== 观察要点 =====
             * 初始背景为浅蓝色，点击按钮切换为浅红色，再点切回。
             */
        }
    }
}
