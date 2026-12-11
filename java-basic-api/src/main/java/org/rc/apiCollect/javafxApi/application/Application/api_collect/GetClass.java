package org.rc.apiCollect.javafxApi.application.Application.api_collect;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * 知识点：Application 实例的 getClass() —— 获取运行时应用类
 *
 * Application 实例本身是普通对象，可用 getClass() 拿到实际的应用类。
 * 这里演示如何在生命周期回调中访问当前 Application 实例的信息。
 */
public class GetClass {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {
        @Override
        public void start(Stage primaryStage) {
            // this 就是 Application 实例
            Class<?> appClass = this.getClass();
            System.out.println("应用类: " + appClass.getName());
            System.out.println("父类: " + appClass.getSuperclass().getName());

            primaryStage.setTitle("GetClass 示例");
            primaryStage.setScene(new Scene(
                    new Label("应用类: " + appClass.getSimpleName()), 320, 120));
            primaryStage.show();

            /* ===== 运行结果（示例）=====
             * 应用类: org.rc.apiCollect.javafxApi.application.Application.api_collect.GetClass$App
             * 父类: javafx.application.Application
             */
        }
    }
}
