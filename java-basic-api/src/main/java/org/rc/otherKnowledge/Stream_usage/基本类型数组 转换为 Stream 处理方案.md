下面逐段拆解这两行代码，重点讲 `Arrays.stream(numbers)` 和 `.boxed()`。

---

## 1. 先看 `Stream.of(numbers)` 为什么只有 1 个元素

```java
int[] numbers = {1, 2, 3};
Stream<int[]> wrong = Stream.of(numbers);
```

`Stream.of` 的签名是：

```java
public static <T> Stream<T> of(T... values)
```

它是**泛型可变参数**，类型参数 `T` 必须是引用类型。传入 `numbers` 时：

- `numbers` 的类型是 `int[]`，它本身是一个**对象**（数组是对象），所以可以作为 `T`。
- 编译器推断 `T = int[]`。
- 于是 `values` 就是一个长度为 1 的数组：`new int[][]{ numbers }`。

所以：

```java
wrong.count();        // 1
wrong.findFirst().get(); // 整个 int[] 数组
```

流里只有一个元素：**整个数组本身**。

对比：

```java
Stream.of(1, 2, 3);              // T = Integer，3 个元素
Stream.of(new Integer[]{1,2,3}); // T = Integer，3 个元素（数组被当作可变参数数组）
Stream.of(new int[]{1,2,3});     // T = int[]，1 个元素（整个数组）
```

`Stream.of(1,2,3)` 之所以能有 3 个元素，是因为 `int` 字面量会被**自动装箱**成 `Integer`，`T = Integer`。

---

## 2. `Arrays.stream(numbers)` 详解

```java
IntStream intStream = Arrays.stream(numbers);
```

### 2.1 签名与重载

`java.util.Arrays` 中有一组 `stream` 重载：

```java
public static IntStream    stream(int[] array)
public static IntStream    stream(int[] array, int startInclusive, int endExclusive)

public static LongStream   stream(long[] array)
public static LongStream   stream(long[] array, int startInclusive, int endExclusive)

public static DoubleStream stream(double[] array)
public static DoubleStream stream(double[] array, int startInclusive, int endExclusive)

public static <T> Stream<T> stream(T[] array)
public static <T> Stream<T> stream(T[] array, int startInclusive, int endExclusive)
```

`numbers` 是 `int[]`，所以精确匹配到：

```java
public static IntStream stream(int[] array)
```

返回 **`IntStream`**，不是 `Stream<Integer>`。

### 2.2 `IntStream` 是什么

`IntStream` 是 Java 8 为 `int` 原始类型做的**特化流**，元素直接以 `int` 形式存储，**没有装箱**。它提供很多 `Stream<Integer>` 没有的便捷方法：

```java
int sum = Arrays.stream(numbers).sum();              // 6
OptionalDouble avg = Arrays.stream(numbers).average();
IntSummaryStatistics stats = Arrays.stream(numbers).summaryStatistics();
int max = Arrays.stream(numbers).max().getAsInt();
int[] arr = Arrays.stream(numbers).map(x -> x * 2).toArray();
```

注意：`IntStream` **没有** `collect(Collector)` 方法，只有三参数的 `collect(Supplier, ObjIntConsumer, BiConsumer)`。想收集成 `List<Integer>` 需要先装箱。

### 2.3 底层实现与惰性

`Arrays.stream(int[])` 内部大致是：

```java
return StreamSupport.intStream(
    new Arrays.Spliterator.OfInt(array, 0, array.length), false);
```

- 源是一个基于数组的 `Spliterator.OfInt`，支持高效随机访问和并行切分。
- 中间操作（`map`、`filter`、`boxed` 等）都是**惰性**的，直到终端操作（`sum`、`collect`、`forEach` 等）才真正遍历数组。
- 只做只读遍历，不会修改原数组。

### 2.4 两个参数的版本

```java
IntStream s = Arrays.stream(numbers, 1, 3); // 元素 2、3，区间 [1,3)
```

`startInclusive` 含，`endExclusive` 不含，和 `List.subList` 类似。

---

## 3. `.boxed()` 详解

```java
Stream<Integer> right = Arrays.stream(numbers).boxed();
```

### 3.1 签名

```java
public abstract Stream<Integer> boxed();
```

`IntStream.boxed()` 返回 `Stream<Integer>`；同理 `LongStream.boxed()` 返回 `Stream<Long>`，`DoubleStream.boxed()` 返回 `Stream<Double>`。

### 3.2 实现

JDK 中的实现就是：

