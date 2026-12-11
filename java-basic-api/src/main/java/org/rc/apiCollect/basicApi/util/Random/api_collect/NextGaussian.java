package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：nextGaussian() —— 高斯（正态）分布
 *
 * nextGaussian()                —— N(0, 1)，均值 0、标准差 1
 * nextGaussian(mean, stdDev)    —— 直接指定均值与标准差（Java 17+ 默认方法，stdDev 必须 > 0）
 *
 * 老写法：mean + g * stdDev
 */
public class NextGaussian {
    public static void main(String[] args) {
        Random random = new Random(6);

        double g = random.nextGaussian();             // N(0,1)
        double height = 170 + random.nextGaussian() * 10; // 老写法：均值170、标准差10
        double h2 = random.nextGaussian(170, 10);     // Java 17+：等价的新写法

        System.out.println("标准正态 N(0,1): " + g);
        System.out.println("身高(老写法): " + height);
        System.out.println("身高(新写法): " + h2);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 标准正态 N(0,1): 1.6007714532002397
         * 身高(老写法): 175.5228787582839
         * 身高(新写法): 164.37774397561222
         */
    }
}
