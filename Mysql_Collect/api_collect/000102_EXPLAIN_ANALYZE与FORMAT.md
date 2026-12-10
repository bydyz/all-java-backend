# 000102 EXPLAIN ANALYZE 与 FORMAT 选项

## 一、语法格式
```sql
EXPLAIN SELECT ...;                    -- 基础执行计划
EXPLAIN FORMAT=JSON SELECT ...;        -- JSON 格式（详细）
EXPLAIN FORMAT=TREE SELECT ...;        -- 树形格式（8.0.16+）
EXPLAIN ANALYZE SELECT ...;            -- 实际执行并输出真实耗时（8.0.18+）
-- 8.0.19+ ANALYZE 支持 FORMAT=TREE
EXPLAIN ANALYZE FORMAT=TREE SELECT ...;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| EXPLAIN | 只估算，不真正执行 |
| EXPLAIN ANALYZE | 真正执行 SQL，输出估算 vs 实际行数/耗时 |
| FORMAT=JSON | 结构化，含 cost、rows、条件详情 |
| FORMAT=TREE | 8.0 树形展示，清晰显示 Join 算法与迭代信息 |
| ANALYZE 代价 | 会实际执行，UPDATE/DELETE 需用事务回滚保护 |

## 三、详细讲解
EXPLAIN ANALYZE 是调优利器：它执行查询并对比优化器估算行数（estimated）与实际行数（actual），差异大说明统计信息不准或索引选择错误。FORMAT=TREE 直观展示执行树的每一层（如 Hash Join、Index Scan）及耗时，比传统表格更易读。

## 四、代码示例
```sql
EXPLAIN ANALYZE
SELECT s.name, c.class_name
FROM student s JOIN class c ON s.class_id=c.id
WHERE s.age > 18;
```
输出（示意）：
```
-> Nested loop inner join  (actual time=0.1..2.3 rows=50 loops=1)
    -> Filter: (s.age > 18)  (actual time=0.05..0.5 rows=60)
    -> Index lookup on c using PRIMARY (id=s.class_id)
```

## 五、易错点
- EXPLAIN ANALYZE 真正执行，对大表 UPDATE 要包在事务里回滚。
- 估算与实际差异大时先 ANALYZE TABLE 更新统计。
- FORMAT=TREE 需 8.0.16+。

## 六、进阶
结合直方图（000077）与索引提示（000075）综合调优。
