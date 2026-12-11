package org.rc.apiCollect.javafxApi.scene.Scene.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Scene.getWidth() / getHeight() —— 获取场景尺寸
 *
 * 返回场景当前的宽度和高度。这是只读属性，会随窗口缩放而变化。
 * 常用于布局计算或响应窗口大小变化。
 */
public class GetWidthAndHeight {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label sizeLabel = new Label("");
            VBox root = new VBox(10, sizeLabel, new Label("试着拖动窗口改变大小"));

            Scene scene = new Scene(root, 350, 160);
            sizeLabel.setText("初始尺寸: " + scene.getWidth() + " x " + scene.getHeight());

            // 监听窗口尺寸变化，实时更新显示
            primaryStage.widthProperty().addListener((obs, old, val) ->
                    sizeLabel.setText("当前尺寸: " + scene.getWidth() + " x " + scene.getHeight()));
            primaryStage.heightProperty().addListener((obs, old, val) ->
                    sizeLabel.setText("当前尺寸: " + scene.getWidth() + " x " + scene.getHeight()));

            primaryStage.setTitle("GetWidthAndHeight 示例");
            primaryStage.setScene(scene);
            primaryStage.show();

            /* ===== 观察要点 =====
             * 标签显示当前场景尺寸；拖动窗口缩放时数字实时变化。
             */
        }
    }
}
