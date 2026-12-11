package org.rc.apiCollect.javafxApi.scene.control.Label.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Label.setWrapText(boolean) —— 长文字自动换行
 *
 * wrapText=true 时，文字超出标签宽度会自动换行（默认 false）。
 * 通常配合 setMaxWidth() 限制宽度才能看到换行效果。
 */
public class SetWrapText {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            String longText = "这是一段很长的文字，用于演示 Label 的自动换行功能。"
                    + "当 wrapText 设置为 true 并且宽度受限时，文字会自动折行显示。";

            Label label = new Label(longText);
            label.setWrapText(true);
            label.setMaxWidth(220);

            primaryStage.setTitle("SetWrapText 示例");
            primaryStage.setScene(new Scene(new VBox(10, label), 280, 180));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 长文字在 220 像素宽度内自动折成多行显示。
             * 若把 setWrapText(true) 去掉，文字将不换行。
             */
        }
    }
}
