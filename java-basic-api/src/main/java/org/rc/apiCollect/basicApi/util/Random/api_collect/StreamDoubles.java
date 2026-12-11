package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：doubles() 流 —— 4 种重载
 *
 * doubles()                         无限流，值域 [0.0, 1.0)
 * doubles(long streamSize)          指定数量
 * doubles(double origin, double bound)  无限 [origin, bound) 流
 * doubles(long streamSize, double origin, double bound)  指定数量的 [origin, bound) 流
 */
public class StreamDoubles {
    public static void main(String[] args) {
        Random random = new Random(12);

        System.out.print("doubles() 无限流取3个: ");
        random.doubles().limit(3).forEach(v -> System.out.printf("%.3f ", v));
        System.out.println();

        System.out.print("doubles(3) 3个: ");
        random.doubles(3).forEach(v -> System.out.printf("%.3f ", v));
        System.out.println();

        System.out.print("doubles(1,5) 无限流取3个: ");
        random.doubles(1, 5).limit(3).forEach(v -> System.out.printf("%.3f ", v));
        System.out.println();

        // 生成 10 个随机 double 并计算平均值
        double avg = random.doubles(10).average().orElse(0);
        System.out.println("10个随机double平均值: " + avg);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * doubles() 无限流取3个: 0.730 0.275 0.481 
         * doubles(3) 3个: 0.938 0.040 0.408 
         * doubles(1,5) 无限流取3个: 2.310 2.781 3.781 
         * 10个随机double平均值: 0.5931317903850059
         */
    }
}
