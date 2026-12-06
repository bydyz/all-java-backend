package org.example.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.MatrixVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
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
 * PUT 请求传参方式合集：每一种传参方式一个方法。
 *
 * <pre>
 * 基础路径：/api/put-collect
 *
 * 【一、查询字符串 / x-www-form-urlencoded】
 * 1.  @RequestParam 单个/多个参数          PUT /param?keyword=java&amp;page=2
 * 2.  @RequestParam 绑定 List/数组         PUT /param/list?ids=1&amp;ids=2&amp;ids=3
 * 3.  @RequestParam Map 取全部参数         PUT /param/map?a=1&amp;b=2
 * 4.  @RequestParam MultiValueMap 保留重复值 PUT /param/multi?tag=a&amp;tag=b
 * 5.  不写注解（隐式绑定，依赖 -parameters） PUT /implicit?name=tom&amp;age=18
 * 6.  @RequestParam MultipartFile 单文件    PUT /file （multipart/form-data）
 * 7.  @RequestParam MultipartFile[] 多文件  PUT /files（multipart/form-data）
 *
 * 【二、URL 路径】
 * 8.  @PathVariable 路径变量               PUT /path/100
 * 9.  多个 @PathVariable + 正则约束         PUT /path/book/100
 * 10. @PathVariable Map 取全部路径变量      PUT /path/all/100/tom
 * 11. @MatrixVariable 矩阵变量             PUT /matrix/42;color=red;size=L
 *
 * 【三、请求头 / Cookie / 域属性】
 * 12. @RequestHeader 指定请求头            PUT /header
 * 13. @RequestHeader Map 取全部请求头      PUT /header/map
 * 14. @RequestHeader MultiValueMap         PUT /header/multi
 * 15. @CookieValue 读取 Cookie             PUT /cookie
 * 16. @SessionAttribute 从 session 取值    PUT /session/set 然后 PUT /session
 * 17. @RequestAttribute 请求域属性         PUT /request-attr（由下面的 Filter 写入）
 *
 * 【四、对象绑定 / 类型转换】
 * 18. @ModelAttribute 绑定到 POJO          PUT /model?keyword=java&amp;page=2
 * 19. @ModelAttribute 嵌套 Map 绑定        PUT /model/map?extras[key]=value
 * 20. @DateTimeFormat 日期时间转换         PUT /date?start=2026-01-01
 *
 * 【五、请求体（PUT 核心用法）】
 * 21. @RequestBody Map（JSON）             PUT /body/map + JSON body
 * 22. @RequestBody POJO（JSON）            PUT /body/pojo + JSON body
 * 23. @RequestBody List（JSON 数组）       PUT /body/list + JSON array
 * 24. @RequestBody String（纯文本）        PUT /body/text + text/plain
 * 25. @RequestBody byte[]（二进制）        PUT /body/binary + application/octet-stream
 * 26. @RequestParam MultiValueMap（表单体） PUT /body/form + x-www-form-urlencoded
 * 27. @PathVariable + @RequestBody 组合    PUT /body/path/100 + JSON body
 * 28. @RequestPart JSON 部分               PUT /part/json（multipart/form-data）
 * 29. @RequestPart 文件部分                PUT /part/file（multipart/form-data）
 * 30. @RequestPart JSON + 文件混合         PUT /part/mixed（multipart/form-data）
 * 31. RequestEntity 拿到完整请求实体       PUT /entity + text/plain
 *
 * 【六、原生 Servlet API】
 * 32. HttpServletRequest 手动取参数/头     PUT /servlet?name=tom
 * </pre>
 *
 * <p>说明：
 * <ul>
 *   <li>@RequestParam 同时支持 URL 查询字符串与 application/x-www-form-urlencoded 请求体。</li>
 *   <li>@MatrixVariable 需在 WebMvcConfigurer 中关闭 removeSemicolonContent 才能真正生效。</li>
 *   <li>演示接口只回显收到的内容，不做任何真实的业务处理。</li>
 * </ul>
 */
@RestController
@RequestMapping("/api/put-collect")
public class PutMappingCollect {

    // ==================== 一、查询字符串 / x-www-form-urlencoded ====================

