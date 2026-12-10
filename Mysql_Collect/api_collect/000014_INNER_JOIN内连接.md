# 000014 INNER JOIN 内连接

## 一、语法格式

```sql
SELECT 列名
FROM 表A
INNER JOIN 表B ON 表A.列 = 表B.列;
-- 简写：FROM 表A, 表B WHERE 表A.列 = 表B.列
```

## 二、核心要点

- 内连接只返回**两表匹配成功**的行，任一侧无匹配则被丢弃。
- `ON` 指定连接条件；`INNER` 可省略，直接写 `JOIN`。
- 多表连接时可连续写多个 JOIN。
- 内连接结果 = 两表的交集。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `INNER JOIN` | 内连接关键字 |
| `ON` | 连接条件 |
| `USING(列)` | 两表同名列时的简写 |
| 表别名 | 简化书写，避免歧义 |

## 四、代码示例

```sql
-- 查询学生及其班级名称
SELECT s.id, s.name, c.class_name
FROM student s
INNER JOIN class c ON s.class_id = c.id;

-- 使用 USING（要求两表都有 id 列时需注意语义）
SELECT s.name, c.class_name
FROM student s
JOIN class c ON s.class_id = c.id;

-- 三表连接：学生-班级-成绩
SELECT s.name, c.class_name, sc.score
FROM student s
JOIN class c ON s.class_id = c.id
JOIN score sc ON s.id = sc.student_id;
```

## 五、执行结果

```text
+----+--------+-----------+
| id | name   | class_name|
+----+--------+-----------+
|  1 | 张三   | 高三一班  |
|  2 | 李四   | 高三二班  |
+----+--------+-----------+
```

## 六、易错点与进阶

1. **易错**：忘记写 ON 条件会产生笛卡尔积，结果爆炸式增长。
2. **易错**：列名歧义时未加表别名前缀，报 `Column is ambiguous` 错误。
3. **进阶**：为连接字段建立索引可大幅提升 JOIN 性能。
4. **进阶**：小表驱动大表，MySQL 优化器通常会自动选择驱动表。
