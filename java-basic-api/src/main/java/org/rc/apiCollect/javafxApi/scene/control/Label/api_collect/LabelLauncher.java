package org.rc.apiCollect.javafxApi.scene.control.Label.api_collect;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

/**
 * 知识点：Label 统一启动入口（Launcher）
 *
 * 综合演示 Label 的文字、图形、自动换行、对齐等常用能力。
 */
public class LabelLauncher {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label title = new Label("标签综合演示", new Circle(8, Color.CORNFLOWERBLUE));

            Label dynamic = new Label("点击下方按钮修改我的文字");
            Button btn = new Button("修改文字");
            btn.setOnAction(e -> dynamic.setText("文字已被修改 ✓"));

            Label wrapped = new Label("这是一段用于演示自动换行的较长文字，设置了 wrapText 和最大宽度后会折行显示。");
            wrapped.setWrapText(true);
            wrapped.setMaxWidth(260);
            wrapped.setAlignment(Pos.CENTER);

            VBox root = new VBox(10, title, dynamic, btn, wrapped);
            root.setAlignment(Pos.CENTER);

            primaryStage.setTitle("Label Launcher");
            primaryStage.setScene(new Scene(root, 320, 220));
            primaryStage.show();
        }
    }
}