    /** ① @RequestParam：最常用，从查询字符串或表单取值，支持 required / defaultValue / Optional */
    @PutMapping("/param")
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

    /** ② @RequestParam 绑定 List / 数组：同名参数重复出现，或用逗号分隔 */
    @PutMapping("/param/list")
    public Map<String, Object> paramList(
            @RequestParam List<Long> ids,
            @RequestParam(required = false) String[] tags) {

        return of(
                "ids", ids,
                "tags", tags == null ? null : Arrays.asList(tags)
        );
    }

    /** ③ @RequestParam Map：一次性拿到所有请求参数（简单 String -> String） */
    @PutMapping("/param/map")
    public Map<String, Object> paramMap(@RequestParam Map<String, String> params) {
        return of("params", params);
    }

    /** ④ @RequestParam MultiValueMap：同名参数有多个值时用这个 */
    @PutMapping("/param/multi")
    public Map<String, Object> paramMulti(@RequestParam MultiValueMap<String, String> params) {
        return of("params", params);
    }

    /** ⑤ 不写任何注解：简单类型默认按参数名从查询字符串取值（pom.xml 已开启 -parameters） */
    @PutMapping("/implicit")
    public Map<String, Object> implicit(String name, int age) {
        return of("name", name, "age", age);
    }

    /** ⑥ @RequestParam MultipartFile：multipart/form-data 中的单个文件 */
    @PutMapping(value = "/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> file(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "desc", required = false) String desc) {

        return of(
                "desc", desc,
                "filename", String.valueOf(file.getOriginalFilename()),
                "size", file.getSize(),
                "contentType", file.getContentType(),
                "empty", file.isEmpty()
        );
    }

