package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：nextLong() 及其范围重载（Java 17+）
 *
 * nextLong()            —— 任意 long
 * nextLong(bound)       —— [0, bound)
 * nextLong(origin,bound)—— [origin, bound)  （RandomGenerator 默认方法）
 */
public class NextLong {
    public static void main(String[] args) {
        Random random = new Random(2);

        long any = random.nextLong();          // 任意 long
        long bounded = random.nextLong(100);   // [0, 100)
        long ranged = random.nextLong(10, 100);// [10, 100)

        System.out.println("任意 long: " + any);
        System.out.println("[0,100): " + bounded);
        System.out.println("[10,100): " + ranged);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 任意 long: -4959463499243013640
         * [0,100): 7
         * [10,100): 56
         */
    }
}
