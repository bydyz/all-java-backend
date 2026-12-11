package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.concurrent.ThreadLocalRandom;

/**
 * 知识点：ThreadLocalRandom —— 高并发场景
 *
 * 每个线程持有独立实例，避免 Random 的 CAS 竞争，性能更好；
 * 但不能跨线程共享（不要在同一个线程之外传递它）。
 * nextInt(origin, bound) 从 JDK 1.7 起原生支持。
 */
public class ThreadLocalRandomDemo {
    public static void main(String[] args) {
        int v = ThreadLocalRandom.current().nextInt(1, 100); // [1, 100)
        long l = ThreadLocalRandom.current().nextLong(10, 100);
        double d = ThreadLocalRandom.current().nextDouble(1.0, 5.0);

        System.out.println("int [1,100): " + v);
        System.out.println("long [10,100): " + l);
        System.out.println("double [1.0,5.0): " + d);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * int [1,100): 38
         * long [10,100): 31
         * double [1.0,5.0): 2.0172391074480998
         */
    }
}
