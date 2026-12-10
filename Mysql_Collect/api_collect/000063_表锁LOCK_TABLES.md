# 000063 表锁 LOCK TABLES

## 一、语法格式

```sql
LOCK TABLES 表名1 [READ | WRITE], 表名2 [READ | WRITE], ...;
-- 执行操作
UNLOCK TABLES;

-- 事务内行锁（InnoDB）
SELECT ... FOR UPDATE;          -- 排他行锁
SELECT ... LOCK IN SHARE MODE;  -- 共享行锁
```

## 二、核心要点

- MySQL 支持**表级锁**（MyISAM/InnoDB 均支持）和**行级锁**（仅 InnoDB）。
- `READ` 锁（共享）：多个会话可同时读，阻塞写。
- `WRITE` 锁（排他）：独占，阻塞其他会话的读写。
- `LOCK TABLES` 是显式表锁，会话结束或 `UNLOCK TABLES` 释放。
- InnoDB 更推荐行锁（粒度小、并发高），表锁主要用于特殊维护场景。

## 三、参数说明

| 锁类型 | 说明 |
|--------|------|
| `READ` | 表共享读锁 |
| `WRITE` | 表独占写锁 |
| `FOR UPDATE` | 行级排他锁 |
| `LOCK IN SHARE MODE` | 行级共享锁 |

## 四、代码示例

```sql
-- 显式表锁
LOCK TABLES student READ;
SELECT * FROM student;         -- 可读
-- INSERT INTO student ...;    -- 加锁期间本会话写也会报错
UNLOCK TABLES;

-- 写锁演示
LOCK TABLES student WRITE;
INSERT INTO student (name, age) VALUES ('测试', 20);
UNLOCK TABLES;

-- InnoDB 行锁（推荐，事务内）
START TRANSACTION;
SELECT * FROM student WHERE id = 1 FOR UPDATE;
UPDATE student SET age = 21 WHERE id = 1;
COMMIT;

-- 查看锁等待
SHOW PROCESSLIST;
SELECT * FROM information_schema.INNODB_LOCK_WAITS;
```

## 五、执行结果

```text
Query OK, 0 rows affected (0.00 sec)
```

## 六、易错点与进阶

1. **易错**：加了 READ 锁后，本会话也不能写该表，会报错。
2. **易错**：`LOCK TABLES` 会隐式提交当前事务。
3. **进阶**：InnoDB 的行锁基于索引，无索引时退化为表锁。
4. **进阶**：排查死锁用 `SHOW ENGINE INNODB STATUS`。
