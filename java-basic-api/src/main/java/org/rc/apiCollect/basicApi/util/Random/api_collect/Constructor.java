package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：Random 的两种构造方法
 *
 * 1) new Random()          —— 无参：以系统纳秒时间 + 唯一化因子作为种子，每次运行序列不同
 * 2) new Random(long seed) —— 带种子：种子相同则随机序列完全相同，便于复现
 */
public class Constructor {
    public static void main(String[] args) {
        // 1. 无参构造
        Random random = new Random();
        System.out.println("无参构造 nextInt(100) = " + random.nextInt(100));

        // 2. 指定种子
        Random fixed = new Random(42L);
        System.out.println("种子 42 的第一次 nextInt(100) = " + fixed.nextInt(100));

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 无参构造 nextInt(100) = 57
         * 种子 42 的第一次 nextInt(100) = 30
         */
    }
}
