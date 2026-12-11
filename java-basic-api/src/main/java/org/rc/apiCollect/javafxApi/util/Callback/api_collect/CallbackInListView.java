package org.rc.apiCollect.javafxApi.util.Callback.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.util.Callback;

/**
 * 知识点：Callback 在 ListView cellFactory 中的实际用途
 *
 * ListView.setCellFactory 接受 Callback<ListView<T>, ListCell<T>>，
 * 由它为每个列表项创建定制的单元格。这是 Callback 最经典的场景。
 */
public class CallbackInListView {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            ListView<String> list = new ListView<>();
            list.getItems().addAll("苹果", "香蕉", "橙子");

            // cellFactory 是一个 Callback：输入 ListView，输出定制的 ListCell
            Callback<ListView<String>, ListCell<String>> factory = lv -> new ListCell<String>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty ? null : "★ " + item); // 每项加星号
                }
            };
            list.setCellFactory(factory);

            primaryStage.setTitle("CallbackInListView 示例");
            primaryStage.setScene(new Scene(list, 200, 180));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 列表每一项都显示“★ 苹果”“★ 香蕉”……
             * —— 说明 cellFactory 这个 Callback 为每个单元格生效。
             */
        }
    }
}
