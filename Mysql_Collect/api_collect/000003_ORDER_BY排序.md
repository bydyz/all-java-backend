# 000003 ORDER BY 排序

## 一、语法格式

```sql
SELECT 列名
FROM 表名
[WHERE 条件]
ORDER BY 列名1 [ASC | DESC], 列名2 [ASC | DESC], ...;
```

## 二、核心要点

- `ORDER BY` 用于对结果集排序，可指定**多个字段**，按从左到右的优先级依次排序。
- `ASC`（ascending）升序，为默认值；`DESC`（descending）降序。
- 逻辑执行顺序上，ORDER BY 在 SELECT 之后执行，因此可以使用**列别名**排序。
- 排序涉及 `filesort`，数据量大且无索引时性能开销明显。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `ASC` | 升序（默认），数字从小到大、字符串按字典序、日期从早到晚 |
| `DESC` | 降序 |
| 多字段 | 先按字段1排，字段1相同时再按字段2排 |
| 别名 | 可使用 SELECT 中定义的别名 |

## 四、代码示例

```sql
-- 单字段降序
SELECT id, name, age FROM student ORDER BY age DESC;

-- 多字段：先按班级升序，同班按年龄降序
SELECT id, name, class_id, age
FROM student
ORDER BY class_id ASC, age DESC;

-- 使用别名排序
SELECT id, name, score * 1.0 AS avg_score
FROM score
ORDER BY avg_score DESC;

-- 按字段位置排序（不推荐，可读性差）
SELECT id, name FROM student ORDER BY 3;
```

## 五、执行结果

```text
+----+--------+------+
| id | name   | age  |
+----+--------+------+
|  3 | 王五   |   22 |
|  1 | 张三   |   20 |
|  2 | 李四   |   19 |
+----+--------+------+
```

## 六、易错点与进阶

1. **易错**：NULL 值排序时，升序排在最前，降序排在最后。
2. **易错**：`ORDER BY RAND()` 随机排序会全表排序，大数据量表慎用。
3. **进阶**：`ORDER BY` 与 `LIMIT` 配合实现 TopN；为排序字段建立联合索引可避免 filesort。
4. **进阶**：升序索引可双向扫描，因此 `ORDER BY age DESC` 也能利用 `(age)` 索引。
