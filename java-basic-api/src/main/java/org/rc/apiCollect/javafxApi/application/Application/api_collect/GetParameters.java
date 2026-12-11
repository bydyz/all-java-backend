package org.rc.apiCollect.javafxApi.application.Application.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：getParameters() —— 获取命令行参数
 *
 * 返回 Parameters 对象，可读取三类参数：
 * - getNamed()   : --name=value 形式的命名参数（需 JavaFX 特定启动语法）
 * - getUnnamed() : 普通参数
 * - getRaw()     : 全部原始参数
 */
public class GetParameters {
    public static void main(String[] args) {
        // 传入几个测试参数
        Application.launch(App.class, "hello", "world");
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Application.Parameters params = getParameters();
            System.out.println("命名参数: " + params.getNamed());
            System.out.println("未命名参数: " + params.getUnnamed());
            System.out.println("原始参数: " + params.getRaw());

            primaryStage.setTitle("GetParameters 示例");
            primaryStage.setScene(new Scene(
                    new Label("参数: " + params.getUnnamed()), 300, 120));
            primaryStage.show();

            /* ===== 运行结果（示例）=====
             * 命名参数: {}
             * 未命名参数: [hello, world]
             * 原始参数: [hello, world]
             */
        }
    }
}
