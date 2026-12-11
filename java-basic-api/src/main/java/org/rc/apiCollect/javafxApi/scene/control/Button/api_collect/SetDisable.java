package org.rc.apiCollect.javafxApi.scene.control.Button.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 知识点：Button.setDisable(boolean) —— 禁用/启用按钮
 *
 * 禁用后按钮变灰、不响应点击；isDisabled() 可查询状态。
 */
public class SetDisable {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            Button toggle = new Button("点击禁用下面的按钮");
            Button target = new Button("目标按钮");
            Label status = new Label("目标按钮: 启用");

            toggle.setOnAction(e -> {
                boolean disable = !target.isDisabled();
                target.setDisable(disable);
                status.setText("目标按钮: " + (disable ? "禁用" : "启用"));
            });

            primaryStage.setTitle("SetDisable 示例");
            primaryStage.setScene(new Scene(new VBox(10, toggle, target, status), 300, 160));
            primaryStage.show();

            /* ===== 观察要点 =====
             * 点击上方按钮切换目标按钮的禁用状态，禁用时目标变灰不可点。
             */
        }
    }
}
