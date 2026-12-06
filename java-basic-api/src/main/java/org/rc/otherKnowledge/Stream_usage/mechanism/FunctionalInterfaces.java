package org.rc.otherKnowledge.Stream_usage.mechanism;

import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Stream 背后的函数式接口（Functional Interfaces）
 *
 * <p>【为什么重要】
 *     Stream 的每个操作都接受一个函数式接口作为参数。理解这些接口，
 *    才能写出正确的 Lambda 与方法引用，也能理解"为什么 Lambda 不能抛受检异常"。
 * </p>
 *
 * <p>【Stream 常用接口速查】
 *     Predicate&lt;T&gt;        T -&gt; boolean         filter / anyMatch / allMatch / takeWhile
 *     Function&lt;T,R&gt;        T -&gt; R               map / flatMap / groupingBy 的 keyMapper
 *     Consumer&lt;T&gt;          T -&gt; void             forEach / peek
 *     Supplier&lt;T&gt;          () -&gt; T               generate / Stream.builder 的容器工厂
 *     UnaryOperator&lt;T&gt;     T -&gt; T               iterate 的迭代函数
 *     BinaryOperator&lt;T&gt;    (T,T) -&gt; T            reduce / toMap 的 mergeFunction
 *     Comparator&lt;T&gt;        (T,T) -&gt; int           sorted / min / max
 *     IntFunction&lt;R&gt;       int -&gt; R               toArray(String[]::new)
 *     ToIntFunction&lt;T&gt;     T -&gt; int               mapToInt / summingInt
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 函数式接口 = "只有一个抽象方法的接口"，
 *        因此可以用 Lambda 表达式或方法引用实现。
 *     2. 这些接口的方法签名都没有 throws 声明，所以 Lambda 内部不能直接抛受检异常；
 *        必须 try-catch 包装成 RuntimeException（或自定义 unchecked 异常）。
 *     3. Lambda 可以访问外部的"局部变量"，但必须是 final 或 effectively final
 *        （赋值后不再改变），因为 Lambda 可能在不同线程执行。
 *     4. 方法引用的四种形式：
 *        静态方法引用      Integer::parseInt
 *        实例方法引用（未绑定） String::length
 *        实例方法引用（已绑定） str::length
 *        构造器引用       String::new / ArrayList::new
 *     5. 基本类型特化接口（ToIntFunction、IntPredicate 等）用于避免装箱。
 * </p>
 */
public class FunctionalInterfaces {

    public static void main(String[] args) {
        // 场景1：Predicate<T> -> boolean，用于 filter。
        Predicate<String> nonEmpty = s -> !s.isEmpty();
        System.out.println("场景1 Predicate = " + Stream.of("a", "", "b").filter(nonEmpty).toList());

        // 场景2：Function<T,R> -> 转换，用于 map。
        Function<String, Integer> length = String::length;
        System.out.println("场景2 Function = " + Stream.of("a", "abc").map(length).toList());

        // 场景3：Consumer<T> -> 副作用，用于 forEach。
        Consumer<String> printer = System.out::println;
        Stream.of("x", "y").forEach(printer);

        // 场景4：Supplier<T> -> 无参供给，用于 generate。
        Supplier<String> supplier = () -> "fixed";
        System.out.println("场景4 Supplier = " + Stream.generate(supplier).limit(2).toList());

        // 场景5：UnaryOperator<T> -> T 到 T，用于 iterate。
        UnaryOperator<Integer> plusTwo = n -> n + 2;
        System.out.println("场景5 UnaryOperator = " + Stream.iterate(1, plusTwo).limit(4).toList());

        // 场景6：BinaryOperator<T> -> 两个 T 合成一个 T，用于 reduce。
        BinaryOperator<Integer> sum = Integer::sum;
        System.out.println("场景6 BinaryOperator = " + Stream.of(1, 2, 3).reduce(0, sum));

        // 场景7：BiFunction 与三参数 reduce —— 累积值类型可与元素类型不同。
        BiFunction<String, Integer, String> append = (acc, n) -> acc + n;
        BinaryOperator<String> combine = String::concat;
        String joined = Stream.of(1, 2, 3).reduce("", append, combine);
        System.out.println("场景7 BiFunction = " + joined); // 123

        // 场景8：Comparator + IntFunction + ToIntFunction 的组合用法。
        List<String> words = List.of("aaa", "b", "cc");
        System.out.println("场景8 sorted = " + words.stream()
                .sorted(Comparator.comparingInt(String::length)).toList());
        System.out.println("场景8 toArray = " + java.util.Arrays.toString(
                words.stream().toArray(String[]::new))); // IntFunction<String[]>
        System.out.println("场景8 summingInt = " + words.stream()
                .collect(Collectors.summingInt(String::length))); // ToIntFunction

        // 场景9：Lambda 捕获的变量必须 effectively final。
        int base = 10; // 赋值后不再修改 -> effectively final
        System.out.println("场景9 捕获变量 = " + Stream.of(1, 2).map(n -> n + base).toList());
        // base = 20; // 取消注释会导致编译错误：局部变量必须在最终赋值状态下

        // 场景10：受检异常不能直接抛——需要包装。
        List<Integer> parsed = Stream.of("1", "2", "bad")
                .map(s -> {
                    try {
                        return Integer.parseInt(s);
                    } catch (NumberFormatException e) { // RuntimeException 可直接抛
                        return -1;
                    }
                })
                .toList();
        System.out.println("场景10 容错解析 = " + parsed); // [1, 2, -1]
    }
}
