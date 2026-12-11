package org.rc.apiCollect.javafxApi.application.Application.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：stop() —— 应用退出时的清理钩子
 *
 * 当所有窗口关闭、应用即将退出时调用，运行在 JavaFX 应用线程。
 * 适合释放资源：关闭数据库连接、保存状态、写日志等。
 */
public class Stop {
    public static void main(String[] args) {
        System.out.println("main: 启动应用");
        Application.launch(App.class, args);
        System.out.println("main: 应用已退出");
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setTitle("Stop 示例");
            primaryStage.setScene(new Scene(new Label("关闭窗口观察 stop()"), 320, 120));
            primaryStage.show();
        }

        @Override
        public void stop() throws Exception {
            System.out.println("stop() 被调用，线程: " + Thread.currentThread().getName());
            System.out.println("在这里释放资源（如关闭连接）");

            /* ===== 观察要点 =====
             * 关闭窗口后，控制台依次输出：
             * stop() 被调用，线程: JavaFX Application Thread
             * 在这里释放资源（如关闭连接）
             * main: 应用已退出
             */
        }
    }
}
