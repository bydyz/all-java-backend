package org.rc.otherKnowledge.Stream_usage.mechanism;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Stream 的性能考量与高频踩坑总结
 *
 * <p>【性能原则】
 *     1. 流不是"更快的循环"：小数据量下传统 for 循环通常更快，
 *        Stream 的价值主要在表达力与组合性。
 *     2. 一次遍历优于多次遍历：Stream 的中间操作会被融合为一条流水线，
 *        不要把结果收集后再开新流做下一步。
 *     3. 先 filter 缩小数据量，再做 sorted/distinct 等有状态操作。
 *     4. 用基本类型流（IntStream 等）避免装箱：
 *        mapToInt(...).sum() 优于 map(...).reduce(0, Integer::sum)。
 *     5. 并行流不是万能加速：数据量大、CPU 密集、无状态时才有收益，需实测。
 *     6. 字符串拼接用 Collectors.joining，不用 reduce 的 "+"。
 * </p>
 *
 * <p>【高频踩坑清单】
 *     1. 流只能消费一次；
 *     2. 只有中间操作没有终端操作 -> 什么都不会发生；
 *     3. flatMap 返回 null -> NPE；
 *     4. limit/skip 负数 -> IllegalArgumentException；
 *     5. sorted() 对非 Comparable 元素 -> ClassCastException；
 *     6. 并行流中修改共享非线程安全集合 -> 数据丢失；
 *     7. 自定义对象未重写 equals/hashCode 导致 distinct/toSet/toMap 行为异常；
 *     8. Files.lines() 未关闭 -> 文件句柄泄漏；
 *     9. Integer 求和溢出 -> 用 long；
 *     10. 把副作用写在 peek/map 中 -> 执行时机不可靠。
 * </p>
 *
 * <p>【可读性建议】
 *     - 简单遍历打印用 forEach；复杂数据转换用 Stream；
 *     - 链式调用超过 5~6 步时，考虑拆成有名字的中间变量或方法；
 *     - 复杂聚合优先用 Collectors 而不是手写 reduce。
 * </p>
 */
public class PerformanceAndPitfalls {

    record Item(String name, int price) {}

    public static void main(String[] args) {
        // 场景1：装箱开销对比。原理上 mapToInt().sum() 没有装箱，理论上更优；
        // 但单次计时受 JIT 预热、CPU 调度影响很大，下面的数字只用于展示写法，
        // 不能据此下结论——真实性能必须多轮预热后压测。
        List<Item> items = IntStream.rangeClosed(1, 100_000)
                .mapToObj(i -> new Item("item" + i, i))
                .toList();
        long t0 = System.nanoTime();
        int sumPrimitive = items.stream().mapToInt(Item::price).sum();
        long t1 = System.nanoTime();
        int sumBoxed = items.stream().map(Item::price).reduce(0, Integer::sum);
        long t2 = System.nanoTime();
        System.out.println("场景1 两种求和结果 = " + sumPrimitive + " / " + sumBoxed
                + "；单次耗时(ns) 基本类型=" + (t1 - t0) + ", 装箱=" + (t2 - t1)
                + "（数字波动大，不代表性能结论）");

        // 场景2：先 filter 再 sorted 的数据量更小。
        long count = items.stream()
                .filter(i -> i.price() % 1000 == 0) // 先缩小到 100 条
                .sorted(java.util.Comparator.comparingInt(Item::price))
                .count();
        System.out.println("场景2 过滤后排序数量 = " + count); // 100

        // 场景3：一条流水线完成多步，避免中间 collect 再开流。
        List<String> result = items.stream()
                .filter(i -> i.price() > 99_990)
                .map(Item::name)
                .limit(3)
                .toList();
        System.out.println("场景3 流水线结果 = " + result);

        // 场景4：字符串拼接——joining 优于 reduce 的 "+"，reduce 版本还可能多出前导分隔符。
        List<String> words = List.of("a", "b", "c");
        String byJoining = words.stream().collect(Collectors.joining(","));
        String byReduce = words.stream().reduce("", (a, b) -> a + "," + b);
        System.out.println("场景4 joining = " + byJoining + " | reduce = " + byReduce);

        // 场景5：Integer 溢出——提升为 long。
        int overflow = IntStream.of(Integer.MAX_VALUE, 10).sum();
        long safe = IntStream.of(Integer.MAX_VALUE, 10).asLongStream().sum();
        System.out.println("场景5 int 溢出 = " + overflow + ", long 安全 = " + safe);

        // 场景6：自定义对象未重写 equals -> distinct 按地址判断。
        class Plain {
            final int id;
            Plain(int id) { this.id = id; }
            @Override public String toString() { return "Plain(" + id + ")"; }
        }
        System.out.println("场景6 未重写 equals 的 distinct 数量 = " + Stream.of(new Plain(1), new Plain(1))
                .distinct().count()); // 2，而不是 1

        // 场景7：没有终端操作的流水线什么都不会做。
        long before = items.stream().count(); // 仅用于说明
        items.stream().peek(i -> {}).map(Item::name); // 无终端操作：不会执行
        System.out.println("场景7 源数据未被改变 = " + (items.size() == before));

        // 场景8：并行不一定更快——小数据下串行更直接。
        System.out.println("场景8 小数据并行求和 = " + Stream.of(1, 2, 3).parallel().mapToInt(Integer::intValue).sum());
    }
}
