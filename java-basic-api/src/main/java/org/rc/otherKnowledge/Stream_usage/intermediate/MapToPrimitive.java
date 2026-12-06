package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * mapToInt / mapToLong / mapToDouble / boxed / mapToObj —— 对象流与基本类型流的转换
 *
 * <p>【方法签名】
 *     IntStream    mapToInt(ToIntFunction&lt;? super T&gt; mapper)
 *     LongStream   mapToLong(ToLongFunction&lt;? super T&gt; mapper)
 *     DoubleStream mapToDouble(ToDoubleFunction&lt;? super T&gt; mapper)
 *     Stream&lt;Integer&gt; IntStream.boxed()      // 同理 LongStream/DoubleStream 也有 boxed()
 *     &lt;U&gt; Stream&lt;U&gt; IntStream.mapToObj(IntFunction&lt;? extends U&gt; mapper)
 * </p>
 *
 * <p>【语义】
 *     Stream&lt;T&gt; 是对象流，元素类型是引用类型（会有装箱开销）；
 *     IntStream/LongStream/DoubleStream 是基本类型流，直接保存 int/long/double，
 *    并提供 sum()、min()、max()、average()、summaryStatistics() 等专用聚合方法。
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. Java 只有三种基本类型流：int、long、double。
 *        byte/short/char/float 会先被提升为 int/double。boolean 没有专用流。
 *     2. mapToXxx 的 mapper 返回基本类型，不会装箱；
 *        相比之下 stream.map(x -&gt; x.getAge()) 返回 Stream&lt;Integer&gt;，有装箱开销。
 *     3. boxed() 是反方向：IntStream -&gt; Stream&lt;Integer&gt;，
 *        收集到 List&lt;Integer&gt; 时必须使用。
 *     4. mapToObj 一步完成"转换 + 装箱成对象流"，
 *        比 boxed().map(...) 少一层流水线节点。
 *     5. 对基本类型流调用 distinct/sorted/limit/skip 同样可用。
 *     6. 基本类型流的默认初值陷阱：IntStream.empty().sum() == 0，
 *        min()/max()/average() 返回 OptionalInt/OptionalDouble，
 *        取不到值时 orElse() 要自己给默认值。
 * </p>
 */
public class MapToPrimitive {

    record Product(String name, int price, long sales) {}

    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product("A", 100, 1000L),
                new Product("B", 250, 2000L),
                new Product("C", 80, 500L)
        );

        // 场景1：mapToInt 提取 int 字段，直接求和，无装箱开销。
        int totalPrice = products.stream().mapToInt(Product::price).sum();
        System.out.println("场景1 总价 = " + totalPrice); // 430

        // 场景2：mapToLong 处理 long 字段，避免 int 溢出。
        long totalSales = products.stream().mapToLong(Product::sales).sum();
        System.out.println("场景2 总销量 = " + totalSales); // 3500

        // 场景3：mapToDouble 计算平均价；average() 返回 OptionalDouble。
        double avg = products.stream().mapToDouble(p -> p.price()).average().orElse(0.0);
        System.out.println("场景3 平均价 = " + avg); // 143.33...

        // 场景4：boxed() 把基本类型流装箱，才能收集到 List<Integer>。
        List<Integer> prices = products.stream().mapToInt(Product::price).boxed().toList();
        System.out.println("场景4 boxed 后 = " + prices); // [100, 250, 80]

        // 场景5：mapToObj 一步完成转换，效果等价于 boxed().map(...)。
        List<String> labels = products.stream()
                .mapToInt(Product::price)
                .mapToObj(p -> "￥" + p)
                .toList();
        System.out.println("场景5 mapToObj = " + labels); // [￥100, ￥250, ￥80]

        // 场景6：基本类型流专用聚合方法：min/max 返回 OptionalXxx。
        IntStream pricesStream = products.stream().mapToInt(Product::price);
        System.out.println("场景6 最低价 = " + pricesStream.min().orElse(0)); // 80

        LongStream longs = products.stream().mapToLong(Product::sales);
        System.out.println("场景6 最大销量 = " + longs.max().orElse(0)); // 2000

        DoubleStream doubles = products.stream().mapToDouble(Product::price);
        System.out.println("场景6 总双精度和 = " + doubles.sum()); // 430.0

        // 场景7：对象流 map 与 mapToInt 的差别——前者返回 Stream<Integer>。
        Stream<Integer> boxedMap = products.stream().map(Product::price);
        System.out.println("场景7 boxedMap 求和 = " + boxedMap.reduce(0, Integer::sum)); // 430
    }
}
