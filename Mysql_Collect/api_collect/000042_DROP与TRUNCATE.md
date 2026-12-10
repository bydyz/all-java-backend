# 000042 DROP 与 TRUNCATE

## 一、语法格式

```sql
DROP TABLE [IF EXISTS] 表名;          -- 删除表
TRUNCATE TABLE 表名;                  -- 清空表数据
DROP DATABASE [IF EXISTS] 数据库名;   -- 删除数据库
```

## 二、核心要点

- `DROP TABLE`：删除整张表（结构和数据），不可回滚。
- `TRUNCATE TABLE`：清空表中所有数据，保留表结构，不可回滚。
- `DELETE`：删除数据，可回滚，可带 WHERE。
- DROP/TRUNCATE 是 DDL，隐式提交；DELETE 是 DML，事务可控。
- TRUNCATE 会重置 AUTO_INCREMENT 计数器，DELETE 不会。

## 三、参数说明

| 语句 | 类型 | 可回滚 | 重置自增 | 可带WHERE |
|------|------|--------|----------|-----------|
| `DROP` | DDL | 否 | — | 否 |
| `TRUNCATE` | DDL | 否 | 是 | 否 |
| `DELETE` | DML | 是 | 否 | 是 |

## 四、代码示例

```sql
-- 删除表（带IF EXISTS防报错）
DROP TABLE IF EXISTS temp_student;

-- 清空表数据但保留结构
TRUNCATE TABLE student_log;

-- 删除数据库
DROP DATABASE IF EXISTS test_db;

-- 对比：DELETE 可条件删除且可回滚
START TRANSACTION;
DELETE FROM student WHERE id = 100;
ROLLBACK;  -- 可撤销
```

## 五、执行结果

```text
Query OK, 0 rows affected (0.01 sec)
```

## 六、易错点与进阶

1. **易错**：DROP 后表结构和数据全部丢失，无法回滚，务必谨慎。
2. **易错**：有外键引用的表无法直接 TRUNCATE。
3. **进阶**：TRUNCATE 通常比 DELETE 快，因为不逐行记录日志。
4. **进阶**：生产环境删除数据前先备份。
