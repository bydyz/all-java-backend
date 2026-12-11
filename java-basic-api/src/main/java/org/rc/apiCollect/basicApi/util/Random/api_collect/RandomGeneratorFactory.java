package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.random.RandomGenerator;

/**
 * 知识点：RandomGenerator 算法工厂 —— of(String) / getDefault() / isDeprecated()（Java 17+）
 *
 * of(String)    按算法名创建生成器（名字大小写不敏感）
 * getDefault()  获取 JVM 默认算法生成器（默认 L64X128MixRandom）
 * isDeprecated()判断该算法是否已废弃
 *
 * 常见算法名：L64X128MixRandom、L64X128StarStarRandom、
 *            Xoshiro256PlusPlus、Random（传统 Random 算法）等。
 * 可用 RandomGeneratorFactory.all() 列出全部可用算法。
 */
public class RandomGeneratorFactory {
    public static void main(String[] args) {
        // 按算法名创建
        RandomGenerator rg = RandomGenerator.of("L64X128MixRandom");
        System.out.println("L64X128MixRandom nextInt(100): " + rg.nextInt(100));

        // JDK 默认算法
        RandomGenerator def = RandomGenerator.getDefault();
        System.out.println("默认算法 nextLong(): " + def.nextLong());

        // 是否废弃
        System.out.println("是否 deprecated: " + rg.isDeprecated());

        // 传统 Random 算法（算法名是 "Random"，不是 "JDK"）
        RandomGenerator legacy = RandomGenerator.of("Random");
        System.out.println("传统 Random 算法 nextDouble(): " + legacy.nextDouble());

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * L64X128MixRandom nextInt(100): 94
         * 默认算法 nextLong(): 3072526425198774473
         * 是否 deprecated: false
         * 传统 Random 算法 nextDouble(): 0.17385915959620224
         */
    }
}
