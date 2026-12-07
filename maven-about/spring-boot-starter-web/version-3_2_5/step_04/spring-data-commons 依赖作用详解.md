# `spring-data-commons` 依赖作用详解（step_04 / Spring Boot 3.2.5）

## 0. 结论先行

`spring-data-commons` 是 **Spring Data 家族的“公共基础库”**：它不负责连数据库，而是提供所有 Spring Data 模块（JPA、MongoDB、Redis、JDBC、REST……）共用的**分页/排序模型、Repository 抽象、Web 参数解析、审计注解、映射与查询基础设施**。

在本工程 `step_04` 里，它最直接的作用只有一个，但很关键：

> 让 `BookController` 能够使用 `org.springframework.data.domain.Page<T>` 作为返回值、使用 `org.springframework.data.domain.Pageable` 作为方法参数，并让 Spring MVC 自动把 HTTP 查询参数 `page / size / sort` 转换成 `Pageable` 对象；同时让 SpringDoc 能把它们展开成 Swagger 文档里的查询参数。

对照 `pom.xml` 第 24~29 行：

```xml
<!-- spring-data-commons -->
<dependency>
  <groupId>org.springframework.data</groupId>
  <artifactId>spring-data-commons</artifactId>
  <version>3.2.5</version>
</dependency>
```

版本 `3.2.5` 与 `spring-boot-starter-web 3.2.5` 严格对齐（同属 Spring Boot 3.2.5 管理的 Spring Data 2023.1.x 版本线）。如果工程用了 `spring-boot-starter-parent` 或 `spring-boot-dependencies` BOM，`<version>` 可以省略。

---

## 1. 它到底是什么：一张职责地图

`spring-data-commons-3.2.5.jar` 里按包划分的核心能力：

| 包 |  representative 类 / 注解 | 作用 |
|---|---|---|
| `org.springframework.data.domain` | `Pageable`、`PageRequest`、`Page`、`PageImpl`、`Slice`、`Chunk`、`Sort`、`Example`、`Limit` | 分页、排序、结果集封装、按例查询——**本工程用到的部分** |
| `org.springframework.data.repository` | `Repository`、`CrudRepository`、`PagingAndSortingRepository`、`ListCrudRepository`、`@NoRepositoryBean` | 定义“仓库”的统一契约，由 JPA/Redis/JDBC 等具体模块去实现 |
| `org.springframework.data.repository.query` | `QueryByExampleExecutor`、SpEL 求值上下文 | 查询执行抽象 |
| `org.springframework.data.web` | `PageableHandlerMethodArgumentResolver`、`SortHandlerMethodArgumentResolver` | 把 HTTP 请求参数解析成 `Pageable` / `Sort` |
| `org.springframework.data.web.config` | `@EnableSpringDataWebSupport`、`SpringDataWebConfiguration`、Jackson `PageModule` | Web 支持开关与 JSON 序列化支持 |
| `org.springframework.data.annotation` | `@Id`、`@Version`、`@CreatedDate`、`@LastModifiedDate`、`@CreatedBy`、`@Transient` | 与存储无关的通用持久化/审计注解 |
| `org.springframework.data.mapping` / `convert` | `PropertyPath`、`PersistentEntity`、 converters | 对象与存储结构之间的映射基础设施 |

一句话：**它是“接口 + 模型 + 基础设施”，不是“数据库实现”。**

---

## 2. 本工程真正用到的代码：`Page` 与 `Pageable`

### 2.1 Controller 中的两处入口

`src/main/java/org/example/demo/controller/BookController.java` 第 13~14 行导入：

```java
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
```

第 34~40 行：

```java
@Operation(summary = "分页查询图书")
@GetMapping("/paginated")
public Page<Book> getBooksPaginated(
        @ParameterObject Pageable pageable
) {
    return Page.empty(); // 示意
}
```

第 102~110 行：

