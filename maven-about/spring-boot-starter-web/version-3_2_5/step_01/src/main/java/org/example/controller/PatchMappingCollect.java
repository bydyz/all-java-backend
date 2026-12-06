package org.example.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import com.fasterxml.jackson.databind.JsonNode;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.MatrixVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

/**
 * PATCH 请求传参方式合集：每一种传参方式一个方法。
 *
 * <pre>
 * 基础路径：/api/patch-collect
 *
 * 【表单 / 查询参数】
 * 1.  @RequestParam 单个/多个参数（表单或查询串）  PATCH /param?keyword=java&amp;page=2
 * 2.  @RequestParam 绑定 List/数组                 PATCH /param/list  (ids=1&amp;ids=2)
 * 3.  @RequestParam Map 取全部表单参数              PATCH /param/map
 * 4.  @RequestParam MultiValueMap 保留重复值        PATCH /param/multi
 * 5.  不写注解（隐式绑定，依赖 -parameters）        PATCH /implicit
 * 6.  @ModelAttribute 绑定到对象                    PATCH /model
 * 7.  @ModelAttribute 绑定到 Map                    PATCH /model/map
 * 8.  @DateTimeFormat 日期时间类型转换              PATCH /date
 *
 * 【路径 / 请求头 / Cookie】
 * 9.  @PathVariable 路径变量                        PATCH /path/100
 * 10. 多个 @PathVariable + 正则约束                 PATCH /path/book/100
 * 11. @PathVariable Map 取全部路径变量              PATCH /path/all/100/tom
 * 12. @MatrixVariable 矩阵变量                      PATCH /matrix/42;color=red
 * 13. @RequestHeader 指定请求头                     PATCH /header
 * 14. @RequestHeader Map 取全部请求头               PATCH /header/map
 * 15. @RequestHeader MultiValueMap                  PATCH /header/multi
 * 16. @CookieValue 读取 Cookie                     PATCH /cookie
 *
 * 【请求体】
 * 17. @RequestBody JSON -&gt; Map                    PATCH /body
 * 18. @RequestBody JSON -&gt; POJO                   PATCH /body/dto
 * 19. @RequestBody JSON 数组 -&gt; List&lt;POJO&gt;         PATCH /body/list
 * 20. @RequestBody String 纯文本                    PATCH /body/text
 * 21. @RequestBody byte[] 二进制                    PATCH /body/bytes
 * 22. @RequestBody JsonNode 树模型                   PATCH /body/json-node
 * 23. HttpEntity&lt;T&gt; 同时拿请求头和请求体            PATCH /entity
 *
 * 【Multipart 文件上传】
 * 24. @RequestPart 单个 MultipartFile               PATCH /upload
 * 25. @RequestPart 多个 MultipartFile + 普通参数     PATCH /upload/multi
 * 26. @RequestPart 文件 + JSON 元数据混合            PATCH /upload/mixed
 *
 * 【原生 Servlet API / 域属性 / 混合】
 * 27. HttpServletRequest 原生 API                   PATCH /servlet
 * 28. HttpSession + @SessionAttribute               PATCH /session/set 然后 PATCH /session
 * 29. @RequestAttribute 请求域属性（由 Filter 写入） PATCH /request-attr
 * 30. 路径变量 + 参数 + 请求头 + 请求体 混合         PATCH /mixed/100
 * 31. 同一路径按 Content-Type 分流                  PATCH /content（JSON 或 form）
 * </pre>
 *
 * <p>提示：表单类接口请用 {@code application/x-www-form-urlencoded}；
 * 文件上传用 {@code multipart/form-data}；JSON 用 {@code application/json}。
 * ⑫ @MatrixVariable 需要在 WebMvcConfigurer 中设置
 * {@code PathMatchConfigurer.setRemoveSemicolonContent(false)} 才会生效。</p>
 */
@RestController
@RequestMapping("/api/patch-collect")
public class PatchMappingCollect {

    // -------------------- 一、表单 / 查询参数 --------------------

