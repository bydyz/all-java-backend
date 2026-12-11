package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：nextInt(int bound) —— 返回 [0, bound) 的整数
 *
 * 最常用方法，左闭右开。bound <= 0 会抛 IllegalArgumentException。
 */
public class NextIntBound {
    public static void main(String[] args) {
        Random random = new Random(1);

        int v = random.nextInt(10);        // 0 ~ 9
        int dice = random.nextInt(6) + 1;  // 掷骰子 1 ~ 6
        System.out.println("0~9: " + v);
        System.out.println("骰子 1~6: " + dice);

        // random.nextInt(0); // 抛 IllegalArgumentException: bound must be positive

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 0~9: 5
         * 骰子 1~6: 5
         */
    }
}
