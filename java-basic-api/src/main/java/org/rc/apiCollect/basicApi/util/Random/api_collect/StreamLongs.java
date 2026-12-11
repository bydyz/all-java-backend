package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：longs() 流 —— 4 种重载（文档原先遗漏）
 *
 * longs()                         无限流
 * longs(long streamSize)          指定数量的全值域流
 * longs(long origin, long bound)  无限 [origin, bound) 流
 * longs(long streamSize, long origin, long bound)  指定数量的 [origin, bound) 流
 */
public class StreamLongs {
    public static void main(String[] args) {
        Random random = new Random(11);

        System.out.print("longs() 无限流取3个: ");
        random.longs().limit(3).forEach(v -> System.out.print(v + " "));
        System.out.println();

        System.out.print("longs(3) 全值域3个: ");
        random.longs(3).forEach(v -> System.out.print(v + " "));
        System.out.println();

        System.out.print("longs(10,100) 无限流取3个: ");
        random.longs(10, 100).limit(3).forEach(v -> System.out.print(v + " "));
        System.out.println();

        System.out.print("longs(3,10,100) 3个[10,100): ");
        random.longs(3, 10, 100).forEach(v -> System.out.print(v + " "));
        System.out.println();

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * longs() 无限流取3个: -4974335856783105384 7883164322401693319 -6834530045651096266 
         * longs(3) 全值域3个: 486943978381888251 3486796989200682567 802616123117823677 
         * longs(10,100) 无限流取3个: 81 22 93 
         * longs(3,10,100) 3个[10,100): 32 25 64 
         */
    }
}