```java
@Override
public final Stream<Integer> boxed() {
    return mapToObj(Integer::valueOf);
}
```

也就是说，`.boxed()` 等价于：

```java
Arrays.stream(numbers).mapToObj(Integer::valueOf)
```

每个 `int` 都会经过 `Integer.valueOf(int)` 装箱成 `Integer` 对象。

### 3.3 装箱与缓存

`Integer.valueOf(int)` 会使用 `IntegerCache`：

- 默认缓存 `-128 ~ 127`。
- 所以 `1、2、3` 装箱后其实是**复用缓存对象**，不会每次 `new Integer`。
- 但流中的元素类型已经是引用类型 `Integer`，涉及引用、堆对象、可能的 GC 压力，比纯 `int` 的 `IntStream` 有额外开销。

### 3.4 为什么需要 `boxed()`

`IntStream` 缺少 `Stream` 的一些通用能力，例如：

```java
List<Integer> list = Arrays.stream(numbers)
        .boxed()
        .collect(Collectors.toList());

Map<Boolean, List<Integer>> partition = Arrays.stream(numbers)
        .boxed()
        .collect(Collectors.partitioningBy(x -> x % 2 == 0));

String joined = Arrays.stream(numbers)
        .boxed()
        .map(String::valueOf)
        .collect(Collectors.joining(","));
```

`boxed()` 是**中间操作**，同样惰性。只有终端操作触发时才逐元素装箱。

也可以反过来用 `mapToInt` 把 `Stream<Integer>` 变回 `IntStream`：

```java
Stream<Integer> s = ...
IntStream is = s.mapToInt(Integer::intValue);
```

---

## 4. 三种写法对比

| 写法 | 返回类型 | 元素个数 | 是否装箱 | 适用场景 |
|---|---|---|---|---|
| `Stream.of(numbers)` | `Stream<int[]>` | 1（整个数组） | 否 | 几乎总是错的，除非你就是要流里放一个数组 |
| `Arrays.stream(numbers)` | `IntStream` | 3 | 否 | 求和、平均、统计、数值计算、`toArray()` |
| `Arrays.stream(numbers).boxed()` | `Stream<Integer>` | 3 | 是 | 需要 `collect`、分组、`Stream` 通用 API |
| `Stream.of(1, 2, 3)` | `Stream<Integer>` | 3 | 是 | 少量已知字面量 |
| `IntStream.of(numbers)` | `IntStream` | 3 | 否 | 和 `Arrays.stream(numbers)` 基本等价 |
| `Arrays.stream(new Integer[]{1,2,3})` | `Stream<Integer>` | 3 | 否（已是引用类型） | 数组本身就是 `Integer[]` 时 |

> `IntStream.of(int... values)` 内部实现就是 `Arrays.stream(values)`，两者对 `int[]` 行为一致。

验证：

```java
int[] numbers = {1, 2, 3};

System.out.println(Stream.of(numbers).count());                 // 1
System.out.println(Arrays.stream(numbers).count());             // 3
System.out.println(Arrays.stream(numbers).boxed().count());     // 3

System.out.println(Arrays.stream(numbers).sum());               // 6
System.out.println(Arrays.stream(numbers).boxed()
        .collect(Collectors.toList()));                         // [1, 2, 3]
```

---

## 5. 常见坑与建议

1. **`Stream.of(int[])` 是经典陷阱**
   想要 3 个元素，别写 `Stream.of(numbers)`。用 `Arrays.stream(numbers)` 或 `IntStream.of(numbers)`。
   如果数组是 `Integer[]`，`Stream.of(integerArray)` 才会展开成多个元素。

2. **能不用 `boxed()` 就不用**
   只做 `sum`、`average`、`max`、`min`、`toArray()` 时，直接用 `IntStream`，避免装箱。
   需要 `Collectors`、`Stream` 的通用方法时再 `boxed()`。

3. **`boxed()` 不是“转换数组”**
   它只是把流中每个 `int` 装箱成 `Integer`，原数组不变，流是惰性的。

4. **`Arrays.stream` 支持区间**
   只处理部分元素时用 `Arrays.stream(numbers, from, to)`，避免先 `subList` 或复制数组。

5. **`IntStream` 没有 `collect(Collector)`**
   所以 `Arrays.stream(numbers).collect(Collectors.toList())` 编译不过，必须先 `boxed()`，或者用 `mapToObj`。

6. **并行流**
   `Arrays.stream(numbers).parallel().sum()` 可利用数组可切分特性并行求和；`boxed()` 后的并行流也能用，但装箱会削弱收益。