```java
@Operation(summary = "按书名搜索（分页）")
@GetMapping("/search")
public Page<Book> searchBooks(
        @Parameter(description = "搜索关键词", example = "Clean")
        @RequestParam String query,
        @ParameterObject Pageable pageable
) {
    return Page.empty(); // 示意
}
```

这两处如果去掉 `spring-data-commons`，import 直接报错，工程无法编译：

- `Page<Book>` —— 描述“一页数据 + 总数 + 页码元信息”的返回类型；
- `Pageable` —— 描述“客户端想要第几页、每页多少条、按什么排序”的入参类型；
- `Page.empty()` —— commons 提供的静态工厂方法，构造一个空页（这里仅作示意）。

> 注意：`@ParameterObject` 来自 **springdoc**（`org.springdoc.core.annotations.ParameterObject`），不是 spring-data-commons。它的作用是把 `Pageable` 这个“对象参数”在 OpenAPI 文档里展开成一堆查询参数，详见第 4.4 节。

### 2.2 `Pageable`：请求的“分页意图”

`Pageable` 是接口，核心方法（3.2.x 实际签名）：

```java
public interface Pageable {
    int  getPageNumber();   // 当前页码，从 0 开始
    int  getPageSize();     // 每页条数
    long getOffset();       // 偏移量 = pageNumber * pageSize
    Sort getSort();         // 排序规则
    boolean hasPrevious();
    Pageable next();        // 下一页
    Pageable previousOrFirst();
    static Pageable unpaged();
    static Pageable ofSize(int size);
}
```

常用的实现类是 `PageRequest`：

```java
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;

// 第 0 页，每页 10 条
PageRequest p1 = PageRequest.of(0, 10);

// 第 1 页（第二页），每页 10 条，按 title 升序、author 降序
PageRequest p2 = PageRequest.of(
        1, 10,
        Sort.by(Direction.ASC, "title")
            .and(Sort.by(Direction.DESC, "author"))
);

p2.getPageNumber(); // 1   —— 注意从 0 计
p2.getPageSize();   // 10
p2.getOffset();     // 10  —— 等价于 SQL 的 OFFSET
p2.getSort();       // title: ASC,author: DESC
```

也可以反向从 HTTP 参数构造：

```java
Pageable pageable = PageRequest.of(1, 5, Sort.by("publicationDate").descending());
// 对应 SQL 片段： ORDER BY publication_date DESC LIMIT 5 OFFSET 5
```

### 2.3 `Page`：返回的“一页结果”

`Page<T>` 继承 `Slice<T>`，`Slice` 又继承 `Streamable<T>`，因此它既能当 `List` 用，又携带分页元信息：

```java
// Slice 提供的
List<T> getContent();
int     getNumber();          // 当前页码
int     getSize();            // 每页大小
int     getNumberOfElements();// 本页实际条数
Sort    getSort();
boolean isFirst();
boolean isLast();
boolean hasNext();
boolean hasPrevious();

// Page 额外提供的
int  getTotalPages();
long getTotalElements();
```

真实 Service 中应该构造带数据的 `PageImpl`，而不是空的 `Page.empty()`：

```java
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

public Page<Book> findBooks(String query, Pageable pageable) {
    // 1. 按 pageable 的页码/大小/排序去查询（这里用内存集合模拟）
    List<Book> all = List.of(
            new Book(), new Book(), new Book(), new Book(), new Book()
    );

    List<Book> content = all.stream()
            .skip(pageable.getOffset())
            .limit(pageable.getPageSize())
            .toList();

    // 2. total 是过滤后的总条数，不是本页条数
    long total = all.size();

    // 3. 用 commons 的 PageImpl 封装结果
    return new PageImpl<>(content, pageable, total);
}
```

调用方拿到第 0 页、每页 2 条时，元信息大致是：

| 属性 | 值 | 说明 |
|---|---|---|
| `getContent()` | 2 条 `Book` | 本页数据 |
| `getNumber()` | 0 | 当前页码（0 基） |
| `getSize()` | 2 | 每页大小 |
| `getNumberOfElements()` | 2 | 本页实际条数 |
| `getTotalElements()` | 5 | 总记录数 |
| `getTotalPages()` | 3 | `ceil(5 / 2)` |
| `hasNext()` / `isLast()` | `true` / `false` | 前端据此判断是否显示“下一页” |
| `getSort()` | 来自 `Pageable` 的排序 | 便于回显当前排序状态 |

