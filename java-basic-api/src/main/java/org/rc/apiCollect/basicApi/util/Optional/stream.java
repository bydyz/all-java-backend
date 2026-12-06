package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.stream() —— 把 Optional 转成 Stream（JDK 9）
 * ============================================================================
 * 【方法签名】 public Stream&lt;T&gt; stream()
 * 【引入版本】 JDK 9
 *
 * 【核心作用】
 * 有值时返回一个只包含该值的顺序流（Stream.of(value)）；
 * 空值时返回空流（Stream.empty()）。
 * 它是 Optional 与 Stream API 之间的桥梁，常用于"摊平 Optional 列表"。
 *
 * 【JDK 17 源码】
 *   public Stream&lt;T&gt; stream() {
 *       if (!isPresent()) {
 *           return Stream.empty();
 *       } else {
 *           return Stream.of(value);
 *       }
 *   }
 *
 * 【参数】 无
 * 【返回】 Stream&lt;T&gt;：0 或 1 个元素
 * 【异常】 无
 *
 * 【使用场景】
 *  1. List&lt;Optional&lt;T&gt;&gt; -> Stream&lt;T&gt;：
 *     list.stream().flatMap(Optional::stream) 只保留有值的元素；
 *  2. 在 Stream 管道中继续用 filter/map/distinct 等操作；
 *  3. 把"可能为空的单个结果"交给只接受 Stream 的工具方法。
 *
 * 【经典用法】
 *   List&lt;Optional&lt;String&gt;&gt; options = ...;
 *   List&lt;String&gt; values = options.stream()
 *           .flatMap(Optional::stream)     // 空容器变成 0 个元素，自动过滤
 *           .collect(Collectors.toList());
 *
 * 【易错点】
 *  1. Java 8 不可用；Java 8 中替代写法：
 *     opt.map(Stream::of).orElseGet(Stream::empty)；
 *  2. 返回的流是一次性的，不能重复使用；
 *  3. 不要用 opt.stream().count() 判断有没有值 —— 直接用 isPresent() 更直观；
 *  4. 空容器转出的 Stream.empty() 是干净的 0 元素流，不会往下游传 null。
 *
 * 【相关 API】 ifPresent() / or() / map()
 * ============================================================================
 */
public class stream {

    public static void main(String[] args) {
        // ① 有值 -> 单元素流
        Stream<String> s1 = Optional.of("hello").stream();
        System.out.println("有值流元素个数: " + s1.count());     // 1

        // ② 空值 -> 空流
        Stream<String> s2 = Optional.<String>empty().stream();
        System.out.println("空流元素个数: " + s2.count());       // 0

        // ③ 摊平 Optional 列表，自动丢弃空容器
        List<Optional<String>> options = Arrays.asList(
                Optional.of("A"),
                Optional.empty(),
                Optional.of("B"),
                Optional.ofNullable(null));
        List<String> values = options.stream()
                .flatMap(Optional::stream)                       // 关键一行
                .collect(Collectors.toList());
        System.out.println("摊平后的值: " + values);             // [A, B]

        // ④ 在流中继续使用标准操作
        String joined = options.stream()
                .flatMap(Optional::stream)
                .map(String::toLowerCase)
                .collect(Collectors.joining(","));
        System.out.println("流管道结果: " + joined);             // a,b

        // ⑤ Java 8 替代写法（本环境 JDK 17 可直接用 stream()，此处仅作对照）
        Optional<String> opt = Optional.of("x");
        Stream<String> java8Way = opt.map(Stream::of).orElseGet(Stream::empty);
        System.out.println("Java8 替代写法元素数: " + java8Way.count()); // 1
    }

    @Test
    public void testStream() {
        assertEquals(1, Optional.of("x").stream().count());
        assertEquals(0, Optional.<String>empty().stream().count());
        assertEquals("x", Optional.of("x").stream().findFirst().orElse(""));
        assertEquals(2, Arrays.asList(Optional.of("a"), Optional.empty(), Optional.of("b"))
                .stream().flatMap(Optional::stream).count());
    }
}
