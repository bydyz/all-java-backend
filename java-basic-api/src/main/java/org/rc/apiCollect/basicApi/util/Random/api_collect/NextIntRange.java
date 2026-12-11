package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：nextInt(origin, bound) —— 指定区间 [origin, bound)（Java 17+）
 *
 * Random 实现 RandomGenerator 后新增的默认方法。
 * 老版本需自行换算：nextInt(max - min) + min。
 * origin >= bound 时抛 IllegalArgumentException。
 */
public class NextIntRange {
    public static void main(String[] args) {
        Random random = new Random(13);

        int v = random.nextInt(10, 20); // [10, 20)

        // 老版本（Java 8）等价写法
        int oldStyle = random.nextInt(20 - 10) + 10;

        System.out.println("nextInt(10,20): " + v);
        System.out.println("老写法 [10,20): " + oldStyle);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * nextInt(10,20): 12
         * 老写法 [10,20): 10
         */
    }
}
