# java.util.Optional 全 API 详解

> 本目录为 `Optional` 的每个 API 单独建立一个 `.java` 文件，
> 文件中包含：方法签名、引入版本、JDK 17 源码摘录、参数/返回值/异常、
> 使用场景、易错点对比、可运行 `main` 示例与 JUnit 断言。
> 源码依据：本机 JDK 17（`D:\JAVA\jdk\java17\lib\src.zip` 中的 `java.base/java/util/Optional.java`）。

---

## 一、Optional 是什么

`Optional<T>` 是 JDK 1.8 引入的**容器类**，用于表达"一个值可能存在，也可能不存在"：

- 容器内有非 null 值 → `isPresent() == true` / `isEmpty() == false`
- 容器为空 → `isPresent() == false` / `isEmpty() == true`
- **核心目的**：让"无结果"成为 API 契约的一部分，替代含糊不清的 `null`，减少 NPE。

类声明上的两个关键事实：

```java
@jdk.internal.ValueBased
public final class Optional<T> { ... }
```

1. **值基类（Value-based class）**：相等的实例应视为可互换；**不要**对 Optional 实例做同步（`synchronized`），也不要依赖 `==` 比较身份。
2. **不可序列化**：`Optional` 没有实现 `Serializable`，不要用作 DTO 字段、RPC 返回值或需要持久化的对象字段。
3. 内部只有一个字段 `private final T value;`，**容器永远不该为 null**；`Optional.ofNullable(x)` 只包装 `x`，不会包装"Optional 本身为 null"这种情况。

> 官方定位：Optional **主要作为方法返回类型**使用，表示"可能没有结果"；不建议把它滥用在每个字段、参数上。

---

## 二、API 速查表（共 19 个方法 / 20 个重载形式）

### 1. 创建容器（静态工厂方法）

| 方法 | 签名 | 版本 | null 传入时 | 对应文件 |
|---|---|---|---|---|
| `empty()` | `static <T> Optional<T> empty()` | 8 | 无参数 | `empty.java` |
| `of(T)` | `static <T> Optional<T> of(T value)` | 8 | **抛 NullPointerException** | `of.java` |
| `ofNullable(T)` | `static <T> Optional<T> ofNullable(T value)` | 8 | 返回 `Optional.empty()` | `ofNullable.java` |

### 2. 判断与取值

| 方法 | 签名 | 版本 | 行为 | 对应文件 |
|---|---|---|---|---|
| `isPresent()` | `boolean isPresent()` | 8 | 有值 → true | `isPresent.java` |
| `isEmpty()` | `boolean isEmpty()` | **11** | 无值 → true | `isEmpty.java` |
| `get()` | `T get()` | 8 | 空容器抛 `NoSuchElementException` | `get.java` |

### 3. 消费与分支

| 方法 | 签名 | 版本 | 行为 | 对应文件 |
|---|---|---|---|---|
| `ifPresent(Consumer)` | `void ifPresent(Consumer<? super T>)` | 8 | 有值才执行回调 | `ifPresent.java` |
| `ifPresentOrElse(...)` | `void ifPresentOrElse(Consumer, Runnable)` | **9** | 有值/无值双分支 | `ifPresentOrElse.java` |

### 4. 转换与过滤

| 方法 | 签名 | 版本 | 关键点 | 对应文件 |
|---|---|---|---|---|
| `map(Function)` | `<U> Optional<U> map(Function<? super T, ? extends U>)` | 8 | 结果自动 `ofNullable` 包装；mapper 返回 null → 空容器 | `map.java` |
| `flatMap(Function)` | `<U> Optional<U> flatMap(Function<? super T, ? extends Optional<? extends U>>)` | 8 | mapper 必须返回 Optional 且不能为 null，避免套娃 | `flatMap.java` |
| `filter(Predicate)` | `Optional<T> filter(Predicate<? super T>)` | 8 | 条件 false → 空容器；predicate 空时即使容器空也抛 NPE | `filter.java` |
| `stream()` | `Stream<T> stream()` | **9** | 有值→单元素流，空→空流；可 `flatMap(Optional::stream)` | `stream.java` |

### 5. 兜底与异常

| 方法 | 签名 | 版本 | 求值时机 / 异常 | 对应文件 |
|---|---|---|---|---|
| `orElse(T)` | `T orElse(T other)` | 8 | **立即求值**；可返回 null（不推荐） | `orElse.java` |
| `orElseGet(Supplier)` | `T orElseGet(Supplier<? extends T>)` | 8 | **惰性求值**：空容器才调用 supplier | `orElseGet.java` |
| `orElseThrow()` | `T orElseThrow()` | **10** | 空抛 `NoSuchElementException` | `orElseThrow.java` |
| `orElseThrow(Supplier)` | `<X extends Throwable> T orElseThrow(Supplier<? extends X>)` | 8 | 空抛自定义异常 X（可受检） | `orElseThrow.java` |
| `or(Supplier)` | `Optional<T> or(Supplier<? extends Optional<? extends T>>)` | **9** | 空时惰性返回另一个 Optional | `or.java` |

