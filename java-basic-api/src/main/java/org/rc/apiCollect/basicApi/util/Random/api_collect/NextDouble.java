package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：nextDouble() 及其范围重载（Java 17+）
 *
 * nextDouble()               —— [0.0, 1.0)
 * nextDouble(bound)          —— [0.0, bound)
 * nextDouble(origin, bound)  —— [origin, bound)  （RandomGenerator 默认方法）
 */
public class NextDouble {
    public static void main(String[] args) {
        Random random = new Random(4);

        double d = random.nextDouble();            // [0.0, 1.0)
        double d2 = random.nextDouble(5.0);        // [0.0, 5.0)
        double d3 = random.nextDouble(1.0, 5.0);   // [1.0, 5.0)

        System.out.println("[0.0,1.0): " + d);
        System.out.println("[0.0,5.0): " + d2);
        System.out.println("[1.0,5.0): " + d3);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * [0.0,1.0): 0.7306094602878371
         * [0.0,5.0): 4.5935700692775505
         * [1.0,5.0): 4.674428475963463
         */
    }
}
