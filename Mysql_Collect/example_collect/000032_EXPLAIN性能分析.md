# 000032 EXPLAIN 性能分析

## 一、需求场景

分析一条查询是否用上索引，找出性能瓶颈并优化。

## 二、SQL 语句

```sql
-- 未建索引时分析
EXPLAIN SELECT * FROM student WHERE name = '张三';

-- 建索引后再次分析
CREATE INDEX idx_name ON student(name);
EXPLAIN SELECT * FROM student WHERE name = '张三';
```

## 三、命令执行顺序

EXPLAIN 并非真正执行查询，而是输出**执行计划**。关注字段：

1. **type** —— 访问类型（ALL=全表扫描最差；ref/range/const 较好）
2. **possible_keys** —— 可能用的索引
3. **key** —— 实际用的索引
4. **rows** —— 预估扫描行数
5. **Extra** —— 额外信息（Using filesort/Using temporary 需警惕）

## 四、最后得到的结果

```text
-- 建索引前：type=ALL，key=NULL，rows=6 → 全表扫描
+----+------+------+------------------+------+------+-------+
| id | table| type | possible_keys    | key  | rows | Extra |
+----+------+------+------------------+------+------+-------+
|  1 |student| ALL | NULL             | NULL |    6 | Using where |
+----+------+------+------------------+------+------+-------+

-- 建索引后：type=ref，key=idx_name，rows=1 → 走索引
+----+------+------+------------------+----------+------+-------+
| id | table| type | possible_keys    | key      | rows | Extra |
+----+------+------+------------------+----------+------+-------+
|  1 |student| ref | idx_name         | idx_name |    1 | NULL  |
+----+------+------+------------------+----------+------+-------+
```

## 五、替代的 SQL 语句

```sql
-- 替代1：EXPLAIN ANALYZE（MySQL 8.0.18+，实际执行并显示真实耗时）
EXPLAIN ANALYZE SELECT * FROM student WHERE name = '张三';

-- 替代2：FORMAT=JSON 输出JSON格式
EXPLAIN FORMAT=JSON SELECT * FROM student WHERE name = '张三';

-- 替代3：查看索引使用情况
SHOW INDEX FROM student;
```

## 六、MyBatis-Plus 的 XML 中如何书写

EXPLAIN 一般用于独立分析，不写进业务 XML。若需记录慢查询，可结合日志：

```xml
<!-- 业务SQL本身无需EXPLAIN前缀 -->
<select id="getByName" resultType="com.example.entity.Student">
    SELECT id, name, age FROM student WHERE name = #{name}
</select>
```

> 说明：开发时用 EXPLAIN 验证 SQL 走索引情况，是性能优化的必备技能。关注 type 是否为 ALL、key 是否为 NULL、rows 是否过大。
