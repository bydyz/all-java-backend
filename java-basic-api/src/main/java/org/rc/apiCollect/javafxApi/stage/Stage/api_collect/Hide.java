package org.rc.apiCollect.javafxApi.stage.Stage.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Stage.hide() —— 隐藏窗口
 *
 * hide() 让窗口不可见，但 Stage 对象依然存在，可再次 show()。
 * 注意：若隐藏的是最后一个窗口，应用会退出（除非设置 Platform.setImplicitExit(false)）。
 */
public class Hide {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Label label = new Label("点击按钮隐藏窗口");
            Button btn = new Button("隐藏");
            btn.setOnAction(e -> {
                primaryStage.hide(); // 隐藏主窗口 → 应用退出
            });

            primaryStage.setTitle("Hide 示例");
            primaryStage.setScene(new Scene(new VBox(10, label, btn), 300, 130));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击“隐藏”按钮后主窗口消失，应用随之退出。
             */
        }
    }
}
