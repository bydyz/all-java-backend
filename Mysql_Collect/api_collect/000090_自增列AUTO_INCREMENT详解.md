# 000090 自增列 AUTO_INCREMENT 详解

## 一、语法格式
```sql
CREATE TABLE t (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50)
) AUTO_INCREMENT=1000;   -- 指定起始值

-- 修改下一个自增值
ALTER TABLE t AUTO_INCREMENT = 2000;
-- 查看下一个自增值
SELECT AUTO_INCREMENT FROM information_schema.TABLES
WHERE TABLE_NAME='t' AND TABLE_SCHEMA=DATABASE();
-- 获取最后插入的 id
SELECT LAST_INSERT_ID();
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| 要求 | 必须是索引列（通常主键），每表最多一个 |
| 起点 | 默认 1，可用 AUTO_INCREMENT= 指定 |
| 步长 | auto_increment_increment / offset（主从常用） |
| InnoDB 8.0 | 自增值持久化，重启不回退 |
| 删除不复用 | 删除最大 id 后，新插入仍从更大值开始 |

## 三、详细讲解
AUTO_INCREMENT 自动生成递增唯一值，常作主键。5.7 及以前自增值存在内存，重启可能回退导致主键冲突；8.0 改为持久化。批量插入、INSERT ... SELECT 会预分配自增值，可能出现"跳号"——这是正常现象，自增只保证唯一递增，不保证连续。

## 四、代码示例
```sql
CREATE TABLE user_t (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(20));
INSERT INTO user_t(name) VALUES ('a'),('b'),('c');
SELECT LAST_INSERT_ID();  -- 3（批量插入返回最后一个 id）
SELECT * FROM user_t;
```
执行结果：
```
+----+------+
| id | name |
+----+------+
|  1 | a    |
|  2 | b    |
|  3 | c    |
+----+------+
```

## 五、易错点
- LAST_INSERT_ID() 是会话级，只反映本连接最后一次插入。
- 事务回滚后自增值不回退，会跳号。
- DELETE 后自增值不会重用（TRUNCATE 会重置）。

## 六、进阶
分布式系统用雪花算法 / 号段模式替代自增，避免单点与冲突。
