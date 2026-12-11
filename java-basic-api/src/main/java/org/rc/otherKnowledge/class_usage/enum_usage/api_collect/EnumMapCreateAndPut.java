package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.util.EnumMap;
import java.util.Map;

/**
 * 知识点：EnumMap 的创建与基本读写。
 *
 * EnumMap 是 key 必须为同一枚举类型的专用 Map，内部用数组按 ordinal 索引，
 * 兼具数组的速度与 Map 的灵活性；不允许 null key（允许 null value）。
 */
public class EnumMapCreateAndPut {

    enum OrderStatus {
        CREATED, PAID, DELIVERED
    }

    public static void main(String[] args) {
        // 必须用枚举类型构造器创建
        Map<OrderStatus, Integer> counter = new EnumMap<>(OrderStatus.class);

        for (OrderStatus s : OrderStatus.values()) {
            counter.put(s, 0); // 初始化计数
        }
        counter.put(OrderStatus.PAID, 10);
        counter.merge(OrderStatus.PAID, 1, Integer::sum); // key 存在则累加
        counter.putIfAbsent(OrderStatus.DELIVERED, 5);

        System.out.println("PAID 计数 : " + counter.get(OrderStatus.PAID)); // 11
        System.out.println("全部内容 : " + counter);
        // 迭代顺序按枚举声明顺序（ordinal），不是插入顺序

        // 不允许 null key
        try {
            counter.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("put(null key) -> NullPointerException");
        }
    }
}


/*
 * ===== 运行结果 =====
 * PAID 计数 : 11
 * 全部内容 : {CREATED=0, PAID=11, DELIVERED=0}
 * put(null key) -> NullPointerException
 */
