# 000066 sql_mode 与严格模式

## 一、语法格式

```sql
-- 查看当前 sql_mode
SELECT @@sql_mode;
SHOW VARIABLES LIKE 'sql_mode';

-- 设置
SET SESSION sql_mode = 'STRICT_TRANS_TABLES,NO_ZERO_DATE,...';
SET GLOBAL sql_mode = '...';
```

## 二、核心要点

- `sql_mode` 定义 MySQL 对 SQL 语法和数据的**校验严格程度**。
- 严格模式（STRICT_TRANS_TABLES）：非法或截断数据直接报错，而不是警告后插入。
- `ONLY_FULL_GROUP_BY`：SELECT 中非聚合列必须出现在 GROUP BY 中（8.0 默认开启）。
- `NO_ZERO_DATE` / `NO_ZERO_IN_DATE`：禁止零日期。
- `ERROR_FOR_DIVISION_BY_ZERO`：除零报错。
- 生产环境建议开启严格模式，保证数据质量。

## 三、参数说明

| sql_mode | 说明 |
|----------|------|
| `STRICT_TRANS_TABLES` | 严格模式（事务表） |
| `ONLY_FULL_GROUP_BY` | 分组列校验 |
| `NO_ZERO_DATE` | 禁止零日期 |
| `ERROR_FOR_DIVISION_BY_ZERO` | 除零报错 |
| `NO_ENGINE_SUBSTITUTION` | 引擎不存在时报错 |

## 四、代码示例

```sql
-- 查看当前模式
SELECT @@sql_mode;

-- 严格模式下，超长字符串报错
SET SESSION sql_mode = 'STRICT_TRANS_TABLES';
-- INSERT INTO student(name) VALUES (REPEAT('长',100));  -- Data too long 报错

-- 非严格模式下，超长被截断并警告
SET SESSION sql_mode = '';
-- INSERT INTO student(name) VALUES (REPEAT('长',100));  -- 截断+Warning

-- ONLY_FULL_GROUP_BY 影响
SET SESSION sql_mode = 'ONLY_FULL_GROUP_BY';
-- SELECT class_id, name FROM student GROUP BY class_id;  -- name不在GROUP BY，报错

-- 永久配置（my.cnf）
-- [mysqld]
-- sql_mode=STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,ONLY_FULL_GROUP_BY,NO_ENGINE_SUBSTITUTION
```

## 五、执行结果

```text
+-------------------------------------------+
| @@sql_mode                                |
+-------------------------------------------+
| ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,... |
+-------------------------------------------+
```

## 六、易错点与进阶

1. **易错**：升级到 8.0 后 `ONLY_FULL_GROUP_BY` 默认开启，以前的 GROUP BY 写法可能报错。
2. **易错**：非严格模式下数据被静默截断，造成数据质量问题。
3. **进阶**：迁移老系统时可临时关闭严格模式兼容，但应尽快规范 SQL。
4. **进阶**：严格模式配合合适的数据类型，能从数据库层拦截脏数据。
