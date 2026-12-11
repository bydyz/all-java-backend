package org.rc.apiCollect.javafxApi.util.Duration.api_collect;

import javafx.util.Duration;

/**
 * 知识点：Duration 统一启动入口（Launcher）
 *
 * Duration 是纯时长数据类，无需 GUI。本入口汇总演示：
 * 构造、单位转换、算术运算、比较与文本表示。
 */
public class DurationLauncher {
    public static void main(String[] args) {
        System.out.println("=== JavaFX Duration 演示 ===");

        Duration d = Duration.seconds(90);
        System.out.println("构造: " + d + " = " + d.toMillis() + "ms = " + d.toMinutes() + "min");

        System.out.println("加 10s: " + d.add(Duration.seconds(10)));
        System.out.println("乘 2  : " + d.multiply(2));
        System.out.println("大于 1min: " + d.greaterThan(Duration.minutes(1)));
        System.out.println("文本表示: " + d);
        System.out.println("解析回来: " + Duration.valueOf(d.toString()).toMillis() + "ms");

        System.out.println("=== 演示结束 ===");
    }
}
