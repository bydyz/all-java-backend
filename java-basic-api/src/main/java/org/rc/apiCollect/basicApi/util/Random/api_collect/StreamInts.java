package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：ints() 流 —— 4 种重载
 *
 * ints()                       无限流
 * ints(long streamSize)        指定数量的全值域流
 * ints(int origin, int bound)  无限 [origin, bound) 流
 * ints(long streamSize, int origin, int bound)  指定数量的 [origin, bound) 流
 */
public class StreamInts {
    public static void main(String[] args) {
        Random random = new Random(10);

        System.out.print("ints() 无限流取5个: ");
        random.ints().limit(5).forEach(v -> System.out.print(v + " "));
        System.out.println();

        System.out.print("ints(5) 全值域5个: ");
        random.ints(5).forEach(v -> System.out.print(v + " "));
        System.out.println();

        System.out.print("ints(0,100) 无限流取5个: ");
        random.ints(0, 100).limit(5).forEach(v -> System.out.print(v + " "));
        System.out.println();

        System.out.print("ints(5,0,100) 5个[0,100): ");
        random.ints(5, 0, 100).forEach(v -> System.out.print(v + " "));
        System.out.println();

        int sum = random.ints(10, 1, 100).sum();
        System.out.println("10个[1,100)的和: " + sum);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * ints() 无限流取5个: -1157793070 1913984760 1107254586 1773446580 254270492 
         * ints(5) 全值域5个: -1408064384 1048475594 1581279777 -778209333 1532292428 
         * ints(0,100) 无限流取5个: 23 99 91 8 95 
         * ints(5,0,100) 5个[0,100): 80 86 53 73 38 
         * 10个[1,100)的和: 530
         */
    }
}
