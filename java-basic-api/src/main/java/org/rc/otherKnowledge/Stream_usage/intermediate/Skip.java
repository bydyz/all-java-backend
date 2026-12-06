package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.stream.Stream;

/**
 * Stream#skip(long n) —— 中间操作（跳过前 n 个元素）
 *
 * <p>【方法签名】Stream&lt;T&gt; skip(long n)</p>
 *
 * <p>【语义】
 *     丢弃流中前 n 个元素，返回由剩余元素组成的新流。
 *     如果流中元素少于 n，返回空流。
 * </p>
 *
 * <p>【分类】中间操作 / 有状态（有序有状态） / 非短路。</p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. n 必须是非负数，传负数抛 IllegalArgumentException。
 *     2. 对"有序顺序流"，skip 需要跳过前 n 个才知道从哪开始，
 *        因此不能像 limit 那样提前终止；但它会跳过下游操作（前 n 个元素不会被 map/filter 处理）。
 *     3. 对无序并行流，skip 的语义是"跳过任意 n 个元素"，结果可能不固定。
 *     4. 与 limit 组合实现分页：skip(pageNo * pageSize).limit(pageSize)。
 *        注意：pageNo 从 0 开始；页码很大时 skip 需要逐个元素跳过，性能线性下降。
 *     5. skip(0) 返回原流（无操作），不会抛异常。
 *     6. 与 sorted 类似属于有状态操作，会破坏短路优化：
 *        sorted(...).skip(...) 必须先处理完所有元素。
 * </p>
 *
 * <p>【典型用途】分页查询；跳过表头；去掉前几条无效数据；配合 limit 做区间截取。</p>
 */
public class Skip {

    public static void main(String[] args) {
        // 场景1：跳过前 2 个元素。
        List<Integer> result = Stream.of(1, 2, 3, 4, 5).skip(2).toList();
        System.out.println("场景1 跳过前2个 = " + result); // [3, 4, 5]

        // 场景2：n 大于元素总数 -> 空流。
        System.out.println("场景2 跳过过多 = " + Stream.of(1, 2).skip(10).toList()); // []

        // 场景3：skip(0) 保留全部。
        System.out.println("场景3 skip(0) = " + Stream.of(1, 2).skip(0).toList()); // [1, 2]

        // 场景4：负数抛异常。
        try {
            Stream.of(1, 2).skip(-1).toList();
        } catch (IllegalArgumentException e) {
            System.out.println("场景4 负数抛异常: " + e.getClass().getSimpleName());
        }

        // 场景5：分页——第 2 页，每页 2 条（页码从 0 计）。
        List<String> all = List.of("a", "b", "c", "d", "e", "f");
        int pageNo = 1, pageSize = 2;
        List<String> page = all.stream()
                .skip((long) pageNo * pageSize)
                .limit(pageSize)
                .toList();
        System.out.println("场景5 第2页 = " + page); // [c, d]

        // 场景6：skip 与 limit 的顺序差异。
        System.out.println("场景6 limit(2).skip(1) = " + Stream.of(1, 2, 3, 4).limit(2).skip(1).toList()); // [2]
        System.out.println("场景6 skip(2).limit(2) = " + Stream.of(1, 2, 3, 4).skip(2).limit(2).toList()); // [3, 4]

        // 场景7：被跳过的元素不会进入下游操作。
        Stream.of(1, 2, 3)
                .skip(2)
                .peek(i -> System.out.println("场景7 下游收到: " + i)) // 只打印 3
                .toList();
    }
}
