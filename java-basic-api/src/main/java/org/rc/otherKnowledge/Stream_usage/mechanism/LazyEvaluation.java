package org.rc.otherKnowledge.Stream_usage.mechanism;

import java.util.stream.Stream;

/**
 * 核心机制：惰性求值（Lazy Evaluation）与流水线三阶段
 *
 * <p>【结论先行】
 *     调用 filter/map/peek 等"中间操作"时，元素根本没有被处理；
 *     只有调用 collect/forEach/count 等"终端操作"时，整条流水线才真正执行。
 * </p>
 *
 * <p>【流水线三阶段】
 *     1. 数据源（source）：集合、数组、生成器等，提供元素。
 *     2. 中间操作链（intermediate operations）：只是"记录操作"，
 *        每次调用返回一个新的 Stream 对象（Pipeline 节点），不处理数据。
 *     3. 终端操作（terminal operation）：触发执行，一次性把元素依次推过整条链，
 *        产出结果或副作用，并关闭流。
 * </p>
 *
 * <p>【为什么设计成惰性？】
 *     1. 避免多次遍历数据源：传统命令式写法 for 循环里多次 filter 需要多次遍历，
 *        Stream 把多个操作合成一次遍历（元素逐个"垂直"流过所有操作）。
 *     2. 支持短路：findFirst/anyMatch 只需处理部分元素即可结束。
 *     3. 支持无限流：generate/iterate 产生的无限序列，
 *        配合 limit/takeWhile 才能安全使用。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 没有终端操作的流水线等于什么都没做——这是新手最常犯的错误。
 *     2. 元素在流水线中的执行顺序是"垂直"的：
 *        元素1 经过 filter->map->peek 全部完成后，才轮到元素2，
 *        而不是"所有元素先 filter，再全部 map"。
 *     3. 多次终端操作会抛 IllegalStateException：流只能消费一次。
 *     4. 异常在终端操作阶段才抛出：中间操作里的 lambda 出错，
 *        异常出现在调用 collect/forEach 的那一行栈帧中。
 * </p>
 */
public class LazyEvaluation {

    public static void main(String[] args) {
        // 场景1：只有中间操作，没有任何输出——证明惰性。
        Stream.of(1, 2, 3)
                .filter(i -> { System.out.println("场景1 filter: " + i); return i > 1; })
                .map(i -> { System.out.println("场景1 map: " + i); return i * 10; });
        System.out.println("场景1 仅构建流水线，上面没有任何 filter/map 输出");

        // 场景2：加上终端操作后，整条链才开始执行。
        System.out.println("场景2 开始调用终端操作:");
        var result = Stream.of(1, 2, 3)
                .filter(i -> { System.out.println("场景2 filter: " + i); return i > 1; })
                .map(i -> { System.out.println("场景2 map: " + i); return i * 10; })
                .toList();
        System.out.println("场景2 结果 = " + result);
        // 观察输出顺序：filter(1) -> filter(2) -> map(2) -> filter(3) -> map(3)
        // 说明元素是"逐个垂直穿过"流水线，而非"先全部 filter 再全部 map"。

        // 场景3：一次终端操作消费流，重复调用抛 IllegalStateException。
        Stream<Integer> once = Stream.of(1, 2);
        once.count();
        try {
            once.count();
        } catch (IllegalStateException e) {
            System.out.println("场景3 二次消费抛异常: " + e.getClass().getSimpleName());
        }

        // 场景4：异常延迟到终端操作阶段才抛。
        Stream<Integer> withError = Stream.of(1, 2, 3)
                .map(i -> {
                    if (i == 2) throw new IllegalArgumentException("boom");
                    return i;
                });
        System.out.println("场景4 构建流水线时无异常");
        try {
            withError.toList();
        } catch (IllegalArgumentException e) {
            System.out.println("场景4 终端操作阶段抛异常: " + e.getMessage());
        }

        // 场景5：无限流 + 惰性 + 短路——只生成需要的部分。
        long produced = Stream.iterate(1, n -> n + 1)
                .peek(n -> { if (n <= 3) System.out.println("场景5 生成: " + n); })
                .limit(3)
                .count();
        System.out.println("场景5 处理元素数 = " + produced);
    }
}
