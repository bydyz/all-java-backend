# 000009 IN 与 BETWEEN

## 一、语法格式

```sql
-- IN：匹配列表中的任一值
SELECT 列名 FROM 表名 WHERE 列名 IN (值1, 值2, ...);

-- BETWEEN：匹配闭区间 [最小值, 最大值]
SELECT 列名 FROM 表名 WHERE 列名 BETWEEN 最小值 AND 最大值;
```

## 二、核心要点

- `IN` 等价于多个 `OR`，用于判断某值是否在指定集合中。
- `NOT IN` 取反；`BETWEEN` 包含边界值；`NOT BETWEEN` 取反。
- `BETWEEN` 可用于数字、日期、字符串范围。
- `IN` 列表过长（上千个）会影响性能，可考虑用临时表或 JOIN 替代。
- `NOT IN` 遇到集合中包含 `NULL` 时，结果可能为空——这是经典陷阱。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `IN (...)` | 值列表，可为常量或子查询 |
| `NOT IN` | 不在列表中 |
| `BETWEEN a AND b` | 在 [a, b] 闭区间内 |
| `NOT BETWEEN` | 不在区间内 |

## 四、代码示例

```sql
-- IN 匹配多个班级
SELECT id, name, class_id FROM student WHERE class_id IN (1, 3, 5);

-- IN 子查询
SELECT id, name FROM student
WHERE class_id IN (SELECT id FROM class WHERE grade = '高三');

-- BETWEEN 数字范围
SELECT id, name, score FROM score WHERE score BETWEEN 80 AND 90;

-- BETWEEN 日期范围
SELECT id, name FROM student
WHERE create_time BETWEEN '2024-01-01' AND '2024-12-31';
```

## 五、执行结果

```text
+----+--------+----------+
| id | name   | class_id |
+----+--------+----------+
|  1 | 张三   |        1 |
|  3 | 王五   |        3 |
+----+--------+----------+
```

## 六、易错点与进阶

1. **易错**：`NOT IN (1, 2, NULL)` 结果恒为空，因为 NULL 参与比较结果是 UNKNOWN。
2. **易错**：`BETWEEN` 是闭区间，包含两端边界值。
3. **进阶**：日期范围查询推荐用 `>= '2024-01-01' AND < '2025-01-01'`，避免时分秒边界问题。
4. **进阶**：`IN` 子查询在 MySQL 8.0 中通常被优化为半连接（semi-join），性能较好。
