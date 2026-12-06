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

import com.fasterxml.jackson.databind.JsonNode;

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
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.MatrixVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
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
 * DELETE 请求传参方式合集：每一种传参方式一个方法。
 *
 * <pre>
 * 基础路径：/api/delete-collect
 *
 * 【一、查询字符串 / x-www-form-urlencoded】
 * 1.  @RequestParam 单个/多个参数           DELETE /param?keyword=java&amp;page=2
 * 2.  @RequestParam 绑定 List/数组          DELETE /param/list?ids=1&amp;ids=2&amp;ids=3
 * 3.  @RequestParam Map 取全部参数          DELETE /param/map?a=1&amp;b=2
 * 4.  @RequestParam MultiValueMap 保留重复值 DELETE /param/multi?tag=a&amp;tag=b
 * 5.  不写注解（隐式绑定，依赖 -parameters）  DELETE /implicit?name=tom&amp;age=18
 * 6.  @RequestParam MultipartFile 单文件     DELETE /file（multipart/form-data）
 * 7.  @RequestParam MultipartFile[] 多文件   DELETE /files（multipart/form-data）
 *
 * 【二、URL 路径】
 * 8.  @PathVariable 路径变量                DELETE /path/100
 * 9.  多个 @PathVariable + 正则约束          DELETE /path/book/100
 * 10. @PathVariable Map 取全部路径变量       DELETE /path/all/100/tom
 * 11. @MatrixVariable 矩阵变量              DELETE /matrix/42;color=red;size=L
 *
 * 【三、请求头 / Cookie / 域属性】
 * 12. @RequestHeader 指定请求头             DELETE /header
 * 13. @RequestHeader Map 取全部请求头       DELETE /header/map
 * 14. @RequestHeader MultiValueMap          DELETE /header/multi
 * 15. @CookieValue 读取 Cookie              DELETE /cookie
 * 16. @SessionAttribute 从 session 取值     DELETE /session/set 然后 DELETE /session
 * 17. @RequestAttribute 请求域属性          DELETE /request-attr（由下面的 Filter 写入）
 *
 * 【四、对象绑定 / 类型转换】
 * 18. @ModelAttribute 绑定到 POJO           DELETE /model?keyword=java&amp;page=2
 * 19. @ModelAttribute 嵌套 Map 绑定         DELETE /model/map?extras[key]=value
 * 20. @DateTimeFormat 日期时间转换          DELETE /date?start=2026-01-01
 *
 * 【五、请求体（DELETE 也可携带 body）】
 * 21. @RequestBody Map（JSON）              DELETE /body/map + JSON body
 * 22. @RequestBody POJO（JSON）             DELETE /body/pojo + JSON body
 * 23. @RequestBody List（JSON 数组）        DELETE /body/list + JSON array
 * 24. @RequestBody JsonNode（JSON 树）      DELETE /body/json-node + JSON body
 * 25. @RequestBody String（纯文本）         DELETE /body/text + text/plain
 * 26. @RequestBody byte[]（二进制）         DELETE /body/binary + application/octet-stream
 * 27. @RequestBody MultiValueMap（表单）    DELETE /body/form + x-www-form-urlencoded
 * 28. @PathVariable + @RequestBody 组合     DELETE /body/path/100 + JSON body
 * 29. @RequestPart JSON 部分                DELETE /part/json（multipart/form-data）
 * 30. @RequestPart 文件部分                 DELETE /part/file（multipart/form-data）
 * 31. @RequestPart JSON + 文件混合          DELETE /part/mixed（multipart/form-data）
 * 32. RequestEntity 拿到完整请求实体        DELETE /entity + text/plain
 *
 * 【六、原生 Servlet API】
 * 33. HttpServletRequest 手动取参数/头      DELETE /servlet?name=tom
 * </pre>
 *
 * <p>说明：
 * <ul>
 *   <li>@RequestParam 同时支持 URL 查询字符串与 application/x-www-form-urlencoded 请求体。</li>
 *   <li>@MatrixVariable 需在 WebMvcConfigurer 中关闭 removeSemicolonContent 才能真正生效。</li>
 *   <li>DELETE 携带请求体在语义上并不常用，但 HTTP 规范并未禁止，Spring MVC 可以正常解析。</li>
 *   <li>演示接口只回显收到的内容，不做任何真实的业务处理。</li>
 * </ul>
 */
