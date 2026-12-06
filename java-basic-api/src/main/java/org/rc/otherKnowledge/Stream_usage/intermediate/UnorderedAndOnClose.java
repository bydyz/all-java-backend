package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

/**
 * unordered() / onClose(Runnable) / close() —— 顺序标记与流关闭（BaseStream 方法）
 *
 * <p>【方法签名】
 *     Stream&lt;T&gt; unordered()          // 返回一个"无 encounter order"的流（允许并行时优化）
 *     Stream&lt;T&gt; onClose(Runnable closeHandler) // 注册关闭回调，返回新流
 *     void close()                    // 执行所有关闭回调，关闭流
 * </p>
 *
 * <p>【语义 / 分类】
 *     - unordered()：中间操作 / 无状态。丢弃"遇见顺序"约束，
 *      给并行流更多优化空间；对本身无序的数据源（如 HashSet）无变化。
 *     - onClose()：中间操作，但带有资源管理的副作用，用于注册清理逻辑。
 *     - close()：终端性质的"资源释放"动作，触发 handler 按注册顺序执行。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. unordered() 并没有打乱元素，只是"声明不再保证顺序"；
 *        在顺序流上通常没有任何效果。
 *     2. 依赖顺序的操作（findFirst、limit、skip、forEachOrdered）在 unordered 流上
 *        语义会变成"任取一个/任意 n 个"，结果可能不稳定。
 *     3. onClose 返回的是新流，必须在同一个流对象上注册并关闭：
 *        Stream&lt;String&gt; base = ...;
 *        Stream&lt;String&gt; withHandler = base.onClose(...);
 *        withHandler.close(); // 正确
 *     4. 多个 onClose handler 按"先注册先执行"的顺序执行（JDK 内部组合成链表）。
 *     5. close() 幂等：重复调用只会执行一次 handler。
 *     6. 更推荐使用 try-with-resources 管理流资源：
 *        try (Stream&lt;String&gt; s = Files.lines(path)) { ... }
 *        这样终端操作结束后自动调用 close()，避免文件句柄泄漏。
 *     7. 对普通集合流调用 close() 无害，只是触发 handler（若没注册则什么都不做）。
 * </p>
 */
public class UnorderedAndOnClose {

    public static void main(String[] args) {
        // 场景1：unordered() 在顺序流上通常保持原顺序（不主动打乱）。
        List<Integer> result = Stream.of(1, 2, 3, 4)
                .unordered()
                .toList();
        System.out.println("场景1 unordered 顺序流结果 = " + result); // 通常是 [1, 2, 3, 4]

        // 场景2：并行 + unordered 的结果顺序不确定（此处仅演示获取结果）。
        List<Integer> parallelUnordered = Stream.of(1, 2, 3, 4, 5, 6)
                .parallel()
                .unordered()
                .toList();
        System.out.println("场景2 并行 unordered 元素数 = " + parallelUnordered.size()); // 6

        // 场景3：onClose 注册回调，close() 时执行。
        Stream<String> stream = Stream.of("a", "b")
                .onClose(() -> System.out.println("场景3 关闭回调执行"));
        System.out.println("场景3 消费结果 = " + stream.toList());
        stream.close(); // 触发回调（这里在 toList 之后，流已被消费，但 close 仍可执行）

        // 场景4：多个 handler 按注册顺序执行；close 幂等。
        AtomicInteger counter = new AtomicInteger();
        Stream<Integer> multi = Stream.of(1)
                .onClose(() -> System.out.println("场景4 handler-1, counter=" + counter.incrementAndGet()))
                .onClose(() -> System.out.println("场景4 handler-2, counter=" + counter.incrementAndGet()));
        multi.close();
        multi.close(); // 第二次 close 不会再触发 handler
        System.out.println("场景4 最终 counter = " + counter.get()); // 2

        // 场景5：流的生命周期——终端操作后不能再用，但可以 close。
        Stream<String> lifecycle = Stream.of("x");
        lifecycle.count();
        try {
            lifecycle.count();
        } catch (IllegalStateException e) {
            System.out.println("场景5 消费后重复使用抛异常: " + e.getClass().getSimpleName());
        }
        lifecycle.close(); // 合法
    }
}
