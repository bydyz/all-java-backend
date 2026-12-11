package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：nextBoolean() —— 返回 true 或 false
 *
 * 底层基于 next(1) 取 1 个随机位，约各占一半概率。
 */
public class NextBoolean {
    public static void main(String[] args) {
        Random random = new Random(5);

        int trueCount = 0;
        for (int i = 0; i < 10; i++) {
            boolean b = random.nextBoolean();
            System.out.println(b);
            if (b) trueCount++;
        }
        System.out.println("true 出现次数: " + trueCount + " / 10");

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * true
         * false
         * false
         * true
         * false
         * true
         * false
         * true
         * false
         * false
         * true 出现次数: 4 / 10
         */
    }
}
