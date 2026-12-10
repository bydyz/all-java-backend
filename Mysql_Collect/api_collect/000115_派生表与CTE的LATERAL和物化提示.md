# 000115 派生表、CTE 与物化提示综合

## 一、语法格式
```sql
-- CTE 结构
WITH cte1 AS (SELECT ...),
     cte2 AS (SELECT ... FROM cte1)
SELECT * FROM cte2;

-- 物化/合并提示
SELECT /*+ MATERIALIZED */ ... ;  -- 提示物化（部分版本）
SELECT /*+ INLINE */ ... ;        -- 提示内联合并

-- 8.0 CTE 可加列清单
WITH cte1(col_a, col_b) AS (SELECT ...) SELECT ...;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| CTE vs 派生表 | CTE 可复用、可读性好，语义上都是子查询 |
| 物化 | 先算子查询结果存临时表 |
| 合并/内联 | 把子查询融入外层，整体优化 |
| 递归 CTE | 必须物化（见 000079） |

## 三、详细讲解
CTE 提升了复杂 SQL 的可读性与可维护性，可在一个语句中多次引用。优化器对非递归 CTE 默认尝试合并（内联），对含聚合/DISTINCT/递归的则物化。理解合并与物化有助于读懂执行计划、针对性优化。

## 四、代码示例
```sql
WITH high_score AS (
  SELECT student_id, course_id, score FROM score WHERE score >= 90
)
SELECT h.student_id, COUNT(*) AS high_cnt
FROM high_score h
GROUP BY h.student_id;
```
若 high_score 被合并，优化器会把 `score>=90` 条件下推，直接走 score 索引。

## 五、易错点
- CTE 在一次查询内有效，不能跨语句复用（除 SESSION 层面无此概念）。
- 多次引用同一 CTE 可能被物化一次复用，也可能各自展开，视优化器决定。
- 递归 CTE 深度受 cte_max_recursion_depth 限制。

## 六、进阶
用 EXPLAIN FORMAT=TREE 观察 CTE 是合并还是物化。