### 2.4 对本工程示意代码的一个小改进

`Page.empty()` 会丢失客户端传来的分页信息（内部相当于 `Pageable.unpaged()`）。如果只是占位，建议保留 `pageable`：

```java
// 现在：分页信息被丢弃
return Page.empty();

// 建议：保留 pageable，返回的 JSON 中仍带 page/size/sort
return Page.empty(pageable);
```

---

## 3. 请求参数是怎么变成 `Pageable` 的

这条链路涉及三个依赖，别混淆：

```
HTTP 请求
  ?page=1&size=5&sort=title,asc&sort=author,desc
        │
        ▼
Spring Boot 的 spring-boot-autoconfigure
  SpringDataWebAutoConfiguration
  （@ConditionalOnClass(PageableHandlerMethodArgumentResolver.class)，
    @ConditionalOnWebApplication(SERVLET)，
    并标注 @EnableSpringDataWebSupport —— 该注解来自 commons）
        │
        ▼
spring-data-commons 的
  org.springframework.data.web.config.SpringDataWebConfiguration
  注册 PageableHandlerMethodArgumentResolver / SortHandlerMethodArgumentResolver
        │
        ▼
Controller 参数 @ParameterObject Pageable pageable 被注入 PageRequest 对象
        │
        ▼
springdoc 的 PageableOpenAPIConverter + @ParameterObject
  把 Pageable 展开成 Swagger UI 中的 page / size / sort 查询参数
```

关键点：

1. **解析能力来自 commons**：`PageableHandlerMethodArgumentResolver` 类就在 `spring-data-commons` 里（已用 jar 校验）。
2. **自动装配来自 Spring Boot**：`SpringDataWebAutoConfiguration` 在 `spring-boot-autoconfigure` 里。它检测到 classpath 上有 commons 的解析器类、且是 Servlet Web 应用时，才通过 `@EnableSpringDataWebSupport` 打开这套能力。换句话说：**没有 commons，这套自动配置直接“退场”**。
3. **文档展开来自 springdoc**：`@ParameterObject` 和 `PageableOpenAPIConverter` 都是 springdoc 的；springdoc 之所以认识 `Pageable`，前提是 commons 在 classpath 上。

### 3.1 默认参数名与可调配置

Spring Boot 3.2.x 的默认值（已核对配置元数据）：

| 属性 | 默认值 | 含义 |
|---|---|---|
| `spring.data.web.pageable.page-parameter` | `page` | 页码参数名 |
| `spring.data.web.pageable.size-parameter` | `size` | 每页条数参数名 |
| `spring.data.web.pageable.sort-parameter` | `sort` | 排序参数名 |
| `spring.data.web.pageable.default-page-size` | `20` | 不传 size 时的默认值 |
| `spring.data.web.pageable.max-page-size` | `2000` | size 上限，防止一次查爆内存 |
| `spring.data.web.pageable.one-indexed-parameters` | `false` | 页码是否从 1 开始 |
| `spring.data.web.pageable.prefix` | 空 | 参数前缀，如 `p_` |
| `spring.data.web.pageable.qualifier-delimiter` | `_` | 多组分页参数的分隔符 |

在 `application.yml` 中改造成“第 1 页起、每页默认 10 条”：

```yaml
spring:
  data:
    web:
      pageable:
        one-indexed-parameters: true
        default-page-size: 10
        max-page-size: 100
```

### 3.2 请求示例与解析结果

```http
GET /api/books/paginated?page=1&size=5&sort=title,asc&sort=author,desc
```

解析后Controller收到的 `pageable` 等价于：

```java
PageRequest.of(1, 5,
        Sort.by(Direction.ASC, "title")
            .and(Sort.by(Direction.DESC, "author")));
```

