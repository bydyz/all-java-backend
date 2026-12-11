package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：setSeed(long seed) —— 重置种子（synchronized）
 *
 * 把已有实例的内部状态重置为给定种子，之后序列从该种子重新开始。
 * 常用于测试时固定随机序列。
 */
public class SetSeed {
    public static void main(String[] args) {
        Random random = new Random();

        random.setSeed(2024);
        System.out.println("重置后第一次: " + random.nextInt(100));

        random.setSeed(2024); // 再次重置为同一种子
        System.out.println("再次重置后第一次: " + random.nextInt(100)); // 与上面相同

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 重置后第一次: 50
         * 再次重置后第一次: 50
         */
    }
}
