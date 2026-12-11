package org.rc.apiCollect.javafxApi.application.Application.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：init() —— 初始化钩子
 *
 * init() 在构造器之后、start() 之前调用，运行在“启动线程”而非 JavaFX 应用线程。
 * 因此 init() 中不能创建/修改 UI 节点，否则抛 IllegalStateException。
 * 适合做不碰 UI 的准备工作：读配置、解析参数、连接数据库等。
 */
public class Init {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void init() throws Exception {
            System.out.println("init() 线程: " + Thread.currentThread().getName());
            System.out.println("init() 中做初始化（不要碰 UI）");
            // new Button(); // 取消注释会抛 IllegalStateException
        }

        @Override
        public void start(Stage primaryStage) {
            System.out.println("start() 线程: " + Thread.currentThread().getName());
            primaryStage.setTitle("Init 示例");
            primaryStage.setScene(new Scene(new Label("init() 已完成"), 300, 120));
            primaryStage.show();

            /* ===== 运行结果（线程名示例）=====
             * init() 线程: main
             * start() 线程: JavaFX Application Thread
             * —— 可见二者运行在不同线程上
             */
        }
    }
}