| 参数 | 值 | 说明 |
|---|---|---|
| `page` | `1` | 第二页（0 基），共跳过 5 条 |
| `size` | `5` | 每页 5 条 |
| `sort=title,asc` | `title ASC` | 第一个排序条件 |
| `sort=author,desc` | `author DESC` | 第二个排序条件（`sort` 可重复） |

底层通常映射为：

```sql
SELECT * FROM book
ORDER BY title ASC, author DESC
LIMIT 5 OFFSET 5;
```

不传任何参数时：

```http
GET /api/books/paginated
```

默认得到 `PageRequest.of(0, 20)`（第 0 页、每页 20 条、无排序）。

### 3.3 Swagger 文档中的效果

`BookController` 上的 `@ParameterObject Pageable pageable` 让 SpringDoc 的 `PageableOpenAPIConverter` 把 `Pageable` 拆成 `page`、`size`、`sort` 三个查询参数展示在 Swagger UI 中。启动应用后访问：

```
http://localhost:8080/swagger-ui/index.html
```

在 `/api/books/paginated` 和 `/api/books/search` 接口上就能看到并可直接调试这三个参数。

---

## 4. 更广义的用途：Repository 抽象（本工程未用到，但这是 commons 的主业）

`spring-data-commons` 定义了仓库接口的“契约”，具体的 JPA / Redis / MongoDB 模块才提供实现。接口的简化形态如下：

```java
// 所有仓库的标记接口
public interface Repository<T, ID> {}

// 基础 CRUD
public interface CrudRepository<T, ID> extends Repository<T, ID> {
    <S extends T> S save(S entity);
    Optional<T> findById(ID id);
    Iterable<T> findAll();
    long count();
    void deleteById(ID id);
}

// 分页 + 排序
public interface PagingAndSortingRepository<T, ID> extends CrudRepository<T, ID> {
    Iterable<T> findAll(Sort sort);
    Page<T> findAll(Pageable pageable);
}
```

如果以后给 `step_04` 加上 `spring-boot-starter-data-jpa`，就可以这样把 `Pageable` 一路透传到数据库：

```java
// 1. 定义 Repository（接口，无需实现类）
public interface BookRepository extends PagingAndSortingRepository<Book, Long> {
}

// 2. Service 中直接把 Controller 传来的 Pageable 交给仓库
@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository repository;

    public Page<Book> list(String query, Pageable pageable) {
        // Spring Data 自动生成 SQL：LIMIT / OFFSET / ORDER BY
        return repository.findAll(pageable);
    }
}
```

**重要边界**：只引入 `spring-data-commons` 并不会注册 `BookRepository` Bean，也不会自动生成 SQL。要真正落库，还需 `spring-boot-starter-data-jpa` / `spring-boot-starter-data-redis` / `spring-data-jdbc` 等具体模块。本工程目前只有 Web 层，所以 commons 只承担“分页/排序类型 + Web 参数解析”的角色。

---

## 5. commons 中其他常用能力（速览）

### 5.1 按例查询（Query by Example）

不用写 SQL/JPQL，用对象的非空字段当查询条件：

```java
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;

Book probe = new Book();
probe.setAuthor("Martin");          // 只填想查询的字段

ExampleMatcher matcher = ExampleMatcher.matching()
        .withIgnoreNullValues()     // 忽略 null 字段
        .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING); // LIKE %Martin%

Example<Book> example = Example.of(probe, matcher);
// repository.findAll(example, pageable)  // 需要具体 Data 模块实现
```

### 5.2 通用审计注解

与具体存储无关，加在实体字段上，由具体 Data 模块的审计功能填充：

```java
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.Version;

@CreatedDate      private LocalDateTime createdAt;
@LastModifiedDate private LocalDateTime updatedAt;
@CreatedBy        private String createdBy;
@Version          private Long version;   // 乐观锁版本号
```

### 5.3 类型安全的排序（避免字符串字段名写错）

