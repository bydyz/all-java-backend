# 000012 GROUP BY 分组

## 一、语法格式

```sql
SELECT 分组列, 聚合函数(列)
FROM 表名
[WHERE 条件]
GROUP BY 分组列1, 分组列2, ...
[ORDER BY ...];
```

## 二、核心要点

- `GROUP BY` 按指定列将行**分组**，每组返回一行结果。
- SELECT 中出现的非聚合列，必须**出现在 GROUP BY 中**（否则违反 ONLY_FULL_GROUP_BY 规则）。
- 逻辑顺序：WHERE 先过滤行，再 GROUP BY 分组，再 SELECT 聚合。
- 可多列分组：先按第一列分组，组内再按第二列分组。
- MySQL 8.0 默认开启 `ONLY_FULL_GROUP_BY` 模式。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| 分组列 | 按哪些列分组 |
| 聚合函数 | 每组的统计值 |
| `WITH ROLLUP` | 在结果末尾增加汇总行 |
| `HAVING` | 分组后的过滤 |

## 四、代码示例

```sql
-- 按班级统计人数
SELECT class_id, COUNT(*) AS num
FROM student
GROUP BY class_id;

-- 按班级和性别分组
SELECT class_id, gender, COUNT(*) AS num, AVG(age) AS avg_age
FROM student
GROUP BY class_id, gender;

-- 按班级统计，含汇总行
SELECT class_id, COUNT(*) AS num
FROM student
GROUP BY class_id WITH ROLLUP;
```

## 五、执行结果

```text
+----------+-----+
| class_id | num |
+----------+-----+
|        1 |   2 |
|        2 |   1 |
|        3 |   2 |
+----------+-----+
```

## 六、易错点与进阶

1. **易错**：SELECT 中包含未在 GROUP BY 出现的列，在严格模式下报 `ONLY_FULL_GROUP_BY` 错误。
2. **易错**：GROUP BY 后不能用 WHERE 过滤组，要用 HAVING。
3. **进阶**：GROUP BY 的列建立索引可提升分组效率，避免临时表和排序。
4. **进阶**：`GROUP_CONCAT(col)` 可把组内多行拼接成一行字符串。
