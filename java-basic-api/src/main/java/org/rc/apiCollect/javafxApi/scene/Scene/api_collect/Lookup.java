package org.rc.apiCollect.javafxApi.scene.Scene.api_collect;

import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Scene.lookup(String) —— 按 CSS id 查找节点
 *
 * 语法：scene.lookup("#id")，返回 Node，需强制转换为具体类型。
 * 它在整个场景图中查找 id 匹配的第一个节点，依赖节点已设置 id。
 */
public class Lookup {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label label = new Label("等待查找");
            label.setId("myLabel"); // 设置 id 才能被 lookup 找到

            Button btn = new Button("查找并修改标签");
            btn.setOnAction(e -> {
                Node node = primaryStage.getScene().lookup("#myLabel");
                if (node instanceof Label) {
                    ((Label) node).setText("已被 lookup 找到并修改！");
                }
            });

            VBox root = new VBox(10, label, btn);
            primaryStage.setTitle("Lookup 示例");
            primaryStage.setScene(new Scene(root, 320, 140));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击按钮后，通过 lookup("#myLabel") 找到标签并修改其文字。
             */
        }
    }
}
