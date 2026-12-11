package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：nextInt() —— 返回任意 int
 *
 * 范围 [Integer.MIN_VALUE, Integer.MAX_VALUE]，注意可能为负数。
 */
public class NextInt {
    public static void main(String[] args) {
        Random random = new Random(7);
        for (int i = 0; i < 5; i++) {
            int v = random.nextInt();
            System.out.println(v); // 例如 -1234567890，可能为负
        }

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * -1156638823
         * -1552468968
         * -1077308326
         * 41356089
         * 1495978761
         */
    }
}
