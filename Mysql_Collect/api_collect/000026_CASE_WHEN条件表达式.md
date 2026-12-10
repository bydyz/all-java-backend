# 000026 CASE WHEN 条件表达式

## 一、语法格式

```sql
-- 简单 CASE
CASE 表达式
  WHEN 值1 THEN 结果1
  WHEN 值2 THEN 结果2
  ELSE 默认结果
END;

-- 搜索 CASE
CASE
  WHEN 条件1 THEN 结果1
  WHEN 条件2 THEN 结果2
  ELSE 默认结果
END;
```

## 二、核心要点

- `CASE WHEN` 实现**条件分支**，类似编程语言的 if-else。
- 简单 CASE 适合等值匹配；搜索 CASE 适合复杂条件判断。
- 可用于 SELECT 列表、WHERE、GROUP BY、ORDER BY 等位置。
- 若无匹配且无 ELSE，返回 NULL。
- 常配合聚合函数实现**条件统计**（行转列）。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `WHEN ... THEN` | 条件与结果 |
| `ELSE` | 默认结果（可选） |
| `END` | 结束标记（必需） |

## 四、代码示例

```sql
-- 分数等级划分
SELECT name, score,
  CASE
    WHEN score >= 90 THEN '优秀'
    WHEN score >= 80 THEN '良好'
    WHEN score >= 60 THEN '及格'
    ELSE '不及格'
  END AS 等级
FROM score;

-- 条件统计：行转列
SELECT
  SUM(CASE WHEN gender='男' THEN 1 ELSE 0 END) AS 男生数,
  SUM(CASE WHEN gender='女' THEN 1 ELSE 0 END) AS 女生数
FROM student;
```

## 五、执行结果

```text
+--------+-------+--------+
| name   | score | 等级   |
+--------+-------+--------+
| 张三   |    95 | 优秀   |
| 李四   |    88 | 良好   |
+--------+-------+--------+
```

## 六、易错点与进阶

1. **易错**：忘记写 `END` 会报语法错误。
2. **易错**：简单 CASE 与搜索 CASE 语法混用导致错误。
3. **进阶**：`CASE WHEN` 配合 SUM/COUNT 是行转列的经典写法。
4. **进阶**：MySQL 的 `IF()` 函数可实现简单分支，但 CASE 更标准、可读性更好。
