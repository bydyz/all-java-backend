# “默认下游是 toList()” 是什么意思

## 一句话解释

`Collectors.groupingBy(Employee::dept)` 是 `Collectors.groupingBy(Employee::dept, Collectors.toList())` 的**简写**。所以每个部门对应的那个“桶”里的元素，默认会被收集成一个 `List`，最终返回类型是 `Map<String, List<Employee>>`。

## 关键：groupingBy 是“两层”的收集器

`groupingBy` 内部其实拆成了两个阶段，JDK 用 **upstream（上游）/ downstream（下游）** 来描述：

```
employees.stream()
        │
        │  ┌────────── 上游：classifier（Employee::dept）
        │  │  决定每个元素被分到哪一个 key 的桶里
        ▼  ▼
   ┌─────────────────────────────┐
   │  Map<String, 桶>             │
   │   "研发部" → [e1, e3, e5]    │
   │   "销售部" → [e2, e4]        │
   └─────────────────────────────┘
              │
              │  ┌────────── 下游：downstream collector
              │  │  决定“每个桶内部的元素怎么归约”
              ▼  ▼
   "研发部" → collector 处理 [e1,e3,e5] → List<Employee>
   "销售部" → collector 处理 [e2,e4]    → List<Employee>
```

- **上游** = `classifier`，即 `Employee::dept`，负责“分组”，回答“放到哪个桶”。
- **下游** = 一个 `Collector`，负责“每个桶里的元素怎么收成结果”，回答“桶里怎么聚合”。

`groupingBy` 的完整签名有三个重载：

```java
// ① 最简版：下游默认 toList()
groupingBy(Function classifier)

// ② 指定下游
groupingBy(Function classifier, Collector downstream)

// ③ 再指定 Map 工厂（比如 TreeMap、LinkedHashMap）
groupingBy(Function classifier, Supplier mapFactory, Collector downstream)
```

① 在源码里就是直接委托给 ②：

```java
public static <T, K> Collector<T, ?, Map<K, List<T>>> groupingBy(
        Function<? super T, ? extends K> classifier) {
    return groupingBy(classifier, toList());   // ← 就是这里
}
```

## 所以你的代码等价于

```java
Map<String, List<Employee>> byDept = employees.stream()
        .collect(Collectors.groupingBy(Employee::dept));          // 简写

// 完全等价于
Map<String, List<Employee>> byDept = employees.stream()
        .collect(Collectors.groupingBy(Employee::dept, Collectors.toList()));
```

因为下游是 `toList()`，所以每个 key 的值类型是 `List<Employee>`，返回值就是 `Map<String, List<Employee>>`。这也是为什么变量能声明成这个类型 —— **返回值类型由下游决定**。

## 换个下游，返回值类型就变了

这正是“下游”这个概念的价值：分组逻辑不变，只换“桶里怎么收”。

```java
// 下游 = counting()：只数每个部门几个人
Map<String, Long> countByDept = employees.stream()
        .collect(Collectors.groupingBy(Employee::dept, Collectors.counting()));
// 结果: {"研发部"=3, "销售部"=2}

// 下游 = toSet()：每个部门员工去重（或只是不想要 List）
Map<String, Set<Employee>> setByDept = employees.stream()
        .collect(Collectors.groupingBy(Employee::dept, Collectors.toSet()));

// 下游 = mapping(...)：先取名字再收集
Map<String, List<String>> namesByDept = employees.stream()
        .collect(Collectors.groupingBy(Employee::dept,
                 Collectors.mapping(Employee::name, Collectors.toList())));

// 下游 = summingInt(...)：部门工资总额
Map<String, Integer> salaryByDept = employees.stream()
        .collect(Collectors.groupingBy(Employee::dept,
                 Collectors.summingInt(Employee::salary)));

// 下游 = maxBy(...)：每个部门工资最高的员工
Map<String, Optional<Employee>> topByDept = employees.stream()
        .collect(Collectors.groupingBy(Employee::dept,
                 Collectors.maxBy(Comparator.comparingInt(Employee::salary))));
```

对照表：

| 下游 collector | 每个 key 对应的值类型 | 含义 |
|---|---|---|
| `toList()`（默认） | `List<Employee>` | 该组元素列表 |
| `toSet()` | `Set<Employee>` | 该组元素集合 |
| `counting()` | `Long` | 该组元素个数 |
| `summingInt(...)` | `Integer` | 该组某属性求和 |
| `mapping(...)` | 取决于内层下游 | 先映射再收集 |
| `maxBy/minBy` | `Optional<Employee>` | 该组最大/最小 |
| `reducing(...)` | 自定义 | 自定义归约 |

## 两个容易忽略的细节

1. **默认 `toList()` 产出的 List 是可变的 `ArrayList`**，按元素在流中出现的顺序排列。如果你要不可变列表，可以 `collectingAndThen(toList(), Collections::unmodifiableList)`（JDK 10+ 也可直接用 `toUnmodifiableList()` 作为下游）。

2. **`groupingBy` 默认返回的 Map 是 `HashMap`**，key 的顺序不保证。需要保序就用三参数版：`groupingBy(Employee::dept, LinkedHashMap::new, toList())`，要按 key 排序用 `TreeMap::new`。

## 回到你的注释

> `// 场景1：按部门分组，默认下游是 toList()。`

这句话是在提醒读者：这里只写了 `classifier`，没写第二个参数，所以 JDK 自动补了 `toList()` 作为下游，**每个部门的员工被收进一个 `List`**，因此变量类型是 `Map<String, List<Employee>>`。如果换成别的下游，比如 `counting()`，那么这个变量类型就得改成 `Map<String, Long>`。