    /** ① @RequestParam：从表单或查询字符串取值，支持 required / defaultValue / Optional */
    @PatchMapping("/param")
    public Map<String, Object> param(
            @RequestParam String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam Optional<String> sort) {

        return of(
                "keyword", keyword,
                "status", status,
                "page", page,
                "size", size,
                "sort", sort.orElse("(未传)")
        );
    }

    /** ② @RequestParam 绑定 List / 数组：同名表单字段重复出现，或用逗号分隔 */
    @PatchMapping("/param/list")
    public Map<String, Object> paramList(
            @RequestParam List<Long> ids,
            @RequestParam(required = false) String[] tags) {

        return of("ids", ids, "tags", tags == null ? null : Arrays.toString(tags));
    }

    /** ③ @RequestParam Map：一次性拿到所有表单/查询参数（String -> String） */
    @PatchMapping("/param/map")
    public Map<String, Object> paramMap(@RequestParam Map<String, String> params) {
        return of("params", params);
    }

    /** ④ @RequestParam MultiValueMap：同名参数有多个值时用这个 */
    @PatchMapping("/param/multi")
    public Map<String, Object> paramMulti(@RequestParam MultiValueMap<String, String> params) {
        return of("params", params);
    }

    /** ⑤ 不写任何注解：简单类型默认按参数名从表单/查询串取值（pom.xml 已开启 -parameters） */
    @PatchMapping("/implicit")
    public Map<String, Object> implicit(String name, int age) {
        return of("name", name, "age", age);
    }

    /** ⑥ @ModelAttribute：把一堆表单字段绑定到一个 POJO */
    @PatchMapping("/model")
    public Map<String, Object> model(@ModelAttribute PatchForm form) {
        return of("form", form);
    }

    /** ⑦ @ModelAttribute 绑定到 Map：Spring 6 需要具体类型（接口 Map 无法实例化） */
    @PatchMapping("/model/map")
    public Map<String, Object> modelMap(@ModelAttribute HashMap<String, String> params) {
        return of("params", params);
    }

