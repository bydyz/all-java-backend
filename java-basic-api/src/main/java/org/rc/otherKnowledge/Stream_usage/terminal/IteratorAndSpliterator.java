package org.rc.otherKnowledge.Stream_usage.terminal;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * iterator() / spliterator() —— BaseStream 的终端方法（把流转为迭代器）
 *
 * <p>【方法签名】
 *     Iterator&lt;T&gt;     iterator()       // 返回流的迭代器
 *     Spliterator&lt;T&gt;   spliterator()    // 返回流的可拆分迭代器
 * </p>
 *
 * <p>【语义】
 *     - iterator()：把流"降级"为传统 Iterator，可用 while/hasNext 逐个读取。
 *     - spliterator()：返回 Spliterator，它是并行流拆分任务的基础抽象，
 *       支持 trySplit() 把元素划分为多个部分并行处理。
 * </p>
 *
 * <p>【分类】终端操作（调用后流被消费，不能再用）。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 这两个方法属于 BaseStream，在 Stream/IntStream 等接口上都能调用。
 *     2. 流一旦转成 Iterator/Spliterator，就不能再对其进行流操作
 *        （流进入 consumed 状态）。
 *     3. Iterator 是"命令式"遍历，失去了流的声明式优势，
 *        通常只在对接旧 API 或需要显式控制遍历时使用。
 *     4. Spliterator 的 characteristics() 可以观察流的特征：
 *        ORDERED / DISTINCT / SORTED / SIZED / SUBSIZED / IMMUTABLE 等，
 *        JDK 用这些特征决定是否优化 count()、sort() 等操作。
 *     5. 对并行流调用 spliterator() 得到的仍是可拆分的 Spliterator；
 *        estimateSize() 返回估算的剩余元素数（Long.MAX_VALUE 表示无限/未知）。
 *     6. tryAdvance(Consumer) 类似 Iterator.hasNext()+next() 的合并版，
 *        返回 false 表示没有更多元素。
 * </p>
 *
 * <p>【典型用途】与只接受 Iterator 的旧代码集成；调试观察流的特征标记。</p>
 */
public class IteratorAndSpliterator {

    public static void main(String[] args) {
        // 场景1：流转 Iterator，用传统 while 循环遍历。
        Iterator<String> iterator = Stream.of("a", "b", "c").iterator();
        System.out.print("场景1 Iterator 遍历: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        // 场景2：转成 Iterator 后，原流已被消费，不能再用。
        Stream<Integer> consumed = Stream.of(1, 2);
        Iterator<Integer> it2 = consumed.iterator();
        try {
            consumed.count();
        } catch (IllegalStateException e) {
            System.out.println("场景2 转 Iterator 后原流不可用: " + e.getClass().getSimpleName());
        }
        System.out.println("场景2 Iterator 仍可遍历: " + it2.hasNext());

        // 场景3：Spliterator 的 tryAdvance——逐个推进。
        Spliterator<Integer> spliterator = Stream.of(1, 2, 3).spliterator();
        System.out.print("场景3 tryAdvance: ");
        while (spliterator.tryAdvance(i -> System.out.print(i + " "))) {
            // 直到返回 false（无更多元素）
        }
        System.out.println();

        // 场景4：观察 Spliterator 特征与预估大小。
        Spliterator<Integer> sized = Stream.of(1, 2, 3, 4).spliterator();
        System.out.println("场景4 estimateSize = " + sized.estimateSize()); // 4
        System.out.println("场景4 是否 SIZED = " + sized.hasCharacteristics(Spliterator.SIZED));   // true
        System.out.println("场景4 是否 ORDERED = " + sized.hasCharacteristics(Spliterator.ORDERED)); // true
        System.out.println("场景4 是否 SORTED = " + sized.hasCharacteristics(Spliterator.SORTED));   // false

        // 场景5：trySplit——把 Spliterator 拆成两份（并行流的底层原理）。
        // 用 ArrayList 作为数据源，它的 spliterator 是可拆分的；
        // 而 IntStream.range(...).boxed() 的 spliterator 可能返回 null（不可拆分），不适合演示。
        Spliterator<Integer> splittable = new java.util.ArrayList<>(
                IntStream.rangeClosed(1, 8).boxed().toList()).spliterator();
        Spliterator<Integer> secondHalf = splittable.trySplit();
        System.out.println("场景5 拆分后前半 estimateSize = " + splittable.estimateSize()); // 4
        System.out.println("场景5 拆分出的后半 estimateSize = "
                + (secondHalf == null ? "null（不可拆分）" : secondHalf.estimateSize())); // 4

        // 场景6：无限流的 spliterator 估算大小为 Long.MAX_VALUE。
        Spliterator<Integer> infinite = Stream.iterate(1, n -> n + 1).spliterator();
        System.out.println("场景6 无限流估算大小 = " + infinite.estimateSize()); // Long.MAX_VALUE
    }
}
