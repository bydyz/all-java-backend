package org.rc.apiCollect.javafxApi.scene.control.Button.api_collect;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

/**
 * 知识点：Button.setGraphic(Node) —— 给按钮加图形图标
 *
 * 按钮可显示一个任意 Node 作为图标（常用 ImageView、Shape）。
 * 这里用一个圆形 Shape 作为图标，无需外部图片资源。
 */
public class SetGraphic {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            // 用圆形作为图形图标
            Circle icon = new Circle(8, Color.CORNFLOWERBLUE);

            Button btn = new Button("带图标的按钮");
            btn.setGraphic(icon);

            VBox root = new VBox(10, btn);
            root.setAlignment(Pos.CENTER);

            primaryStage.setTitle("SetGraphic 示例");
            primaryStage.setScene(new Scene(root, 300, 130));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 按钮文字旁显示一个蓝色圆形图标。
             */
        }
    }
}
