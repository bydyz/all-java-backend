package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：相同种子 → 相同随机序列（可复现性）
 *
 * 这是伪随机数生成器（PRNG）的核心特征，常用于测试时固定随机数据。
 */
public class SeedReproducible {
    public static void main(String[] args) {
        Random r1 = new Random(100);
        Random r2 = new Random(100);

        // 两个实例种子相同，按相同顺序调用，产出完全相同
        for (int i = 0; i < 3; i++) {
            System.out.println("r1 = " + r1.nextInt(100)
                    + " , r2 = " + r2.nextInt(100)); // 每行两值必然相等
        }

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * r1 = 15 , r2 = 15
         * r1 = 50 , r2 = 50
         * r1 = 74 , r2 = 74
         */
    }
}
