package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * count() —— 终端操作（计数）
 *
 * <p>【方法签名】long count()</p>
 *
 * <p>【语义】返回流中元素的个数，返回类型是 long（不是 int，可容纳超大集合）。
 *     空流返回 0。
 * </p>
 *
 * <p>【分类】终端操作 / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 返回 long：List 最多 Integer.MAX_VALUE 个元素，但流（尤其无限流生成后 limit）
 *        理论上可以更多，因此用 long。
 *     2. 对"SIZED"特征的流（如从 List/数组创建、未经过 filter 的流），
 *        JDK 可以直接返回已知大小，不必逐个遍历元素，性能 O(1)。
 *        经过 filter/map 后大小未知，才需要真正遍历。
 *     3. count() 会消费流；重复调用抛 IllegalStateException。
 *     4. 不需要计数时别调用：它也是终端操作，会触发整条流水线执行。
 *     5. 统计"满足条件元素个数"的标准写法：stream.filter(pred).count()；
 *        与 Collectors.counting() 等价。
 *     6. 并行流 count() 会分片计数再合并，是线程安全的。
 * </p>
 *
 * <p>【典型用途】统计筛选后的数量；判断集合是否为空；作为条件表达式的一部分。</p>
 */
public class Count {

    public static void main(String[] args) {
        // 场景1：基础计数，返回 long。
        long count = Stream.of("a", "b", "c").count();
        System.out.println("场景1 数量 = " + count + ", 类型 = " + ((Object) count).getClass().getSimpleName());

        // 场景2：空流返回 0。
        System.out.println("场景2 空流数量 = " + Stream.empty().count());

        // 场景3：配合 filter 统计满足条件的元素。
        long adults = Stream.of(17, 20, 25, 16).filter(age -> age >= 18).count();
        System.out.println("场景3 成年数量 = " + adults); // 2

        // 场景4：从 List 创建且无中间操作时，JDK 可直接返回 size（O(1) 优化）。
        var list = java.util.List.of(1, 2, 3, 4, 5);
        System.out.println("场景4 直接 count = " + list.stream().count()); // 5

        // 场景5：count() 是终端操作，会消费流。
        Stream<Integer> consumed = Stream.of(1, 2);
        consumed.count();
        try {
            consumed.count();
        } catch (IllegalStateException e) {
            System.out.println("场景5 重复 count 抛异常: " + e.getClass().getSimpleName());
        }

        // 场景6：基本类型流同样有 count()，返回 long。
        long rangeCount = IntStream.range(1, 100).count();
        System.out.println("场景6 区间数量 = " + rangeCount); // 99

        // 场景7：与 Collectors.counting() 等价。
        long byCollector = Stream.of(1, 2, 3, 4).collect(java.util.stream.Collectors.counting());
        System.out.println("场景7 counting = " + byCollector); // 4

        // 场景8：判断集合是否为空（注意 isEmpty() 更直接）。
        boolean empty = Stream.of(1).count() == 0;
        System.out.println("场景8 是否为空 = " + empty); // false
    }
}