```java
import static org.springframework.data.domain.Sort.sort;

Sort sort = sort(Book.class)
        .by(Book::getTitle).ascending()
        .and(Sort.by(Direction.DESC, "author"));
```

`Sort.sort(Book.class)` 返回 `TypedSort<Book>`，用方法引用代替字符串。

### 5.4 避免大表 `count(*)` 的开销

`Page` 会返回总记录数，意味着一次 `count(*)`。如果只需要“有没有下一页”，用 `Slice`；如果总数可推算，用 commons 的工具类：

```java
import org.springframework.data.support.PageableExecutionUtils;

// 最后一页时跳过 count 查询：已返回条数 < pageSize 就能确定总数
Page<Book> page = PageableExecutionUtils.getPage(
        content, pageable, () -> repository.count(query));
```

---

## 6. 常见坑与建议

1. **只加 commons ≠ 能操作数据库**。它只是公共抽象；没有 JPA/Redis 等模块时，不要写 `Repository` 接口并指望 Spring 自动注入实现。
2. **页码默认是 0 基**。`?page=1` 是第二页。若前端按 1 基传参，配置 `spring.data.web.pageable.one-indexed-parameters=true`。
3. **`size` 有上限**（默认 2000），防止恶意请求一次拉全表；业务上建议调小到 100 左右。
4. **本工程 `Page.empty()` 会丢失分页元信息**，演示场景建议改成 `Page.empty(pageable)`。
5. **排序字段名来自前端字符串**，最终会拼进 SQL 的 `ORDER BY`。生产环境建议用 `PropertyPath` 或白名单校验，防止非法字段。
6. **大表慎用 `Page`**：`getTotalElements()` 需要 `count(*)`；下拉加载更多场景用 `Slice` 更合适。
7. **版本要对齐**：本工程 Spring Boot 3.2.5 → commons 3.2.5。混用 2.x 与 3.x（`javax` → `jakarta` 迁移）会出现 `NoClassDefFoundError` 或参数解析失效。
8. **`@ParameterObject` 不是 commons 的注解**，删掉它接口仍能运行，但 Swagger 里的 `Pageable` 会变成一个奇怪的 body 对象，而不是 `page/size/sort` 查询参数。

---

## 7. 如何验证

1. 在 `step_04` 目录执行 `mvn spring-boot:run`；
2. 浏览器打开 `http://localhost:8080/swagger-ui/index.html`；
3. 展开 `图书管理 → GET /api/books/paginated`，先点 **Try it out**，把 `page` 填 `0`、`size` 填 `5`、`sort` 填 `title,asc`，执行；
4. 观察返回 JSON 中的 `content`、`pageable`、`totalElements`、`totalPages` 等字段；
5. 把 `BookController` 中 `Page` / `Pageable` 的 import 暂时注释掉，Maven 会立即报“程序包 `org.springframework.data.domain` 不存在”，直观证明这个依赖的作用。

---

## 8. 小结

| 维度 | 作用 | 本工程是否用到 |
|---|---|---|
| 分页/排序模型 | `Pageable`、`PageRequest`、`Page`、`PageImpl`、`Sort` | ✅ 核心用途 |
| Web 参数解析 | `PageableHandlerMethodArgumentResolver`、`@EnableSpringDataWebSupport` | ✅ 由 Boot 自动开启 |
| OpenAPI 集成前提 | springdoc 依赖 `Pageable` 类型来展开 `page/size/sort` | ✅ 配合 `@ParameterObject` 使用 |
| Repository 抽象 | `Repository` / `CrudRepository` / `PagingAndSortingRepository` | ❌ 未落库，暂无需要 |
| 审计、按例查询、映射基础设施 | `@CreatedDate`、`Example`、`PropertyPath` 等 | ❌ 暂无需要 |

**一句话记忆**：在 `step_04` 里，`spring-data-commons` 就是让 Web 接口拥有“标准分页排序能力”的那块基石——它定义了 `Pageable`/`Page`，并让 Spring MVC 和 SpringDoc 都能理解这套约定。
