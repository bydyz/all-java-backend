package org.rc.otherKnowledge.Stream_usage.create;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

/**
 * Stream.generate(Supplier&lt;T&gt; s) —— 创建流（供应商生成，天然无限流）
 *
 * <p>【方法签名】static &lt;T&gt; Stream&lt;T&gt; generate(Supplier&lt;? extends T&gt; s)</p>
 *
 * <p>【语义】
 *     每个元素都通过调用一次 supplier.get() 得到。与 iterate 不同，
 *     generate 不需要"上一个元素"，每次调用彼此独立，因此可以产生随机数、时间戳等。
 * </p>
 *
 * <p>【关键细节】
 *     1. 生成的是"无界流"，必须配合 limit()/takeWhile()/findFirst() 等短路操作使用。
 *     2. supplier 应是"无副作用且线程安全"的：在并行流中可能被多个线程同时调用。
 *        典型错误：在 supplier 中修改非线程安全的共享计数器（如普通 int 变量）。
 *     3. 如果 supplier 每次返回同一个对象（如常量），流中会出现同一个引用重复多次；
 *        对不可变对象（String、包装类）无害，对可变对象要小心。
 *     4. 与 iterate 的选择：
 *        - 下一个元素依赖前一个 -> iterate（如数列）
 *        - 元素彼此独立/随机     -> generate（如随机数、UUID）
 * </p>
 */
public class Generate {

    public static void main(String[] args) {
        // 场景1：生成 5 个随机整数。limit 是必需的，否则流无限长。
        Random random = new Random();
        List<Integer> randoms = Stream.generate(() -> random.nextInt(100))
                .limit(5)
                .toList();
        System.out.println("场景1 随机数 = " + randoms);

        // 场景2：生成固定值流——常用于构造测试数据或占位数据。
        List<String> constants = Stream.generate(() -> "default")
                .limit(3)
                .toList();
        System.out.println("场景2 常量流 = " + constants); // [default, default, default]

        // 场景3：生成 UUID。每个元素彼此独立，非常适合 generate。
        List<UUID> ids = Stream.generate(UUID::randomUUID).limit(2).toList();
        System.out.println("场景3 UUID 数量 = " + ids.size()); // 2

        // 场景4：配合 AtomicInteger 生成自增序号。
        // 注意：这里必须用 AtomicInteger，不能用普通 int 的持有者，
        // 因为并行流中会有多个线程同时调用 supplier。
        AtomicInteger counter = new AtomicInteger(1);
        List<Integer> sequence = Stream.generate(() -> counter.getAndIncrement())
                .limit(5)
                .toList();
        System.out.println("场景4 自增序列 = " + sequence); // [1, 2, 3, 4, 5]

        // 场景5：findFirst 也是短路操作，只调用一次 supplier 就结束。
        AtomicInteger calls = new AtomicInteger();
        int first = Stream.generate(() -> calls.incrementAndGet())
                .findFirst()
                .orElse(-1);
        System.out.println("场景5 首个元素 = " + first + ", supplier 调用次数 = " + calls.get()); // 1, 1

        // 场景6：错误示范——无界流直接 collect 会一直执行，切勿模仿。
        // Stream.generate(() -> 1).toList(); // 无限循环
    }
}
