# 000082 CREATE TABLE LIKE 与表克隆

## 一、语法格式
```sql
-- 复制表结构（含索引、约束定义），不复制数据
CREATE TABLE new_t LIKE old_t;

-- 复制表结构 + 数据（CTAS）
CREATE TABLE new_t AS SELECT * FROM old_t WHERE 1=1;

-- 只建结构不建数据
CREATE TABLE new_t AS SELECT * FROM old_t WHERE 1=0;

-- 8.0.21+ 克隆表（含定义与数据，原子）
CLONE TABLE old_t TO new_t;  -- 部分发行版支持
```

## 二、核心要点
| 方式 | 结构 | 索引 | 数据 |
|---|---|---|---|
| CREATE TABLE LIKE | 完整复制 | 复制 | 不复制 |
| CREATE TABLE AS SELECT | 列与类型 | 不复制索引 | 复制 |
| CLONE TABLE | 完整 | 复制 | 复制 |

## 三、详细讲解
`LIKE` 精确复制表结构（列、索引、约束），适合建测试表、分表模板；`CTAS`（CREATE TABLE AS SELECT）按查询结果建表，列类型来自结果集，但不带索引/主键，适合快速做数据快照。需要哪种取决于是否要索引、是否要数据。

## 四、代码示例
```sql
-- 建结构相同的空表做归档
CREATE TABLE orders_archive LIKE orders;
INSERT INTO orders_archive SELECT * FROM orders WHERE create_time < '2025-01-01';

-- 快速做一份数据快照（无索引）
CREATE TABLE score_snapshot AS SELECT * FROM score;
```

## 五、易错点
- CTAS 不复制主键、索引、自增属性、外键，需手动补建。
- LIKE 复制的表无数据。
- CTAS 的列名来自 SELECT 表达式，复杂表达式需起别名。

## 六、进阶
分库分表场景中常用 LIKE 批量创建结构一致的分表。
