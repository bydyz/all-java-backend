package org.rc.apiCollect.javafxApi.util.Duration.api_collect;

import javafx.util.Duration;

/**
 * 知识点：add/subtract/multiply/divide/negate —— 时长运算
 *
 * 所有运算都返回新的 Duration 对象，原对象不变（不可变设计）。
 */
public class AddSubtract {
    public static void main(String[] args) {
        Duration a = Duration.seconds(1);
        Duration b = Duration.millis(500);

        System.out.println("a        = " + a);
        System.out.println("a + b    = " + a.add(b));
        System.out.println("a - b    = " + a.subtract(b));
        System.out.println("a * 2    = " + a.multiply(2));
        System.out.println("a / 2    = " + a.divide(2));
        System.out.println("a + a    = " + a.multiply(Duration.valueOf("2")));
        System.out.println("-a       = " + a.negate());
        System.out.println("a 仍是   = " + a + "（不可变，未被修改）");

        /* ===== 运行结果（示例）=====
         * a        = 1.0s
         * a + b    = 1.5s
         * a - b    = 500.0ms
         * a * 2    = 2.0s
         * a / 2    = 500.0ms
         * a + a    = 2.0s
         * -a       = -1.0s
         * a 仍是   = 1.0s（不可变，未被修改）
         */
    }
}