@RestController
@RequestMapping("/api/delete-collect")
public class DeleteMappingCollect {

    // ==================== 一、查询字符串 / x-www-form-urlencoded ====================

    /** ① @RequestParam：最常用，从查询字符串或表单取值，支持 required / defaultValue / Optional */
    @DeleteMapping("/param")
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
    @DeleteMapping("/param/list")
    public Map<String, Object> paramList(
            @RequestParam List<Long> ids,
            @RequestParam(required = false) String[] tags) {

        return of(
                "ids", ids,
                "tags", tags == null ? null : Arrays.asList(tags)
        );
    }

    /** ③ @RequestParam Map：一次性拿到所有请求参数（简单 String -> String） */
    @DeleteMapping("/param/map")
    public Map<String, Object> paramMap(@RequestParam Map<String, String> params) {
        return of("params", params);
    }

    /** ④ @RequestParam MultiValueMap：同名参数有多个值时用这个 */
    @DeleteMapping("/param/multi")
    public Map<String, Object> paramMulti(@RequestParam MultiValueMap<String, String> params) {
        return of("params", params);
    }

    /** ⑤ 不写任何注解：简单类型默认按参数名从查询字符串取值（pom.xml 已开启 -parameters） */
    @DeleteMapping("/implicit")
    public Map<String, Object> implicit(String name, int age) {
        return of("name", name, "age", age);
    }