    /** ⑧ @DateTimeFormat：字符串 -> LocalDate / LocalDateTime 类型转换 */
    @PatchMapping("/date")
    public Map<String, Object> date(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        return of(
                "start", start.format(DateTimeFormatter.ISO_LOCAL_DATE),
                "end", end == null ? "(未传)" : end.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }

    // -------------------- 二、路径 / 请求头 / Cookie --------------------

    /** ⑨ @PathVariable：从 URL 路径模板中取值 */
    @PatchMapping("/path/{id}")
    public Map<String, Object> pathVar(@PathVariable("id") Long id) {
        return of("id", id);
    }

    /** ⑩ 多个 @PathVariable + 正则约束：/{type}/{id} 且 id 必须是数字 */
    @PatchMapping("/path/{type}/{id:\\d+}")
    public Map<String, Object> pathVars(
            @PathVariable("type") String type,
            @PathVariable("id") Long id) {

        return of("type", type, "id", id);
    }

    /** ⑪ @PathVariable Map：一次拿到路径中所有变量 */
    @PatchMapping("/path/all/{id}/{name}")
    public Map<String, Object> allPathVars(@PathVariable Map<String, String> vars) {
        return of("vars", vars);
    }

    /** ⑫ @MatrixVariable：路径片段中的分号参数 /matrix/42;color=red;size=L */
    @PatchMapping("/matrix/{id}")
    public Map<String, Object> matrix(
            @PathVariable("id") Long id,
            @MatrixVariable(value = "color", required = false) String color,
            @MatrixVariable MultiValueMap<String, String> matrixVars) {

        return of("id", id, "color", color, "matrixVars", matrixVars);
    }

    /** ⑬ @RequestHeader：读取指定的请求头 */
    @PatchMapping("/header")
    public Map<String, Object> header(
            @RequestHeader("User-Agent") String userAgent,
            @RequestHeader(value = "X-Token", required = false) String token,
            @RequestHeader(value = "Accept-Language", defaultValue = "zh-CN") String language) {

        return of("userAgent", userAgent, "token", token, "language", language);
    }

    /** ⑭ @RequestHeader Map：读取全部请求头 */
    @PatchMapping("/header/map")
    public Map<String, Object> headerMap(@RequestHeader Map<String, String> headers) {
        return of("headers", headers);
    }

    /** ⑮ @RequestHeader MultiValueMap：请求头同名多值 */
    @PatchMapping("/header/multi")
    public Map<String, Object> headerMulti(@RequestHeader MultiValueMap<String, String> headers) {
        return of("headers", headers);
    }

    /** ⑯ @CookieValue：读取 Cookie（不存在时用 defaultValue / required=false） */
    @PatchMapping("/cookie")
    public Map<String, Object> cookie(
            @CookieValue(value = "sessionId", defaultValue = "") String sessionId,
            @CookieValue(value = "theme", required = false) String theme) {

        return of("sessionId", sessionId, "theme", theme);
    }

    // -------------------- 三、请求体（JSON / 文本 / 二进制） --------------------

    /** ⑰ @RequestBody + JSON：最常用，反序列化成 Map */
    @PatchMapping(value = "/body", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> body(@RequestBody Map<String, Object> body) {
        return of("body", body);
    }

    /** ⑱ @RequestBody + JSON：反序列化成 POJO */
    @PatchMapping(value = "/body/dto", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyDto(@RequestBody PatchDto dto) {
        return of("dto", dto);
    }

    /** ⑲ @RequestBody + JSON 数组：反序列化成 List&lt;POJO&gt; */
    @PatchMapping(value = "/body/list", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyList(@RequestBody List<PatchDto> users) {
        return of("count", users.size(), "users", users);
    }

    /** ⑳ @RequestBody String：接收纯文本 */
    @PatchMapping(value = "/body/text", consumes = MediaType.TEXT_PLAIN_VALUE)
    public Map<String, Object> bodyText(@RequestBody String text) {
        return of("text", text, "length", text.length());
    }

    /** ㉑ @RequestBody byte[]：接收二进制数据 */
    @PatchMapping(value = "/body/bytes", consumes = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public Map<String, Object> bodyBytes(@RequestBody byte[] bytes) {
        return of("size", bytes.length,
                "hexHead", bytes.length == 0 ? "" : Arrays.toString(Arrays.copyOf(bytes, Math.min(8, bytes.length))));
    }

    /** ㉒ @RequestBody JsonNode：保留原始 JSON 树结构，字段不固定时很好用 */
    @PatchMapping(value = "/body/json-node", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyJsonNode(@RequestBody JsonNode node) {
        return of("node", node, "fieldNames", node.size());
    }

    /** ㉓ HttpEntity&lt;T&gt;：一个参数同时拿到请求头和请求体 */
    @PatchMapping(value = "/entity", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> entity(HttpEntity<String> entity) {
        return of(
                "headers", entity.getHeaders().toSingleValueMap(),
                "body", entity.getBody()
        );
    }

    // -------------------- 四、Multipart 文件上传 --------------------

    /** ㉔ @RequestPart：接收单个上传文件 */
    @PatchMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> upload(@RequestPart("file") MultipartFile file) throws IOException {
        return fileInfo(file);
    }

    /** ㉕ @RequestPart List：多文件上传，同时用 @RequestParam 接收普通字段 */
    @PatchMapping(value = "/upload/multi", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> uploadMulti(
            @RequestPart("files") List<MultipartFile> files,
            @RequestParam(value = "description", required = false) String description) {

        List<Map<String, Object>> infos = files.stream().map(this::fileInfo).toList();
        return of("description", description, "count", files.size(), "files", infos);
    }

    /** ㉖ @RequestPart 混合：一个 part 是 JSON 元数据，另一个 part 是文件 */
    @PatchMapping(value = "/upload/mixed", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> uploadMixed(
            @RequestPart("meta") PatchDto meta,
            @RequestPart("file") MultipartFile file) throws IOException {

        Map<String, Object> result = fileInfo(file);
        result.put("meta", meta);
        return result;
    }

    // -------------------- 五、原生 Servlet API / 域属性 / 混合 --------------------

    /** ㉗ 原生 Servlet API：HttpServletRequest 手动取参数、请求头、Cookie */
    @PatchMapping("/servlet")
    public Map<String, Object> servlet(HttpServletRequest request) {
        Map<String, String[]> allParameters = request.getParameterMap();
        Map<String, String> simpleParameters = new LinkedHashMap<>();
        allParameters.forEach((key, values) -> simpleParameters.put(key, Arrays.toString(values)));

        return of(
                "name", request.getParameter("name"),
                "userAgent", request.getHeader("User-Agent"),
                "method", request.getMethod(),
                "requestUri", request.getRequestURI(),
                "parameters", simpleParameters
        );
    }

    /** ㉘-a 先用 HttpSession 写入属性，供 ㉘-b 演示 */
    @PatchMapping("/session/set")
    public Map<String, Object> sessionSet(HttpSession session) {
        session.setAttribute("loginUser", "tom");
        return of("message", "已写入 session: loginUser=tom", "sessionId", session.getId());
    }

    /** ㉘-b @SessionAttribute：从 session 中取属性 */
    @PatchMapping("/session")
    public Map<String, Object> sessionGet(
            @SessionAttribute(name = "loginUser", required = false) String loginUser) {
        return of("loginUser", loginUser);
    }

    /** ㉙ @RequestAttribute：从 request 域取属性（由下面的 Filter 写入 traceId） */
    @PatchMapping("/request-attr")
    public Map<String, Object> requestAttribute(
            @RequestAttribute(name = "traceId", required = false) String traceId) {
        return of("traceId", traceId);
    }

    /** ㉚ 混合传参：路径变量 + 查询参数 + 请求头 + JSON 请求体同时出现在一次请求里 */
    @PatchMapping(value = "/mixed/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> mixed(
            @PathVariable("id") Long id,
            @RequestParam(value = "action", defaultValue = "default") String action,
            @RequestHeader(value = "X-Token", required = false) String token,
            @RequestBody PatchDto dto) {

        return of("id", id, "action", action, "token", token, "dto", dto);
    }

    /** ㉛-a 同一路径：Content-Type 为 application/json 时走这里 */
    @PatchMapping(value = "/content", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> contentJson(@RequestBody Map<String, Object> body) {
        return of("contentType", "application/json", "body", body);
    }

    /** ㉛-b 同一路径：Content-Type 为 application/x-www-form-urlencoded 时走这里 */
    @PatchMapping(value = "/content", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Map<String, Object> contentForm(@RequestParam Map<String, String> params) {
        return of("contentType", "application/x-www-form-urlencoded", "params", params);
    }

    /** @ModelAttribute 绑定的表单对象 */
    @Data
    public static class PatchForm {
        private String keyword;
        private Integer page = 1;
        private Integer size = 10;
        private List<String> tags;
    }

    /** @RequestBody / @RequestPart 反序列化的 JSON 对象 */
    @Data
    public static class PatchDto {
        private String name;
        private Integer age;
        private String email;
    }

    /** ㉙ 为 request 域写入 traceId，仅作用于 /request-attr 这个地址 */
    @Component
    public static class RequestAttributeFilter extends OncePerRequestFilter {
        @Override
        protected void doFilterInternal(HttpServletRequest request,
                                        HttpServletResponse response,
                                        FilterChain filterChain)
                throws ServletException, IOException {
            if (request.getRequestURI().equals("/api/patch-collect/request-attr")) {
                request.setAttribute("traceId", UUID.randomUUID().toString());
            }
            filterChain.doFilter(request, response);
        }
    }

    /** 提取上传文件的基本信息，避免打印文件内容 */
    private Map<String, Object> fileInfo(MultipartFile file) {
        return of(
                "name", file.getName(),
                "originalFilename", file.getOriginalFilename(),
                "contentType", file.getContentType(),
                "size", file.getSize(),
                "empty", file.isEmpty()
        );
    }

    /** 小工具：按顺序拼成 LinkedHashMap，返回值可读性好，也允许 null 值 */
    private static Map<String, Object> of(Object... pairs) {
        Map<String, Object> result = new LinkedHashMap<>();
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            result.put(String.valueOf(pairs[i]), pairs[i + 1]);
        }
        return result;
    }
}
