package org.rc.apiCollect.javafxApi.util.StringConverter.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.StringConverter;

/**
 * 知识点：StringConverter 在 Spinner 中的实际用途
 *
 * Spinner（数字微调框）的 SpinnerValueFactory 用 StringConverter
 * 把数值转成显示文字。这里自定义一个"带 ¥ 前缀"的金额转换器。
 */
public class ConverterInSpinner {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            SpinnerValueFactory.IntegerSpinnerValueFactory factory =
                    new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 1000, 100, 50);

            // 设置转换器：显示时加 ¥ 前缀，解析时去掉
            factory.setConverter(new StringConverter<Integer>() {
                @Override
                public String toString(Integer value) {
                    return "¥ " + value;
                }

                @Override
                public Integer fromString(String text) {
                    return Integer.parseInt(text.replace("¥", "").trim());
                }
            });

            Spinner<Integer> spinner = new Spinner<>(factory);
            spinner.setEditable(true); // 可编辑时才需要 fromString

            primaryStage.setTitle("ConverterInSpinner 示例");
            primaryStage.setScene(new Scene(new VBox(10, spinner), 250, 120));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 微调框显示“¥ 100”“¥ 150”……
             * —— 说明 StringConverter.toString 生效。
             */
        }
    }
}
