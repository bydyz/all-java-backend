package org.example.controller;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyEmitter;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Controller 方法返回值类型合集：每一种返回类型一个方法。
 *
 * <pre>
 * 基础路径：/api/return-type-collect
 *
 * 【JSON / 数据结构】
 * 1.  Map&lt;String,Object&gt;            GET /map
 * 2.  POJO                            GET /dto
 * 3.  统一响应包装 Result&lt;T&gt;         GET /result
 * 4.  List&lt;T&gt;                       GET /list
 * 5.  数组 T[]                        GET /array
 * 6.  基本类型 int                    GET /int
 * 7.  基本类型 boolean                GET /boolean
 * 8.  String                          GET /string
 * 9.  JsonNode / ObjectNode           GET /json-node
 * 10. Optional&lt;T&gt;                    GET /optional
 *
 * 【状态码 / 响应头控制】
 * 11. ResponseEntity&lt;T&gt;              GET /response-entity
 * 12. ResponseEntity + Location       GET /created
 * 13. ResponseEntity&lt;Void&gt;           GET /no-content
 * 14. @ResponseStatus + void          GET /response-status
 * 15. HttpEntity&lt;T&gt;                   GET /http-entity
 * 16. ResponseEntity + 自定义响应头   GET /custom-headers
 * 17. void                            GET /void
 *
 * 【二进制 / 文件】
 * 18. byte[]                          GET /bytes
 * 19. Resource                        GET /resource
 *
 * 【异步 / 流式】
 * 20. Callable&lt;T&gt;                     GET /callable
 * 21. CompletableFuture&lt;T&gt;            GET /completable-future
 * 22. DeferredResult&lt;T&gt;               GET /deferred-result
 * 23. StreamingResponseBody           GET /streaming
 * 24. ResponseBodyEmitter             GET /emitter
 * 25. SseEmitter                      GET /sse
 *
 * 【异常返回】
 * 26. @ExceptionHandler + ResponseEntity  GET /exception
 *
 * 【从 AllInOne 迁移过来的补充写法】
 * 27. 显式 @ResponseBody（@RestController 下冗余，仅作展示）  GET /response-body
 * 28. @ExceptionHandler + @ResponseStatus + Map                GET /illegal-argument
 * </pre>
 *
 * <p>在 {@code @RestController} 下，普通返回值交给 HttpMessageConverter 写入响应体；
 * 异步/流式返回值由 Spring MVC 的异步处理机制接管；{@code ResponseEntity} 由
 * HttpEntityMethodProcessor 处理，可同时控制状态码、响应头和响应体。</p>
 */
@RestController
@RequestMapping("/api/return-type-collect")
public class ReturnTypeCollect {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    // -------------------- 一、JSON / 数据结构 --------------------

    /** ① Map：最常用，字段不固定时直接拼装 JSON 对象 */
    @GetMapping("/map")
    public Map<String, Object> map() {
        return of("type", "Map", "message", "动态 JSON 对象", "value", 2026);
    }

    /** ② POJO：字段固定时定义 DTO，由 Jackson 序列化为 JSON 对象 */
    @GetMapping("/dto")
    public UserDto dto() {
        return new UserDto(1L, "tom", "tom@example.com");
    }

    /** ③ 统一响应包装：实际项目最常用的结构 {code, message, data, timestamp} */
    @GetMapping("/result")
    public Result<UserDto> result() {
        return Result.ok(new UserDto(2L, "jerry", "jerry@example.com"));
    }

    /** ④ List：JSON 数组 */
    @GetMapping("/list")
    public List<UserDto> list() {
        return List.of(
                new UserDto(1L, "tom", "tom@example.com"),
                new UserDto(2L, "jerry", "jerry@example.com"));
    }

    /** ⑤ 数组：同样序列化为 JSON 数组 */
    @GetMapping("/array")
    public String[] array() {
        return new String[]{"java", "spring", "boot"};
    }

    /** ⑥ 基本类型 int：直接输出数字 */
    @GetMapping("/int")
    public int intValue() {
        return 2026;
    }

    /** ⑦ 基本类型 boolean：直接输出 true / false */
    @GetMapping("/boolean")
    public boolean booleanValue() {
        return true;
    }

