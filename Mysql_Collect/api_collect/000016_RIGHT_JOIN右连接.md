# 000016 RIGHT JOIN 右连接

## 一、语法格式

```sql
SELECT 列名
FROM 表A
RIGHT JOIN 表B ON 表A.列 = 表B.列;
```

## 二、核心要点

- 右连接返回**右表的所有行**，以及左表中匹配的行。
- 左表无匹配时，左表列显示为 `NULL`。
- 右连接与左连接是对称的：`A RIGHT JOIN B` 等价于 `B LEFT JOIN A`。
- 实际开发中更常用 LEFT JOIN， RIGHT JOIN 使用较少。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `RIGHT JOIN` | 右外连接 |
| `ON` | 连接条件 |
| NULL | 左表无匹配时的填充值 |

## 四、代码示例

```sql
-- 查询所有班级及班级里的学生
SELECT c.class_name, s.name
FROM student s
RIGHT JOIN class c ON s.class_id = c.id;

-- 等价的左连接写法（更常用）
SELECT c.class_name, s.name
FROM class c
LEFT JOIN student s ON s.class_id = c.id;
```

## 五、执行结果

```text
+-----------+--------+
| class_name| name   |
+-----------+--------+
| 高三一班  | 张三   |
| 高三三班  | NULL   |
+-----------+--------+
```

## 六、易错点与进阶

1. **易错**：左右表顺序搞反，导致结果不符合预期。
2. **易错**：右连接同样存在 WHERE 条件把外连接退化为内连接的问题。
3. **进阶**：为保持代码一致性，建议统一使用 LEFT JOIN，通过调整表顺序实现右连接效果。
4. **进阶**：MySQL 不支持 FULL OUTER JOIN，可用 `LEFT JOIN UNION RIGHT JOIN` 模拟。