    /** ⑦ @RequestParam MultipartFile[]：multipart/form-data 中的多个文件 */
    @PutMapping(value = "/files", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> files(@RequestParam("files") MultipartFile[] files) {
        List<Map<String, Object>> infos = Arrays.stream(files).map(file -> of(
                "filename", String.valueOf(file.getOriginalFilename()),
                "size", file.getSize(),
                "empty", file.isEmpty()
        )).toList();

        return of("count", files.length, "files", infos);
    }

    // ==================== 二、URL 路径 ====================

    /** ⑧ @PathVariable：从 URL 路径模板中取值 */
    @PutMapping("/path/{id}")
    public Map<String, Object> pathVar(@PathVariable("id") Long id) {
        return of("id", id);
    }

    /** ⑨ 多个 @PathVariable + 正则约束：/{type}/{id} 且 id 必须是数字 */
    @PutMapping("/path/{type}/{id:\\d+}")
    public Map<String, Object> pathVars(
            @PathVariable("type") String type,
            @PathVariable("id") Long id) {

        return of("type", type, "id", id);
    }

    /** ⑩ @PathVariable Map：一次拿到路径中所有变量 */
    @PutMapping("/path/all/{id}/{name}")
    public Map<String, Object> allPathVars(@PathVariable Map<String, String> vars) {
        return of("vars", vars);
    }

    /** ⑪ @MatrixVariable：路径片段中的分号参数 /matrix/42;color=red;size=L */
    @PutMapping("/matrix/{id}")
    public Map<String, Object> matrix(
            @PathVariable("id") Long id,
            @MatrixVariable(value = "color", required = false) String color,
            @MatrixVariable MultiValueMap<String, String> matrixVars) {

        return of("id", id, "color", color, "matrixVars", matrixVars);
    }

    // ==================== 三、请求头 / Cookie / 域属性 ====================

    /** ⑫ @RequestHeader：读取指定的请求头 */
    @PutMapping("/header")
    public Map<String, Object> header(
            @RequestHeader("User-Agent") String userAgent,
            @RequestHeader(value = "X-Token", required = false) String token,
            @RequestHeader(value = "Accept-Language", defaultValue = "zh-CN") String language) {

        return of("userAgent", userAgent, "token", token, "language", language);
    }

    /** ⑬ @RequestHeader Map：读取全部请求头 */
    @PutMapping("/header/map")
    public Map<String, Object> headerMap(@RequestHeader Map<String, String> headers) {
        return of("headers", headers);
    }

    /** ⑭ @RequestHeader MultiValueMap：请求头同名多值 */
    @PutMapping("/header/multi")
    public Map<String, Object> headerMulti(@RequestHeader MultiValueMap<String, String> headers) {
        return of("headers", headers);
    }

    /** ⑮ @CookieValue：读取 Cookie（不存在时用 defaultValue / required=false） */
    @PutMapping("/cookie")
    public Map<String, Object> cookie(
            @CookieValue(value = "sessionId", defaultValue = "") String sessionId,
            @CookieValue(value = "theme", required = false) String theme) {

        return of("sessionId", sessionId, "theme", theme);
    }

    /** ⑯-a 先用 HttpSession 写入属性，供 ⑯-b 演示 */
    @PutMapping("/session/set")
    public Map<String, Object> sessionSet(HttpSession session) {
        session.setAttribute("loginUser", "tom");
        return of("message", "已写入 session: loginUser=tom", "sessionId", session.getId());
    }

    /** ⑯-b @SessionAttribute：从 session 中取属性 */
    @PutMapping("/session")
    public Map<String, Object> sessionGet(
            @SessionAttribute(name = "loginUser", required = false) String loginUser) {

        return of("loginUser", loginUser);
    }

    /** ⑰ @RequestAttribute：从 request 域取属性（由下面的 Filter 写入 traceId） */
    @PutMapping("/request-attr")
    public Map<String, Object> requestAttribute(
            @RequestAttribute(name = "traceId", required = false) String traceId) {

        return of("traceId", traceId);
    }

    // ==================== 四、对象绑定 / 类型转换 ====================

    /** ⑱ @ModelAttribute：把一堆查询参数或表单字段绑定到一个 POJO */
    @PutMapping("/model")
    public Map<String, Object> model(@ModelAttribute UpdateForm form) {
        return of("form", form);
    }

    /** ⑲ @ModelAttribute 嵌套 Map 绑定：把 extras[key]=value 形式的参数绑定到对象的 Map 字段 */
    @PutMapping("/model/map")
    public Map<String, Object> modelMap(@ModelAttribute MapForm form) {
        return of("extras", form.getExtras());
    }

    /** ⑳ @DateTimeFormat：字符串 -> LocalDate / LocalDateTime 类型转换 */
    @PutMapping("/date")
    public Map<String, Object> date(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        return of(
                "start", start.format(DateTimeFormatter.ISO_LOCAL_DATE),
                "end", end == null ? "(未传)" : end.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }

    // ==================== 五、请求体（PUT 核心用法） ====================

    /** ㉑ @RequestBody Map：JSON 请求体直接收成 Map */
    @PutMapping(value = "/body/map", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyMap(@RequestBody Map<String, Object> body) {
        return of("body", body);
    }

    /** ㉒ @RequestBody POJO：JSON 请求体绑定成对象 */
    @PutMapping(value = "/body/pojo", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyPojo(@RequestBody UpdateMeta meta) {
        return of("meta", meta);
    }

    /** ㉓ @RequestBody List：JSON 数组请求体绑定成对象集合 */
    @PutMapping(value = "/body/list", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyList(@RequestBody List<UpdateItem> items) {
        return of("count", items.size(), "items", items);
    }

    /** ㉔ @RequestBody String：拿到原始请求体文本 */
    @PutMapping(value = "/body/text", consumes = MediaType.TEXT_PLAIN_VALUE)
    public Map<String, Object> bodyText(@RequestBody String body) {
        return of("body", body);
    }

    /** ㉕ @RequestBody byte[]：拿到二进制请求体 */
    @PutMapping(value = "/body/binary", consumes = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public Map<String, Object> bodyBinary(@RequestBody byte[] body) {
        return of("length", body.length, "body", Arrays.toString(body));
    }

    /**
     * ㉖ application/x-www-form-urlencoded 表单请求体：用 @RequestParam MultiValueMap 接收。
     * 注意：Spring Framework 6.1（Spring Boot 3.2）起，表单数据不再走 @RequestBody，
     * 容器会直接解析成请求参数，因此这里必须用 @RequestParam 才能拿到重复字段。
     */
    @PutMapping(value = "/body/form", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Map<String, Object> bodyForm(@RequestParam MultiValueMap<String, String> form) {
        return of("form", form);
    }

    /** ㉗ @PathVariable + @RequestBody 组合：RESTful 更新接口最常见的写法 */
    @PutMapping(value = "/body/path/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyWithPath(
            @PathVariable("id") Long id,
            @RequestBody UpdateMeta meta) {

        return of("id", id, "meta", meta);
    }

    /** ㉘ @RequestPart：multipart/form-data 中的 JSON 部分 */
    @PutMapping(value = "/part/json", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> partJson(@RequestPart("meta") UpdateMeta meta) {
        return of("meta", meta);
    }

    /** ㉙ @RequestPart：multipart/form-data 中的文件部分 */
    @PutMapping(value = "/part/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> partFile(@RequestPart("file") MultipartFile file) {
        return of(
                "filename", String.valueOf(file.getOriginalFilename()),
                "size", file.getSize(),
                "contentType", file.getContentType()
        );
    }

    /** ㉚ @RequestPart JSON + 文件混合： multipart/form-data 同时传对象和文件 */
    @PutMapping(value = "/part/mixed", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> partMixed(
            @RequestPart("meta") UpdateMeta meta,
            @RequestPart("file") MultipartFile file) {

        return of(
                "meta", meta,
                "filename", String.valueOf(file.getOriginalFilename()),
                "size", file.getSize()
        );
    }

    /** ㉛ RequestEntity：一次拿到请求行、请求头和请求体（HttpEntity 的子类） */
    @PutMapping(value = "/entity", consumes = MediaType.TEXT_PLAIN_VALUE)
    public Map<String, Object> entity(RequestEntity<String> request) {
        return of(
                "method", String.valueOf(request.getMethod()),
                "url", String.valueOf(request.getUrl()),
                "headers", new LinkedHashMap<String, List<String>>(request.getHeaders()),
                "body", request.getBody()
        );
    }

    // ==================== 六、原生 Servlet API ====================

    /** ㉜ 原生 Servlet API：HttpServletRequest 手动取参数、请求头、Cookie */
    @PutMapping("/servlet")
    public Map<String, Object> servlet(HttpServletRequest request) {
        Map<String, String[]> allParameters = request.getParameterMap();
        Map<String, String> simpleParameters = new LinkedHashMap<>();
        allParameters.forEach((key, values) -> simpleParameters.put(key, Arrays.toString(values)));

        return of(
                "name", request.getParameter("name"),
                "userAgent", request.getHeader("User-Agent"),
                "method", request.getMethod(),
                "requestUri", request.getRequestURI(),
                "contentType", request.getContentType(),
                "parameters", simpleParameters
        );
    }

    // ==================== 内部类 / 辅助工具 ====================

    /** 查询表单 POJO：配合 ⑱ @ModelAttribute 使用 */
    @Data
    public static class UpdateForm {
        private String keyword;
        private Integer page = 1;
        private Integer size = 10;
        private List<String> tags;
    }

    /** 带 Map 字段的 POJO：配合 ⑲ 演示 extras[key]=value 形式的绑定 */
    @Data
    public static class MapForm {
        private Map<String, String> extras = new LinkedHashMap<>();
    }

    /** JSON 请求体 POJO：配合 ㉒ / ㉘ / ㉙ / ㉚ 使用 */
    @Data
    public static class UpdateMeta {
        private String title;
        private String description;
    }

    /** JSON 数组元素 POJO：配合 ㉓ 使用 */
    @Data
    public static class UpdateItem {
        private Long id;
        private String name;
        private Integer quantity;
    }

    /** 为 ⑰ 写入 request 域属性，仅作用于 /request-attr 这个地址 */
    @Component
    public static class RequestAttributeFilter extends OncePerRequestFilter {
        @Override
        protected void doFilterInternal(HttpServletRequest request,
                                        HttpServletResponse response,
                                        FilterChain filterChain)
                throws ServletException, IOException {
            if (request.getRequestURI().equals("/api/put-collect/request-attr")) {
                request.setAttribute("traceId", UUID.randomUUID().toString());
            }
            filterChain.doFilter(request, response);
        }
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
