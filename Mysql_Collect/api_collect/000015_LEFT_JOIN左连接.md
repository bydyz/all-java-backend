# 000015 LEFT JOIN 左连接

## 一、语法格式

```sql
SELECT 列名
FROM 表A
LEFT JOIN 表B ON 表A.列 = 表B.列;
```

## 二、核心要点

- 左连接返回**左表的所有行**，以及右表中匹配的行。
- 右表无匹配时，右表列显示为 `NULL`。
- 左连接结果 = 左表全部 + 匹配的右表部分。
- `LEFT OUTER JOIN` 与 `LEFT JOIN` 等价。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `LEFT JOIN` | 左外连接 |
| `ON` | 连接条件 |
| NULL | 右表无匹配时的填充值 |

## 四、代码示例

```sql
-- 查询所有学生及其班级（即使没有班级也显示学生）
SELECT s.name, c.class_name
FROM student s
LEFT JOIN class c ON s.class_id = c.id;

-- 查询没有班级的学生（左连接 + IS NULL）
SELECT s.id, s.name
FROM student s
LEFT JOIN class c ON s.class_id = c.id
WHERE c.id IS NULL;
```

## 五、执行结果

```text
+--------+-----------+
| name   | class_name|
+--------+-----------+
| 张三   | 高三一班  |
| 李四   | 高三二班  |
| 赵六   | NULL      |
+--------+-----------+
```

## 六、易错点与进阶

1. **易错**：把右表的条件写在 WHERE 中，会过滤掉 NULL 行，导致退化成内连接。
2. **易错**：`LEFT JOIN ... WHERE 右表列 = 值` 会丢失未匹配行。
3. **进阶**：右表条件应写在 ON 子句中以保留左表全部行。
4. **进阶**：`A LEFT JOIN B` 找 B 中无匹配的 A 记录，是"反连接"常用技巧。
