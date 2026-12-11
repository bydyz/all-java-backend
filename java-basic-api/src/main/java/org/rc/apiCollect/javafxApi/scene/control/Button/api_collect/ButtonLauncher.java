package org.rc.apiCollect.javafxApi.scene.control.Button.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Button 统一启动入口（Launcher）
 *
 * 综合演示按钮的文字、点击回调、禁用状态、样式等常用能力。
 */
public class ButtonLauncher {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label status = new Label("状态: 就绪");

            Button click = new Button("点我");
            click.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
            click.setOnAction(e -> status.setText("状态: 已点击"));

            Button disable = new Button("禁用/启用上面的按钮");
            disable.setOnAction(e -> {
                click.setDisable(!click.isDisabled());
                status.setText("状态: " + (click.isDisabled() ? "已禁用" : "已启用"));
            });

            primaryStage.setTitle("Button Launcher");
            primaryStage.setScene(new Scene(new VBox(10, click, disable, status), 320, 180));
            primaryStage.show();
        }
    }
}