    /** ⑧ String：在 @RestController 下是响应体文本，不是视图名 */
    @GetMapping("/string")
    public String string() {
        return "hello, String 在 @RestController 下是响应体文本";
    }

    /** ⑨ ObjectNode：Jackson 树模型，字段完全动态时很方便 */
    @GetMapping("/json-node")
    public ObjectNode jsonNode() {
        ObjectNode node = MAPPER.createObjectNode();
        node.put("code", 0);
        node.put("message", "ok");
        node.putArray("tags").add("java").add("spring").add("boot");
        return node;
    }

    /** ⑩ Optional：值为空时 Spring 直接返回 404，不用手动判空 */
    @GetMapping("/optional")
    public Optional<UserDto> optional() {
        return Optional.of(new UserDto(3L, "alice", "alice@example.com"));
    }

    // -------------------- 二、状态码 / 响应头控制 --------------------

    /** ⑪ ResponseEntity：最灵活，可同时控制状态码、头和体 */
    @GetMapping("/response-entity")
    public ResponseEntity<UserDto> responseEntity() {
        return ResponseEntity.ok(new UserDto(4L, "bob", "bob@example.com"));
    }

    /** ⑫ ResponseEntity + Location：201 Created，资源创建成功场景 */
    @GetMapping("/created")
    public ResponseEntity<UserDto> created() {
        return ResponseEntity
                .created(URI.create("/api/return-type-collect/dto/5"))
                .body(new UserDto(5L, "lucy", "lucy@example.com"));
    }

    /** ⑬ ResponseEntity&lt;Void&gt;：204 No Content，成功但无响应体 */
    @GetMapping("/no-content")
    public ResponseEntity<Void> noContent() {
        return ResponseEntity.noContent().build();
    }

    /** ⑭ @ResponseStatus + void：静态状态码写在注解上，响应体为空 */
    @GetMapping("/response-status")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void responseStatus() {
        // 状态码 202 由 @ResponseStatus 设置，无需在方法体内处理
    }

