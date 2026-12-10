# 000067 GROUPING SETS / ROLLUP / CUBE 多维分组

## 一、语法格式
```sql
-- 1) GROUP BY ... WITH ROLLUP（MySQL 特有简写）
SELECT 维度列, SUM(度量列) FROM 表 GROUP BY 维度列 WITH ROLLUP;

-- 2) GROUPING SETS：一次查询指定多个分组维度组合
SELECT a, b, SUM(x)
FROM t
GROUP BY GROUPING SETS ((a, b), (a), ());

-- 3) ROLLUP：按从左到右逐级上卷（n 维产生 n+1 个层级）
GROUP BY ROLLUP(a, b, c);

-- 4) CUBE：所有维度组合（n 维产生 2^n 个层级）
GROUP BY CUBE(a, b);
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| 空行含义 | 汇总行中未参与分组的列显示为 NULL |
| 区分真 NULL 与汇总 NULL | 用 `GROUPING(col)` 返回 1 表示汇总行，0 表示原始数据 |
| ROLLUP(a,b,c) | 等价于 GROUPING SETS ((a,b,c),(a,b),(a),()) |
| CUBE(a,b) | 等价于 GROUPING SETS ((a,b),(a),(b),()) |
| 版本 | GROUPING SETS/ROLLUP/CUBE 需 MySQL 8.0；WITH ROLLUP 5.7 亦有 |

## 三、详细讲解
GROUPING SETS 让你在**一条 SQL** 里同时产出多个维度的聚合结果，避免写多条 UNION。ROLLUP 生成"明细→小计→总计"的层级报表；CUBE 生成所有维度的交叉组合，适合多维分析（OLAP）。

`GROUPING(col)` 是关键：因为汇总行和真实数据里都可能出现 NULL，单看 NULL 无法区分。`GROUPING(col)=1` 一定是数据库生成的汇总占位。

## 四、代码示例
```sql
SELECT
  IF(GROUPING(class_id)=1,'总计', CAST(class_id AS CHAR)) AS class_id,
  IF(GROUPING(gender)=1,'全部', gender) AS gender,
  COUNT(*) AS cnt,
  AVG(age) AS avg_age
FROM student
GROUP BY ROLLUP(class_id, gender);
```
执行结果（示意）：
```
+----------+--------+-----+---------+
| class_id | gender | cnt | avg_age |
+----------+--------+-----+---------+
| 1        | 男     |   2 |   20.50 |
| 1        | 全部   |   3 |   19.67 |
| 2        | 女     |   1 |   20.00 |
| 总计     | 全部   |   6 |   20.17 |
+----------+--------+-----+---------+
```

## 五、易错点
- WITH ROLLUP 的结果里 ORDER BY 只能用聚合函数或 GROUPING 判断，不能直接用别名排序出层级。
- CUBE 维度多时结果集指数膨胀，谨慎使用。
- 别把汇总行的 NULL 当成真实 NULL，务必用 GROUPING() 区分。

## 六、进阶
可以组合：`GROUP BY a, ROLLUP(b,c)` = 先固定 a，再对 b,c 上卷。
