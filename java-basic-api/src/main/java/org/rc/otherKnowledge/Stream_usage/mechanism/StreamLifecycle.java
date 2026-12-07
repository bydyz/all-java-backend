package org.rc.otherKnowledge.Stream_usage.mechanism;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.stream.Stream;

/**
 * 核心机制：流的生命周期与常见异常
 *
 * <p>【生命周期】
 *     创建（source） -> 组装中间操作（可多次） -> 终端操作（一次性消费） -> 关闭（close）
 * </p>
 *
 * <p>【关键规则】
 *     1. 流只能被"消费"一次。终端操作之后，同一个流对象再执行任何终端操作
 *        都会抛 IllegalStateException: stream has already been operated upon or closed。
 *     2. 想多次使用数据，要么每次重新创建流（list.stream()），
 *        要么把结果收集到集合后复用。
 *     3. 中间操作返回的是"新流"：
 *        Stream&lt;T&gt; b = a.filter(...);
 *        消费 b 之后，a 通常也被视为已消费（共享同一 pipeline），不要混用。
 *     4. 持有外部资源的流（如 Files.lines()）必须关闭，
 *        推荐 try-with-resources，让终端操作在 try 块内完成。
 * </p>
 *
 * <p>【常见异常清单】
 *     - IllegalStateException：流被重复使用 / Builder.build() 二次调用。
 *     - NullPointerException：flatMap 返回 null / Stream.of((T[]) null) / 元素为 null 且下游不容忍。
 *     - IllegalArgumentException：limit(-1) / skip(-1)。
 *     - ClassCastException：sorted() 对未实现 Comparable 的元素排序。
 *     - ConcurrentModificationException：在遍历过程中修改源集合（ArrayList 的
 *       spliterator 是后期绑定的，创建流后、终端操作前修改不一定抛异常）。
 *     - UncheckedIOException：读取文件流时发生 IO 错误（受检异常被包装）。
 * </p>
 */
public class StreamLifecycle {

    public static void main(String[] args) throws IOException {
        // 场景1：终端操作后流被消费，重复使用抛 IllegalStateException。
        Stream<String> stream = Stream.of("a", "b");
        System.out.println("场景1 第一次消费 = " + stream.count());
        try {
            stream.filter(s -> true).count();
        } catch (IllegalStateException e) {
            System.out.println("场景1 二次消费抛异常: " + e.getMessage());
        }

        // 场景2：正确做法——需要多次使用时重新创建流。
        var list = java.util.List.of(1, 2, 3);
        System.out.println("场景2 第一次 = " + list.stream().count());
        System.out.println("场景2 第二次 = " + list.stream().map(i -> i * 2).toList());

        // 场景3：中间操作返回新流，但二者共享 pipeline，不要分开消费。
        Stream<Integer> base = Stream.of(1, 2, 3);
        Stream<Integer> derived = base.map(i -> i * 10);
        System.out.println("场景3 消费派生流 = " + derived.toList());
        try {
            base.count(); // base 也进入 consumed 状态
        } catch (IllegalStateException e) {
            System.out.println("场景3 原流也被消费: " + e.getClass().getSimpleName());
        }

        // 场景4：ArrayList 的 spliterator 是"后期绑定"的——创建流之后、终端操作之前修改集合，
        // 不一定抛 ConcurrentModificationException，新元素还可能被读进来。
        var mutable = new java.util.ArrayList<>(java.util.List.of("a", "b"));
        Stream<String> fromList = mutable.stream();
        mutable.add("c");
        System.out.println("场景4 终端操作前修改源集合 = " + fromList.toList()); // 通常为 [a, b, c]

        // 真正的 fail-fast 发生在"遍历过程中"修改集合。
        var mutable2 = new java.util.ArrayList<>(java.util.List.of("a", "b"));
        Iterator<String> iterator = mutable2.iterator();
        mutable2.add("c");
        try {
            while (iterator.hasNext()) {
                iterator.next();
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("场景4 遍历中修改源集合抛异常: " + e.getClass().getSimpleName());
        }

        // 场景5：持有资源的流必须关闭——try-with-resources 是标准写法。
        Path temp = Files.createTempFile("lifecycle-", ".txt");
        try {
            Files.writeString(temp, "line1\nline2", StandardCharsets.UTF_8);
            long lines;
            try (Stream<String> fileStream = Files.lines(temp, StandardCharsets.UTF_8)) {
                lines = fileStream.filter(s -> !s.isEmpty()).count();
            }
            System.out.println("场景5 文件行数 = " + lines);
        } finally {
            Files.deleteIfExists(temp);
        }

        // 场景6：onClose 回调在 close() 时执行（try-with-resources 自动调用）。
        Stream<String> withHook = Stream.of("x")
                .onClose(() -> System.out.println("场景6 关闭回调执行"));
        withHook.toList();
        withHook.close();
    }
}
