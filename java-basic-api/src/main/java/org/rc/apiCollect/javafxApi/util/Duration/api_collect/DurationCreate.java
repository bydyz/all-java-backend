package org.rc.apiCollect.javafxApi.util.Duration.api_collect;

import javafx.util.Duration;

/**
 * 知识点：Duration 的构造 —— 静态工厂与 valueOf
 *
 * 推荐用 millis/seconds/minutes/hours 静态工厂；
 * valueOf(String) 可解析带后缀的字符串（ms/s/m/h）。
 */
public class DurationCreate {
    public static void main(String[] args) {
        Duration d1 = Duration.millis(500);
        Duration d2 = Duration.seconds(1.5);
        Duration d3 = Duration.minutes(2);
        Duration d4 = Duration.hours(1);
        Duration d5 = new Duration(1000);          // 构造器：毫秒
        Duration d6 = Duration.valueOf("1.5s");    // 字符串解析
        Duration d7 = Duration.valueOf("500ms");

        System.out.println("500ms = " + d1);
        System.out.println("1.5s  = " + d2);
        System.out.println("2m    = " + d3);
        System.out.println("1h    = " + d4);
        System.out.println("new Duration(1000) = " + d5);
        System.out.println("valueOf(1.5s) = " + d6);
        System.out.println("valueOf(500ms) = " + d7);

        /* ===== 运行结果（示例）=====
         * 500ms = 500.0ms
         * 1.5s  = 1.5s
         * 2m    = 2m
         * 1h    = 1h
         * new Duration(1000) = 1.0s
         * valueOf(1.5s) = 1.5s
         * valueOf(500ms) = 500.0ms
         */
    }
}
