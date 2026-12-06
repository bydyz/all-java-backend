package org.rc.otherKnowledge.Stream_usage.intermediate;

import java.util.List;
import java.util.stream.Stream;

/**
 * Stream#dropWhile(Predicate&lt;? super T&gt; predicate) —— 中间操作（Java 9 新增）
 *
 * <p>【方法签名】Stream&lt;T&gt; dropWhile(Predicate&lt;? super T&gt; predicate)</p>
 *
 * <p>【语义】
 *     从流头部开始"连续丢弃"满足条件的元素；一旦遇到第一个不满足条件的元素，
 *     就把它及其后面的所有元素全部保留下来（后面不再检查条件）。
 *     与 takeWhile 正好互补。
 * </p>
 *
 * <p>【分类】中间操作 / 有状态 / 非短路（遇到第一个不满足后需要遍历剩余元素）。</p>
 *
 * <p>【与 filter 的关键区别】
 *     filter 会检查所有元素；dropWhile 只丢弃开头连续满足条件的那一段。
 *     例：[1, 2, 3, 2, 1] 丢弃 x &lt; 3：
 *       filter     -> [3]
 *       dropWhile  -> [3, 2, 1]
 * </p>
 *
 * <p>【关键细节 / 陷阱】
 *     1. 对无序流，行为不确定；只在有序流上使用才有明确语义。
 *     2. 如果所有元素都满足条件，返回空流。
 *     3. 第一个元素就不满足条件时，原样返回整个流。
 *     4. dropWhile 是"有状态"的：需要记住"是否已经遇到第一个不满足的元素"，
 *        之后的判断会短路为"全部保留"。
 *     5. 与 takeWhile 组合可把流切成两段：
 *        前半段 takeWhile(cond)，后半段 dropWhile(cond)。
 * </p>
 */
public class DropWhile {

    public static void main(String[] args) {
        // 场景1：丢弃开头连续小于 3 的元素，之后全部保留。
        List<Integer> result = Stream.of(1, 2, 3, 2, 1)
                .dropWhile(n -> n < 3)
                .toList();
        System.out.println("场景1 dropWhile 结果 = " + result); // [3, 2, 1]

        // 场景2：对比 filter——filter 会过滤掉所有小于 3 的元素。
        List<Integer> filtered = Stream.of(1, 2, 3, 2, 1)
                .filter(n -> n < 3 ? false : true)
                .toList();
        System.out.println("场景2 filter 结果 = " + filtered); // [3]

        // 场景3：首元素就不满足条件 -> 全部保留。
        System.out.println("场景3 首元素不满足 = " + Stream.of(5, 1, 2)
                .dropWhile(n -> n < 4).toList()); // [5, 1, 2]

        // 场景4：所有元素都满足条件 -> 空流。
        System.out.println("场景4 全部满足 = " + Stream.of(1, 2, 3)
                .dropWhile(n -> n < 10).toList()); // []

        // 场景5：takeWhile + dropWhile 把流拆成两段（常用于"表头 / 正文"切分）。
        List<String> lines = List.of("header1", "header2", "data1", "data2");
        List<String> headers = lines.stream().takeWhile(s -> s.startsWith("header")).toList();
        List<String> data = lines.stream().dropWhile(s -> s.startsWith("header")).toList();
        System.out.println("场景5 头部 = " + headers); // [header1, header2]
        System.out.println("场景5 正文 = " + data);     // [data1, data2]

        // 场景6：第一个不满足之后，条件不再被检查。
        Stream.of(1, 5, 2)
                .dropWhile(n -> {
                    System.out.println("场景6 检查: " + n);
                    return n < 3;
                })
                .toList();
        // 输出检查 1、检查 5；元素 2 不再检查，直接保留
    }
}
