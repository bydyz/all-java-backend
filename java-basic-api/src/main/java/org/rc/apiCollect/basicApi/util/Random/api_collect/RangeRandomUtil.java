package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：指定范围随机数的正确姿势
 *
 * [min, max] 闭区间整数：nextInt(max - min + 1) + min —— 注意 +1，否则取不到最大值
 * [min, max) 半开区间 double：min + nextDouble() * (max - min)
 */
public class RangeRandomUtil {
    private static final Random R = new Random();

    /** [min, max] 闭区间整数 */
    public static int nextInt(int min, int max) {
        if (min > max) throw new IllegalArgumentException("min > max");
        return R.nextInt(max - min + 1) + min;
    }

    /** [min, max) 半开区间 double */
    public static double nextDouble(double min, double max) {
        return min + R.nextDouble() * (max - min);
    }

    public static void main(String[] args) {
        System.out.println("[1,100] 闭区间整数: " + nextInt(1, 100));
        System.out.println("[0,1) 半开区间 double: " + nextDouble(0, 1));

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * [1,100] 闭区间整数: 92
         * [0,1) 半开区间 double: 0.9237633780530076
         */
    }
}
