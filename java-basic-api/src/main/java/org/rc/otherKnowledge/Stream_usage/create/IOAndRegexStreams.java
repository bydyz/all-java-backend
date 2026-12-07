package org.rc.otherKnowledge.Stream_usage.create;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * BufferedReader.lines() / Files.lines() / Pattern.splitAsStream() —— 从 IO 与正则创建流
 *
 * <p>【方法签名】
 *     Stream&lt;String&gt;  BufferedReader.lines()                      // 逐行读取
 *     static Stream&lt;String&gt; Files.lines(Path path, Charset cs)     // 按行读取文件
 *     Stream&lt;String&gt;  Pattern.splitAsStream(CharSequence input)    // 正则切分
 * </p>
 *
 * <p>【语义】
 *     - BufferedReader.lines()：每一行是流中的一个元素，惰性读取（用到时才读下一行）。
 *     - Files.lines()：直接把文本文件变成行流，底层用 UTF-8 等字符集解码。
 *     - Pattern.splitAsStream()：类似 String.split()，但返回流而不是数组，
 *       避免一次性构造整个数组，适合大字符串。
 * </p>
 *
 * <p>【关键细节 / 必知陷阱】
 *     1. Files.lines() 返回的流持有打开的文件句柄！必须用 try-with-resources 关闭，
 *        否则文件被占用（Windows 上删除/改名会失败），或者句柄泄漏。
 *     2. BufferedReader.lines() 同理：关闭责任在调用方，
 *        用 try (BufferedReader br = ...) 包住整个流水线。
 *     3. IO 流都是"惰性"的：只有终端操作执行时才真正读文件；
 *        因此 try-with-resources 的 try 块必须包含终端操作，不能只创建流就返回。
 *     4. 读取过程中的 IOException 会被包装成 UncheckedIOException 抛出
 *        （因为 Stream 的 lambda 不能抛受检异常）。
 *     5. splitAsStream 不会返回末尾的空串（与 String.split 的默认行为一致）；
 *        需要保留空串时用 pattern.split(input, -1) 再 Arrays.stream。
 * </p>
 */
public class IOAndRegexStreams {

    public static void main(String[] args) throws IOException {
        // 场景1：BufferedReader.lines()——从字符串模拟一个"三行文本"。
        String text = "apple\nbanana\ncherry";
        try (BufferedReader reader = new BufferedReader(new StringReader(text))) {
            List<String> lines = reader.lines()
                    .filter(line -> !line.isEmpty())
                    .map(String::toUpperCase)
                    .toList();
            System.out.println("场景1 行流处理结果 = " + lines); // [APPLE, BANANA, CHERRY]
        }

        // 场景2：Files.lines()——注意 try-with-resources 包住"创建 + 终端操作"全过程。
        Path tempFile = Files.createTempFile("stream-demo-", ".txt");
        try {
            Files.writeString(tempFile, "line1\nline2\nline3", StandardCharsets.UTF_8);
            long count;
            try (Stream<String> fileLines = Files.lines(tempFile, StandardCharsets.UTF_8)) {
                count = fileLines.filter(s -> s.contains("2")).count();
            } // 流在这里被关闭，文件句柄释放
            System.out.println("场景2 文件匹配行数 = " + count); // 1
        } finally {
            Files.deleteIfExists(tempFile); // 如果上面忘了 close，Windows 下这行会删除失败
        }

        // 场景3：Pattern.splitAsStream()——按逗号切分，惰性产生元素。
        Pattern comma = Pattern.compile(",");
        List<String> parts = comma.splitAsStream("a,b,,c")
                .filter(s -> !s.isEmpty())
                .toList();
        System.out.println("场景3 正则切分 = " + parts); // [a, b, c]

        // 场景4：复杂正则切分（按一个或多个空白字符切分）。
        // 注意：输入以空白开头，切分的第一个结果是空串；用 filter 去掉更符合直觉。
        Pattern whitespace = Pattern.compile("\\s+");
        System.out.println("场景4 空白切分（含空串） = "
                + whitespace.splitAsStream("  Java   Stream  Demo ").toList()); // [, Java, Stream, Demo]
        System.out.println("场景4 过滤空串 = " + whitespace.splitAsStream("  Java   Stream  Demo ")
                .filter(s -> !s.isEmpty()).toList()); // [Java, Stream, Demo]

        // 场景5：忘了关闭流的后果演示（仅说明，不建议这样写）。
        // Stream<String> leaked = Files.lines(path); // 句柄一直占用，直到 GC 或程序结束
    }
}