    /** ⑮ HttpEntity：一个返回值同时携带响应头和响应体 */
    @GetMapping("/http-entity")
    public HttpEntity<Map<String, Object>> httpEntity() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Custom-Header", "from-http-entity");
        return new HttpEntity<>(of("type", "HttpEntity", "message", "头 + 体一起返回"), headers);
    }

    /** ⑯ ResponseEntity + 自定义头：只带头不带体，比如返回 X-Request-Id */
    @GetMapping("/custom-headers")
    public ResponseEntity<Void> customHeaders() {
        return ResponseEntity.ok()
                .header("X-Request-Id", UUID.randomUUID().toString())
                .header("X-Message", "only headers, no body")
                .build();
    }

    /** ⑰ void：无任何响应体，状态码默认 200 */
    @GetMapping("/void")
    public void voidReturn() {
        // 空响应体
    }

    // -------------------- 三、二进制 / 文件 --------------------

    /** ⑱ byte[]：二进制数据，由 ByteArrayHttpMessageConverter 处理 */
    @GetMapping(value = "/bytes", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public byte[] bytes() {
        return "binary demo".getBytes(StandardCharsets.UTF_8);
    }

    /** ⑲ Resource：文件下载，用 Content-Disposition 指定下载文件名 */
    @GetMapping("/resource")
    public ResponseEntity<Resource> resource() {
        Resource resource = new ByteArrayResource(
                "id,name\n1,tom\n2,jerry\n".getBytes(StandardCharsets.UTF_8));
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=users.csv")
                .body(resource);
    }

    // -------------------- 四、异步 / 流式 --------------------

    /** ⑳ Callable：交给 MVC 的异步线程池执行，不占用 Tomcat 请求线程 */
    @GetMapping("/callable")
    public Callable<Map<String, Object>> callable() {
        return () -> of("type", "Callable", "thread", Thread.currentThread().getName());
    }

    /** ㉑ CompletableFuture：异步计算完成后再写出响应 */
    @GetMapping("/completable-future")
    public CompletableFuture<Map<String, Object>> completableFuture() {
        return CompletableFuture.supplyAsync(
                () -> of("type", "CompletableFuture", "thread", Thread.currentThread().getName()));
    }

    /** ㉒ DeferredResult：异步结果由别的线程稍后 setResult，适合长轮询 */
    @GetMapping("/deferred-result")
    public DeferredResult<Map<String, Object>> deferredResult() {
        DeferredResult<Map<String, Object>> result = new DeferredResult<>(5000L);
        CompletableFuture.delayedExecutor(100, TimeUnit.MILLISECONDS).execute(
                () -> result.setResult(of("type", "DeferredResult", "thread", Thread.currentThread().getName())));
        return result;
    }

    /** ㉓ StreamingResponseBody：边计算边写入输出流，适合大文件/长任务 */
    @GetMapping(value = "/streaming", produces = MediaType.TEXT_PLAIN_VALUE)
    public StreamingResponseBody streamingBody() {
        return outputStream -> {
            for (int i = 1; i <= 5; i++) {
                outputStream.write(("chunk-" + i + "\n").getBytes(StandardCharsets.UTF_8));
                outputStream.flush();
            }
        };
    }

    /** ㉔ ResponseBodyEmitter：分多次 send 推送数据，全部发完再 complete */
    @GetMapping(value = "/emitter", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseBodyEmitter emitter() {
        ResponseBodyEmitter emitter = new ResponseBodyEmitter();
        try {
            emitter.send("part-1\n");
            emitter.send("part-2\n");
            emitter.complete();
        } catch (IOException e) {
            emitter.completeWithError(e);
        }
        return emitter;
    }

    /** ㉕ SseEmitter：Server-Sent Events，服务端单向事件流 */
    @GetMapping(value = "/sse", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter sse() {
        SseEmitter emitter = new SseEmitter(10_000L);
        try {
            for (int i = 1; i <= 3; i++) {
                emitter.send(SseEmitter.event().name("message").data("event-" + i));
            }
            emitter.complete();
        } catch (IOException e) {
            emitter.completeWithError(e);
        }
        return emitter;
    }

    // -------------------- 五、异常返回 --------------------

    /** ㉖-a 故意抛异常，交给下面的 @ExceptionHandler 处理 */
    @GetMapping("/exception")
    public Map<String, Object> exception() {
        throw new DemoException("模拟业务异常");
    }

    /** ㉖-b 异常处理方法的返回值同样支持普通对象 / ResponseEntity 等结构 */
    @ExceptionHandler(DemoException.class)
    public ResponseEntity<Map<String, Object>> handleDemoException(DemoException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(of("code", 400, "message", e.getMessage()));
    }

    // -------------------- 六、从 AllInOne 迁移的补充写法 --------------------

    /** ㉗ 显式 @ResponseBody：@RestController 下已隐式生效，这里显式写出仅作展示（来自 AllInOne#responseBody） */
    @GetMapping("/response-body")
    @ResponseBody
    public String responseBody() {
        return "plain text";
    }

    /** ㉘-a 故意抛 IllegalArgumentException，触发下面的异常处理器（来自 AllInOne#handleIllegalArgument） */
    @GetMapping("/illegal-argument")
    public Map<String, Object> illegalArgument() {
        throw new IllegalArgumentException("模拟参数错误");
    }

    /** ㉘-b @ExceptionHandler + @ResponseStatus：静态状态码 + Map 响应体 */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleIllegalArgument(IllegalArgumentException ex) {
        return of("error", String.valueOf(ex.getMessage()));
    }

    /** 统一响应包装：code / message / data / timestamp */
    @Data
    public static class Result<T> {
        private int code;
        private String message;
        private T data;
        private LocalDateTime timestamp = LocalDateTime.now();

        public static <T> Result<T> ok(T data) {
            Result<T> result = new Result<>();
            result.setCode(0);
            result.setMessage("ok");
            result.setData(data);
            return result;
        }
    }

    /** JSON 对象的 DTO */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserDto {
        private Long id;
        private String name;
        private String email;
    }

    /** 用于演示异常返回的自定义异常 */
    public static class DemoException extends RuntimeException {
        public DemoException(String message) {
            super(message);
        }
    }

    /** 小工具：按顺序拼成 LinkedHashMap，返回值可读性好，也允许 null 值 */
    private static Map<String, Object> of(Object... pairs) {
        System.out.println("pairs = " + java.util.Arrays.toString(pairs));
        Map<String, Object> result = new LinkedHashMap<>();
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            result.put(String.valueOf(pairs[i]), pairs[i + 1]);
        }
        return result;
    }
}
