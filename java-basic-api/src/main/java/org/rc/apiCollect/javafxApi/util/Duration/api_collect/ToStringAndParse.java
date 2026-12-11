package org.rc.apiCollect.javafxApi.util.Duration.api_collect;

import javafx.util.Duration;

/**
 * 知识点：toString() / valueOf() —— 时长的文本表示与解析
 *
 * toString 把时长格式化为可读字符串（如 90s → "1m30s"）；
 * valueOf 是它的逆操作，解析带后缀的字符串。
 */
public class ToStringAndParse {
    public static void main(String[] args) {
        Duration[] samples = {
                Duration.millis(500),
                Duration.seconds(90),
                Duration.minutes(2),
                Duration.hours(1.5)
        };

        for (Duration d : samples) {
            String text = d.toString();
            Duration back = Duration.valueOf(text); // 解析回来
            System.out.println(d.toMillis() + "ms -> \"" + text + "\" -> "
                    + back.toMillis() + "ms");
        }

        /* ===== 运行结果（示例）=====
         * 500.0ms -> "500.0ms" -> 500.0ms
         * 90000.0ms -> "1m30s" -> 90000.0ms
         * 120000.0ms -> "2m" -> 120000.0ms
         * 5400000.0ms -> "1h30m" -> 5400000.0ms
         */
    }
}
