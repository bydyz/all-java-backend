package org.example.controller;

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
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.MatrixVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.filter.OncePerRequestFilter;

import lombok.Data;

/**
 * GET 请求传参方式合集：每一种传参方式一个方法。
 *
 * <pre>
 * 基础路径：/api/get-collect
 *
 * 1.  @RequestParam 单个/多个查询参数      GET /param?keyword=java&amp;page=2
 * 2.  @RequestParam 绑定 List/数组         GET /param/list?ids=1&amp;ids=2&amp;ids=3
 * 3.  @RequestParam Map 取全部查询参数      GET /param/map?a=1&amp;b=2
 * 4.  @RequestParam MultiValueMap 保留重复值 GET /param/multi?tag=a&amp;tag=b
 * 5.  不写注解（隐式绑定，依赖 -parameters） GET /implicit?name=tom&amp;age=18
 * 6.  @PathVariable 路径变量                GET /path/100
 * 7.  @PathVariable 多个路径变量 + 正则约束  GET /path/book/100
 * 8.  @PathVariable Map 取全部路径变量       GET /path/all/100/tom
 * 9.  @MatrixVariable 矩阵变量              GET /matrix/42;color=red;size=L
 * 10. @RequestHeader 指定请求头             GET /header
 * 11. @RequestHeader Map 取全部请求头       GET /header/map
 * 12. @RequestHeader MultiValueMap          GET /header/multi
 * 13. @CookieValue 读取 Cookie              GET /cookie
 * 14. @ModelAttribute 绑定到对象            GET /model?keyword=java&amp;page=2
 * 15. @ModelAttribute 嵌套 Map 绑定         GET /model/map?extras[key]=value
 * 16. @DateTimeFormat 日期时间类型转换       GET /date?start=2026-01-01
 * 17. HttpServletRequest 原生 Servlet API   GET /servlet?name=tom
 * 18. HttpSession + @SessionAttribute       GET /session/set 然后 GET /session
 * 19. @RequestAttribute 请求域属性           GET /request-attr（由下面的 Filter 写入）
 * 20. @RequestBody：GET 携带请求体（不推荐） GET /body + JSON body
 * </pre>
 */
@RestController
@RequestMapping("/api/get-collect")
@CrossOrigin(origins = "*") // 类级 CORS 示例（来自 AllInOne）
public class GetMappingCollect {

    /** ① @RequestParam：最常用，从查询字符串取值，支持 required / defaultValue / Optional */
    @GetMapping("/param")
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
    @GetMapping("/param/list")
    public Map<String, Object> paramList(
            @RequestParam List<Long> ids,
            @RequestParam(required = false) List<String> tags) {

        return of("ids", ids, "tags", tags);
    }

    /** ③ @RequestParam Map：一次性拿到所有请求参数（简单 String -> String） */
    @GetMapping("/param/map")
    public Map<String, Object> paramMap(@RequestParam Map<String, String> params) {
        return of("params", params);
    }

    /** ④ @RequestParam MultiValueMap：同名参数有多个值时用这个 */
    @GetMapping("/param/multi")
    public Map<String, Object> paramMulti(@RequestParam MultiValueMap<String, String> params) {
        return of("params", params);
    }

    /** ⑤ 不写任何注解：简单类型默认按参数名从查询字符串取值（pom.xml 已开启 -parameters） */
    @GetMapping("/implicit")
    public Map<String, Object> implicit(String name, int age) {
        return of("name", name, "age", age);
    }

    /** ⑥ @PathVariable：从 URL 路径模板中取值 */
    @GetMapping("/path/{id}")
    public Map<String, Object> pathVar(@PathVariable("id") Long id) {
        return of("id", id);
    }

    /** ⑦ 多个 @PathVariable + 正则约束：/{type}/{id} 且 id 必须是数字 */
    @GetMapping("/path/{type}/{id:\\d+}")
    public Map<String, Object> pathVars(
            @PathVariable("type") String type,
            @PathVariable("id") Long id) {

        return of("type", type, "id", id);
    }

    /** ⑧ @PathVariable Map：一次拿到路径中所有变量 */
    @GetMapping("/path/all/{id}/{name}")
    public Map<String, Object> allPathVars(@PathVariable Map<String, String> vars) {
        return of("vars", vars);
    }

    /** ⑨ @MatrixVariable：路径片段中的分号参数 /pets/42;color=red;size=L */
    @GetMapping("/matrix/{id}")
    public Map<String, Object> matrix(
            @PathVariable("id") Long id,
            @MatrixVariable(value = "color", required = false) String color,
            @MatrixVariable MultiValueMap<String, String> matrixVars) {

        return of("id", id, "color", color, "matrixVars", matrixVars);
    }