### 6. Object 方法重写

| 方法 | 行为 | 对应文件 |
|---|---|---|
| `equals(Object)` | 同为 Optional 且内部值 `Objects.equals` 相等 | `equals.java` |
| `hashCode()` | `Objects.hashCode(value)`；空容器为 0 | `hashCode.java` |
| `toString()` | `Optional[值]` 或 `Optional.empty` | `toString.java` |

---

## 三、版本兼容性一览

| API | Java 8 | Java 9 | Java 10 | Java 11+ |
|---|---|---|---|---|
| `empty` / `of` / `ofNullable` / `get` / `isPresent` / `ifPresent` / `filter` / `map` / `flatMap` / `orElse` / `orElseGet` / `orElseThrow(Supplier)` / `equals` / `hashCode` / `toString` | ✅ | ✅ | ✅ | ✅ |
| `ifPresentOrElse` / `or` / `stream` | ❌ | ✅ | ✅ | ✅ |
| `orElseThrow()` 无参 | ❌ | ❌ | ✅ | ✅ |
| `isEmpty()` | ❌ | ❌ | ❌ | ✅ |

> 当前环境 Maven 使用 JDK 17，全部 API 均可编译运行。若项目 target 是 Java 8，需移除或替换上表中 ❌ 的方法。

---

## 四、常见选择指南

### 4.1 创建时

```java
Optional.of("确定非null")            // 传 null 立即 NPE，快速失败
Optional.ofNullable(maybeNull)      // 兼容 null，最常用
Optional.empty()                    // 明确无结果
```

### 4.2 取值时

```java
opt.orElse("默认值")                 // 默认值是常量、计算极便宜
opt.orElseGet(this::expensiveQuery)  // 默认值昂贵，必须惰性
opt.orElseThrow(IllegalStateException::new) // 没值就是错误
opt.orElseThrow()                    // JDK 10+，等价于 get() 但语义更清晰
opt.get()                            // JDK 8 遗留写法，尽量少用
```

> ⚠️ `opt.orElse(expensiveQuery())` 即使 `opt` 有值也会执行 `expensiveQuery()` —— 这是最经典的坑。

### 4.3 转换时

```java
userOpt.map(User::getName)           // T -> U，自动包装结果
userOpt.flatMap(User::getAddress)    // T -> Optional<U>，不套娃
userOpt.filter(u -> u.getAge() >= 18) // 条件不满足 → 空容器
```

`map` 与 `flatMap` 的区别：

```java
Optional.of("x").map(s -> Optional.of(s))     // Optional[Optional[x]] ← 套娃
Optional.of("x").flatMap(s -> Optional.of(s)) // Optional[x]           ← 扁平
```

### 4.4 与 Stream 协作

```java
list.stream()
    .map(this::findUser)          // Stream<Optional<User>>
    .flatMap(Optional::stream)    // 只保留有值的 User
    .collect(Collectors.toList());
```

---

## 五、反模式清单

1. `if (opt.isPresent()) { return opt.get(); } else { return null; }`
   → 直接 `return opt.orElse(null);`（更好是给一个真实默认值）。
2. `Optional<User> user = null;` —— Optional 变量本身不该是 null。
3. `opt == Optional.empty()` —— 用 `isEmpty()` / `isPresent()` / `equals()`。
4. 把 Optional 用作类字段、构造参数、集合元素并序列化 —— Optional 不可序列化且是值基类。
5. 用 `Optional.of(可能为 null 的值)` —— 应改用 `ofNullable`。
6. `map` 的回调返回 Optional 却不改用 `flatMap` —— 产生 `Optional<Optional<T>>`。
7. `orElse(expensive())` —— 昂贵默认值应用 `orElseGet(() -> expensive())`。
8. `flatMap(x -> null)` —— 会抛 NPE，务必返回 `Optional.ofNullable(...)`。

---

## 六、文件索引与运行方式

本目录共 19 个示例文件，文件名即 API 名（小写，沿用项目既有命名习惯）：

```
empty.java  of.java  ofNullable.java
get.java  isPresent.java  isEmpty.java
ifPresent.java  ifPresentOrElse.java
map.java  flatMap.java  filter.java  stream.java
orElse.java  orElseGet.java  orElseThrow.java  or.java
equals.java  hashCode.java  toString.java
Optional_API_详解.md  ← 本文件
```

每个文件都可单独运行：

```bash
javac -encoding UTF-8 -cp <junit-jupiter-api.jar> Optional/orElse.java
java -cp <classes> org.rc.apiCollect.basicApi.util.Optional.orElse
```

或用 Maven 在项目根目录执行 `mvn test`，运行每个文件中的 `@Test` 断言方法。

> 注意：本目录位于 `src/main/java` 下，JUnit 测试类放在这里只是为了"代码即文档"的学习演示；
> 按 Maven 规范，正式项目的测试应放到 `src/test/java`。
