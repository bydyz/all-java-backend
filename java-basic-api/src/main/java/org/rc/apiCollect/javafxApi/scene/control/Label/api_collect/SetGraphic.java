package org.rc.apiCollect.javafxApi.scene.control.Label.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 * 知识点：Label.setGraphic(Node) —— 给标签加图形
 *
 * 标签可显示一个任意 Node 作为图标，如图形 Shape、ImageView 等。
 */
public class SetGraphic {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Rectangle icon = new Rectangle(12, 12, Color.ORANGE);

            Label label = new Label("带图标的标签", icon);

            primaryStage.setTitle("SetGraphic 示例");
            primaryStage.setScene(new Scene(new VBox(10, label), 280, 120));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 标签文字前显示一个橙色方块图标。
             */
        }
    }
}