    /** ⑩ @RequestHeader：读取指定的请求头 */
    @GetMapping("/header")
    public Map<String, Object> header(
            @RequestHeader("User-Agent") String userAgent,
            @RequestHeader(value = "X-Token", required = false) String token,
            @RequestHeader(value = "Accept-Language", defaultValue = "zh-CN") String language) {

        return of("userAgent", userAgent, "token", token, "language", language);
    }

    /** ⑪ @RequestHeader Map：读取全部请求头 */
    @GetMapping("/header/map")
    public Map<String, Object> headerMap(@RequestHeader Map<String, String> headers) {
        return of("headers", headers);
    }

    /** ⑫ @RequestHeader MultiValueMap：请求头同名多值 */
    @GetMapping("/header/multi")
    public Map<String, Object> headerMulti(@RequestHeader MultiValueMap<String, String> headers) {
        return of("headers", headers);
    }

    /** ⑬ @CookieValue：读取 Cookie（不存在时用 defaultValue / required=false） */
    @GetMapping("/cookie")
    public Map<String, Object> cookie(
            @CookieValue(value = "sessionId", defaultValue = "") String sessionId,
            @CookieValue(value = "theme", required = false) String theme) {

        return of("sessionId", sessionId, "theme", theme);
    }

    /** ⑭ @ModelAttribute：把一堆查询参数绑定到一个 POJO */
    @GetMapping("/model")
    public Map<String, Object> model(@ModelAttribute QueryCondition condition) {
        return of("condition", condition);
    }

    /** ⑮ @ModelAttribute 嵌套 Map 绑定：把 extras[key]=value 形式的参数绑定到对象的 Map 字段 */
    @GetMapping("/model/map")
    public Map<String, Object> modelMap(@ModelAttribute MapCondition condition) {
        return of("extras", condition.getExtras());
    }

    /** ⑯ @DateTimeFormat：字符串 -> LocalDate / LocalDateTime 类型转换 */
    @GetMapping("/date")
    public Map<String, Object> date(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        return of(
                "start", start.format(DateTimeFormatter.ISO_LOCAL_DATE),
                "end", end == null ? "(未传)" : end.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }

    /** ⑰ 原生 Servlet API：HttpServletRequest 手动取参数、请求头、Cookie */
    @GetMapping("/servlet")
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

    /** ⑱-a 先用 HttpSession 写入属性，供 ⑱-b 演示 */
    @GetMapping("/session/set")
    public Map<String, Object> sessionSet(HttpSession session) {
        session.setAttribute("loginUser", "tom");
        return of("message", "已写入 session: loginUser=tom", "sessionId", session.getId());
    }

    /** ⑱-b @SessionAttribute：从 session 中取属性 */
    @GetMapping("/session")
    public Map<String, Object> sessionGet(
            @SessionAttribute(name = "loginUser", required = false) String loginUser) {
        return of("loginUser", loginUser);
    }

    /** ⑲ @RequestAttribute：从 request 域取属性（由下面的 Filter 写入 traceId） */
    @GetMapping("/request-attr")
    public Map<String, Object> requestAttribute(
            @RequestAttribute(name = "traceId", required = false) String traceId) {
        return of("traceId", traceId);
    }

    /** ⑳ @RequestBody：GET 也可以带 JSON body，但不符合常规语义，仅作演示 */
    @GetMapping(value = "/body", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> body(@RequestBody Map<String, Object> body) {
        return of("body", body);
    }

    /** 查询参数 POJO：配合 @ModelAttribute 使用 */
    @Data
    public static class QueryCondition {
        private String keyword;
        private Integer page = 1;
        private Integer size = 10;
        private List<String> tags;
    }

    /** 带 Map 字段的 POJO：配合 ⑮ 演示 extras[key]=value 形式的绑定 */
    @Data
    public static class MapCondition {
        private Map<String, String> extras = new LinkedHashMap<>();
    }

    /** 为 ⑲ 写入 request 域属性，仅作用于 /request-attr 这个地址 */
    @Component
    public static class RequestAttributeFilter extends OncePerRequestFilter {
        @Override
        protected void doFilterInternal(HttpServletRequest request,
                                        HttpServletResponse response,
                                        FilterChain filterChain)
                throws ServletException, java.io.IOException {
            if (request.getRequestURI().equals("/api/get-collect/request-attr")) {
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
