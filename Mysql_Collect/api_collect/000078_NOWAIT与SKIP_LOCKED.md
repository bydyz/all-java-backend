# 000078 NOWAIT 与 SKIP LOCKED（8.0）

## 一、语法格式
```sql
SELECT ... FOR UPDATE NOWAIT;         -- 拿不到锁立即报错
SELECT ... FOR UPDATE SKIP LOCKED;    -- 跳过已锁定的行
SELECT ... FOR SHARE NOWAIT;
SELECT ... FOR SHARE SKIP LOCKED;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| NOWAIT | 遇到锁等待立即返回错误（ER_LOCK_NOWAIT），不等待 |
| SKIP LOCKED | 直接跳过被其他事务锁定的行，只处理可用行 |
| 版本 | MySQL 8.0 |
| 典型场景 | 任务队列、并发消费、避免长等待 |

## 三、详细讲解
默认情况下 `FOR UPDATE` 遇到行锁会阻塞等待。NOWAIT 让等待变为"立即失败"，适合不能容忍阻塞的场景；SKIP LOCKED 让查询跳过被锁的行，非常适合多消费者并发领取任务的队列模型——每个消费者拿不同的行，互不冲突。

## 四、代码示例
```sql
-- 任务队列：多个 worker 各取一条未处理任务
START TRANSACTION;
SELECT id, payload FROM job_queue
WHERE status='TODO'
ORDER BY id
LIMIT 1
FOR UPDATE SKIP LOCKED;
-- 处理该任务...
UPDATE job_queue SET status='DONE' WHERE id = 上一步的id;
COMMIT;
```
结果：多个 worker 并发执行时，各自拿到不同任务，不会重复处理、不会互相阻塞。

## 五、易错点
- SKIP LOCKED 可能导致结果集"不稳定"（并发下每次返回行不同）。
- 不适合要求强一致、必须读到全部行的场景。
- NOWAIT 报错需应用侧捕获处理。

## 六、进阶
SKIP LOCKED 是实现高性能消息队列、抢单系统的常用技巧。