    /** ⑥ @RequestParam MultipartFile：multipart/form-data 中的单个文件 */
    @DeleteMapping(value = "/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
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
    @DeleteMapping(value = "/files", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> files(@RequestParam("files") MultipartFile[] files) {
        List<Map<String, Object>> infos = Arrays.stream(files).map(file -> of(
                "filename", String.valueOf(file.getOriginalFilename()),
                "size", file.getSize(),
                "empty", file.isEmpty()
        )).toList();

        return of("count", files.length, "files", infos);
    }

    // ==================== 二、URL 路径 ====================

    /** ⑧ @PathVariable：从 URL 路径模板中取值，RESTful 删除最常用 */
    @DeleteMapping("/path/{id}")
    public Map<String, Object> pathVar(@PathVariable("id") Long id) {
        return of("id", id);
    }

    /** ⑨ 多个 @PathVariable + 正则约束：/{type}/{id} 且 id 必须是数字 */
    @DeleteMapping("/path/{type}/{id:\\d+}")
    public Map<String, Object> pathVars(
            @PathVariable("type") String type,
            @PathVariable("id") Long id) {

        return of("type", type, "id", id);
    }

    /** ⑩ @PathVariable Map：一次拿到路径中所有变量 */
    @DeleteMapping("/path/all/{id}/{name}")
    public Map<String, Object> allPathVars(@PathVariable Map<String, String> vars) {
        return of("vars", vars);
    }

    /** ⑪ @MatrixVariable：路径片段中的分号参数 /matrix/42;color=red;size=L */
    @DeleteMapping("/matrix/{id}")
    public Map<String, Object> matrix(
            @PathVariable("id") Long id,
            @MatrixVariable(value = "color", required = false) String color,
            @MatrixVariable MultiValueMap<String, String> matrixVars) {

        return of("id", id, "color", color, "matrixVars", matrixVars);
    }

    // ==================== 三、请求头 / Cookie / 域属性 ====================

    /** ⑫ @RequestHeader：读取指定的请求头 */
    @DeleteMapping("/header")
    public Map<String, Object> header(
            @RequestHeader("User-Agent") String userAgent,
            @RequestHeader(value = "X-Token", required = false) String token,
            @RequestHeader(value = "Accept-Language", defaultValue = "zh-CN") String language) {

        return of("userAgent", userAgent, "token", token, "language", language);
    }

    /** ⑬ @RequestHeader Map：读取全部请求头 */
    @DeleteMapping("/header/map")
    public Map<String, Object> headerMap(@RequestHeader Map<String, String> headers) {
        return of("headers", headers);
    }

    /** ⑭ @RequestHeader MultiValueMap：请求头同名多值 */
    @DeleteMapping("/header/multi")
    public Map<String, Object> headerMulti(@RequestHeader MultiValueMap<String, String> headers) {
        return of("headers", headers);
    }

    /** ⑮ @CookieValue：读取 Cookie（不存在时用 defaultValue / required=false） */
    @DeleteMapping("/cookie")
    public Map<String, Object> cookie(
            @CookieValue(value = "sessionId", defaultValue = "") String sessionId,
            @CookieValue(value = "theme", required = false) String theme) {

        return of("sessionId", sessionId, "theme", theme);
    }

    /** ⑯-a 先用 HttpSession 写入属性，供 ⑯-b 演示 */
    @DeleteMapping("/session/set")
    public Map<String, Object> sessionSet(HttpSession session) {
        session.setAttribute("loginUser", "tom");
        return of("message", "已写入 session: loginUser=tom", "sessionId", session.getId());
    }

    /** ⑯-b @SessionAttribute：从 session 中取属性 */
    @DeleteMapping("/session")
    public Map<String, Object> sessionGet(
            @SessionAttribute(name = "loginUser", required = false) String loginUser) {

        return of("loginUser", loginUser);
    }

    /** ⑰ @RequestAttribute：从 request 域取属性（由下面的 Filter 写入 traceId） */
    @DeleteMapping("/request-attr")
    public Map<String, Object> requestAttribute(
            @RequestAttribute(name = "traceId", required = false) String traceId) {

        return of("traceId", traceId);
    }

    // ==================== 四、对象绑定 / 类型转换 ====================

    /** ⑱ @ModelAttribute：把一堆查询参数或表单字段绑定到一个 POJO */
    @DeleteMapping("/model")
    public Map<String, Object> model(@ModelAttribute DeleteForm form) {
        return of("form", form);
    }

    /** ⑲ @ModelAttribute 嵌套 Map 绑定：把 extras[key]=value 形式的参数绑定到对象的 Map 字段 */
    @DeleteMapping("/model/map")
    public Map<String, Object> modelMap(@ModelAttribute MapForm form) {
        return of("extras", form.getExtras());
    }

    /** ⑳ @DateTimeFormat：字符串 -> LocalDate / LocalDateTime 类型转换 */
    @DeleteMapping("/date")
    public Map<String, Object> date(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        return of(
                "start", start.format(DateTimeFormatter.ISO_LOCAL_DATE),
                "end", end == null ? "(未传)" : end.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }

    // ==================== 五、请求体（DELETE 也可携带 body） ====================

    /** ㉑ @RequestBody Map：JSON 请求体直接收成 Map */
    @DeleteMapping(value = "/body/map", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyMap(@RequestBody Map<String, Object> body) {
        return of("body", body);
    }

    /** ㉒ @RequestBody POJO：JSON 请求体绑定成对象 */
    @DeleteMapping(value = "/body/pojo", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyPojo(@RequestBody DeleteMeta meta) {
        return of("meta", meta);
    }

    /** ㉓ @RequestBody List：JSON 数组请求体绑定成对象集合，适合批量删除 */
    @DeleteMapping(value = "/body/list", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyList(@RequestBody List<DeleteItem> items) {
        return of("count", items.size(), "items", items);
    }

    /** ㉔ @RequestBody JsonNode：以 JSON 树接收，字段不固定时很方便 */
    @DeleteMapping(value = "/body/json-node", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyJsonNode(@RequestBody JsonNode node) {
        return of("node", node);
    }

    /** ㉕ @RequestBody String：拿到原始请求体文本 */
    @DeleteMapping(value = "/body/text", consumes = MediaType.TEXT_PLAIN_VALUE)
    public Map<String, Object> bodyText(@RequestBody String body) {
        return of("body", body);
    }

    /** ㉖ @RequestBody byte[]：拿到二进制请求体 */
    @DeleteMapping(value = "/body/binary", consumes = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public Map<String, Object> bodyBinary(@RequestBody byte[] body) {
        return of("length", body.length, "body", Arrays.toString(body));
    }

    /** ㉗ @RequestBody MultiValueMap：application/x-www-form-urlencoded 请求体（表单编码） */
    @DeleteMapping(value = "/body/form", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Map<String, Object> bodyForm(@RequestBody MultiValueMap<String, String> form) {
        return of("form", form);
    }

    /** ㉘ @PathVariable + @RequestBody 组合：URL 定位资源 + body 携带删除选项 */
    @DeleteMapping(value = "/body/path/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> bodyWithPath(
            @PathVariable("id") Long id,
            @RequestBody DeleteMeta meta) {

        return of("id", id, "meta", meta);
    }

    /** ㉙ @RequestPart：multipart/form-data 中的 JSON 部分 */
    @DeleteMapping(value = "/part/json", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> partJson(@RequestPart("meta") DeleteMeta meta) {
        return of("meta", meta);
    }

    /** ㉚ @RequestPart：multipart/form-data 中的文件部分 */
    @DeleteMapping(value = "/part/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> partFile(@RequestPart("file") MultipartFile file) {
        return of(
                "filename", String.valueOf(file.getOriginalFilename()),
                "size", file.getSize(),
                "contentType", file.getContentType()
        );
    }

    /** ㉛ @RequestPart JSON + 文件混合：multipart/form-data 同时传对象和文件 */
    @DeleteMapping(value = "/part/mixed", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> partMixed(
            @RequestPart("meta") DeleteMeta meta,
            @RequestPart("file") MultipartFile file) {

        return of(
                "meta", meta,
                "filename", String.valueOf(file.getOriginalFilename()),
                "size", file.getSize()
        );
    }

    /** ㉜ RequestEntity：一次拿到请求行、请求头和请求体（HttpEntity 的子类） */
    @DeleteMapping(value = "/entity", consumes = MediaType.TEXT_PLAIN_VALUE)
    public Map<String, Object> entity(RequestEntity<String> request) {
        return of(
                "method", request.getMethod(),
                "url", String.valueOf(request.getUrl()),
                "headers", request.getHeaders(),
                "body", request.getBody()
        );
    }

    // ==================== 六、原生 Servlet API ====================

    /** ㉝ 原生 Servlet API：HttpServletRequest 手动取参数、请求头、Cookie */
    @DeleteMapping("/servlet")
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
    public static class DeleteForm {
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

    /** JSON 请求体 POJO：配合 ㉒ / ㉘ / ㉙ / ㉛ 使用 */
    @Data
    public static class DeleteMeta {
        private String reason;
        private Boolean force;
    }

    /** JSON 数组元素 POJO：配合 ㉓（批量删除）使用 */
    @Data
    public static class DeleteItem {
        private Long id;
        private String name;
    }

    /** 为 ⑰ 写入 request 域属性，仅作用于 /request-attr 这个地址 */
    @Component
    public static class RequestAttributeFilter extends OncePerRequestFilter {
        @Override
        protected void doFilterInternal(HttpServletRequest request,
                                        HttpServletResponse response,
                                        FilterChain filterChain)
                throws ServletException, IOException {
            if (request.getRequestURI().equals("/api/delete-collect/request-attr")) {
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
