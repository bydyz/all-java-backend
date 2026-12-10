# 000050 EXPLAIN 执行计划

## 一、语法格式

```sql
EXPLAIN SELECT ...;
-- MySQL 8.0.18+ 支持
EXPLAIN ANALYZE SELECT ...;
```

## 二、核心要点

- `EXPLAIN` 显示 MySQL 如何执行 SQL（访问路径、索引使用、表连接顺序）。
- 是 SQL 性能调优的核心工具。
- 重点关注字段：`type`（访问类型）、`key`（实际用的索引）、`rows`（预估扫描行数）、`Extra`（额外信息）。
- `type` 性能从好到差：`system > const > eq_ref > ref > range > index > ALL`。
- `ALL` 表示全表扫描，通常需要优化。

## 三、参数说明

| 字段 | 说明 |
|------|------|
| `id` | 查询序号 |
| `type` | 访问类型（关键） |
| `possible_keys` | 可能用到的索引 |
| `key` | 实际使用的索引 |
| `rows` | 预估扫描行数 |
| `Extra` | 额外信息（Using filesort/Using temporary 需警惕） |

## 四、代码示例

```sql
-- 分析查询
EXPLAIN SELECT s.name, c.class_name
FROM student s
JOIN class c ON s.class_id = c.id
WHERE s.age > 18;

-- 创建合适索引后再次分析
CREATE INDEX idx_age ON student(age);
EXPLAIN SELECT * FROM student WHERE age > 18;
```

## 五、执行结果

```text
+----+-------+--------+------+---------+------+-------+
| id | table | type   | key  | rows    | ...  | Extra |
+----+-------+--------+------+---------+------+-------+
|  1 | s     | range  | idx_age | 50  | ...  | Using where |
|  1 | c     | eq_ref | PRIMARY | 1   | ...  | NULL  |
+----+-------+--------+------+---------+------+-------+
```

## 六、易错点与进阶

1. **易错**：`Using filesort`、`Using temporary` 表示额外排序/临时表，大数据量需优化。
2. **易错**：`key` 为 NULL 表示未用索引，检查是否索引失效。
3. **进阶**：`EXPLAIN ANALYZE` 实际执行 SQL 并显示真实耗时，比 EXPLAIN 更准确。
4. **进阶**：结合慢查询日志定位问题 SQL，再用 EXPLAIN 分析优化。
