package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：nextExponential() —— 指数分布（Java 17+ RandomGenerator 默认方法）
 *
 * 返回参数为 1（期望值 mean = 1）的指数分布非负 double，即 e >= 0。
 */
public class NextExponential {
    public static void main(String[] args) {
        Random random = new Random(8);

        for (int i = 0; i < 5; i++) {
            double e = random.nextExponential(); // e >= 0，期望为 1
            System.out.printf("指数分布样本: %.4f%n", e);
        }

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 指数分布样本: 2.0708
         * 指数分布样本: 1.2944
         * 指数分布样本: 0.0818
         * 指数分布样本: 0.5642
         * 指数分布样本: 1.4746
         */
    }
}
