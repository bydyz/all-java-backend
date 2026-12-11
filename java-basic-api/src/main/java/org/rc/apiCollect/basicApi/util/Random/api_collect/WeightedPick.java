package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：按权重抽奖
 *
 * 思路：先求权重总和 total，用 nextInt(total) 落在累计区间，
 * 落在哪个奖项的累计区间就返回哪个下标。
 * prizes 权重 {1,3,6} 表示概率 10%、30%、60%。
 */
public class WeightedPick {
    public static int weightedPick(int[] weights, Random random) {
        int total = 0;
        for (int w : weights) total += w;
        int r = random.nextInt(total);
        int acc = 0;
        for (int i = 0; i < weights.length; i++) {
            acc += weights[i];
            if (r < acc) return i;
        }
        return weights.length - 1;
    }

    public static void main(String[] args) {
        int[] weights = {1, 3, 6};
        Random random = new Random(21);

        int[] hits = new int[weights.length];
        for (int i = 0; i < 10000; i++) {
            hits[weightedPick(weights, random)]++;
        }
        System.out.println("各奖项命中次数(约 10% / 30% / 60%): "
                + java.util.Arrays.toString(hits));

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 各奖项命中次数(约 10% / 30% / 60%): [952, 2962, 6086]
         */
    }
}
