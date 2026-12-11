package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.util.Arrays;

/**
 * 知识点：缓存 values() 的结果以消除数组拷贝开销 —— 文档原文只在"坑"里提示，未给示例。
 *
 * values() 每次调用都会返回 $VALUES.clone() 的副本，
 * 在热点代码（循环、高频查询）里反复调用会产生不必要的数组分配。
 * 做法：类加载时用静态字段缓存一份，后续都用这份缓存。
 */
public class EnumValuesCache {

    enum OrderStatus {
        CREATED, PAID, DELIVERED, CANCELLED
    }

    // 缓存一次
    private static final OrderStatus[] CACHED_VALUES = OrderStatus.values();

    public static void main(String[] args) {
        System.out.println("缓存内容 : " + Arrays.toString(CACHED_VALUES));

        // 模拟高频查找
        long hits = 0;
        for (int i = 0; i < 1_000_000; i++) {
            // 使用缓存，避免每次 OrderStatus.values() 都 clone 数组
            for (OrderStatus s : CACHED_VALUES) {
                if (s.name().equals("PAID")) {
                    hits++;
                }
            }
        }
        System.out.println("命中次数 : " + hits); // 1000000
    }
}


/*
 * ===== 运行结果 =====
 * 缓存内容 : [CREATED, PAID, DELIVERED, CANCELLED]
 * 命中次数 : 1000000
 */
