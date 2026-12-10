# 000076 SELECT ... FOR UPDATE 与 LOCK IN SHARE MODE

## 一、语法格式
```sql
-- 排他锁（X 锁 / 写锁）
SELECT ... FROM t WHERE ... FOR UPDATE;

-- 共享锁（S 锁 / 读锁）
SELECT ... FROM t WHERE ... LOCK IN SHARE MODE;
-- 8.0 也支持
SELECT ... FROM t WHERE ... FOR SHARE;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| FOR UPDATE | 对选中行加排他锁，其他事务不能再加 X 锁或改这些行 |
| LOCK IN SHARE MODE / FOR SHARE | 加共享锁，其他事务可读不可改 |
| 生效前提 | 必须在事务中（BEGIN ... COMMIT），且 InnoDB、命中索引 |
| 锁范围 | 命中索引时锁行；无索引可能升级为表锁/间隙锁 |

## 三、详细讲解
这是实现**悲观锁**的基础。典型场景：扣库存、转账——先 `SELECT ... FOR UPDATE` 锁住记录，检查/计算后更新，最后提交。因为同一时刻只有一个事务能持有 X 锁，避免了并发修改冲突。务必命中索引，否则锁范围扩大、并发下降甚至死锁。

## 四、代码示例
```sql
START TRANSACTION;
-- 锁住 id=1 的库存行
SELECT stock FROM goods WHERE id=1 FOR UPDATE;
-- 事务内做判断并扣减
UPDATE goods SET stock = stock - 1 WHERE id=1 AND stock > 0;
COMMIT;
```
结果：并发的两个事务不会同时读到最后一份库存，避免超卖。

## 五、易错点
- 不在事务中使用，FOR UPDATE 几乎立即释放，无意义。
- WHERE 不走索引会锁住更多行（甚至全表）。
- 加锁顺序不一致容易导致死锁。

## 六、进阶
配合 `NOWAIT` / `SKIP LOCKED`（8.0）可控制锁等待行为，常用于队列消费。
