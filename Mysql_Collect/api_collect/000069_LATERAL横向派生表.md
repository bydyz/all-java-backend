# 000069 LATERAL 横向派生表

## 一、语法格式
```sql
SELECT ...
FROM 主表 t,
LATERAL (子查询引用 t 的列) AS 别称;

-- JOIN 形式
SELECT ...
FROM 主表 t
JOIN LATERAL (子查询引用 t 的列) AS 别称 ON 条件;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| 作用 | 让派生表（子查询）能引用前面表的列 |
| 普通派生表 | 不能引用同一 FROM 中其他表的列 |
| 典型用途 | 每组取 TopN、相关子查询改写成 JOIN |
| 版本 | MySQL 8.0.14+ |

## 三、详细讲解
普通派生表的子查询是"独立计算"的，看不到外部表。但很多场景需要"对外部每一行，跑一次子查询"——这正是 LATERAL 的价值。它把相关子查询的语义带进了 FROM 子句，且通常比相关子查询更高效、可读性更好。

## 四、代码示例
```sql
-- 每个班年龄最大的学生（用 LATERAL）
SELECT c.class_name, s.name, s.age
FROM class c
JOIN LATERAL (
  SELECT name, age FROM student
  WHERE class_id = c.id
  ORDER BY age DESC LIMIT 1
) s ON TRUE;
```
执行结果（示意）：
```
+------------+------+-----+
| class_name | name | age |
+------------+------+-----+
| 一班       | 赵六 |  21 |
| 二班       | 孙八 |  20 |
+------------+------+-----+
```

## 五、易错点
- LATERAL 后面必须紧跟子查询派生表。
- 若子查询引用了左表列，不加 LATERAL 会报 "Unknown column"。
- ON TRUE 是常见写法，逻辑条件已在子查询内。

## 六、进阶
配合窗口函数可实现更复杂的"每组前 N 条"，与 CROSS JOIN LATERAL 等价。
