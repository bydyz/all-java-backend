package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：nextFloat() 及其范围重载（Java 17+）
 *
 * nextFloat()              —— [0.0, 1.0)
 * nextFloat(bound)         —— [0.0, bound)
 * nextFloat(origin, bound) —— [origin, bound)  （RandomGenerator 默认方法）
 */
public class NextFloat {
    public static void main(String[] args) {
        Random random = new Random(3);

        float f = random.nextFloat();             // [0.0, 1.0)
        float f2 = random.nextFloat(5.0f);        // [0.0, 5.0)
        float f3 = random.nextFloat(1.0f, 5.0f);  // [1.0, 5.0)

        System.out.println("[0.0,1.0): " + f);
        System.out.println("[0.0,5.0): " + f2);
        System.out.println("[1.0,5.0): " + f3);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * [0.0,1.0): 0.73105735
         * [0.0,5.0): 2.8120437
         * [1.0,5.0): 1.283968
         */
    }
}
