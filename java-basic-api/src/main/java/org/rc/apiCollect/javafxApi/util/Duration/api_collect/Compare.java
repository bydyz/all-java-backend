package org.rc.apiCollect.javafxApi.util.Duration.api_collect;

import javafx.util.Duration;

/**
 * 知识点：比较方法与特殊时长 —— lessThan/greaterThan/compareTo、INDEFINITE/UNKNOWN
 *
 * Duration 实现了 Comparable，提供丰富的比较方法；
 * 另有两个特殊常量 INDEFINITE（无限）与 UNKNOWN（未知）。
 */
public class Compare {
    public static void main(String[] args) {
        Duration shortD = Duration.millis(500);
        Duration longD = Duration.seconds(1);

        System.out.println("500ms < 1s  = " + shortD.lessThan(longD));
        System.out.println("500ms > 1s  = " + shortD.greaterThan(longD));
        System.out.println("500ms <= 1s = " + shortD.lessThanOrEqualTo(longD));
        System.out.println("1s >= 1s    = " + longD.greaterThanOrEqualTo(Duration.seconds(1)));
        System.out.println("compareTo   = " + shortD.compareTo(longD)); // 负数表示小于

        // 判断零：Duration 没有 isZero()，用 compareTo
        System.out.println("是否零时长 = " + (Duration.ZERO.compareTo(Duration.millis(0)) == 0));

        // 特殊状态
        System.out.println("INDEFINITE.isIndefinite = " + Duration.INDEFINITE.isIndefinite());
        System.out.println("UNKNOWN.isUnknown = " + Duration.UNKNOWN.isUnknown());

        /* ===== 运行结果（示例）=====
         * 500ms < 1s  = true
         * 500ms > 1s  = false
         * 500ms <= 1s = true
         * 1s >= 1s    = true
         * compareTo   = -1
         * 是否零时长  = true
         * INDEFINITE.isIndefinite = true
         * UNKNOWN.isUnknown = true
         */
    }
}
