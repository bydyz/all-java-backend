# 000089 存储引擎 InnoDB 与 MyISAM 对比

## 一、语法格式
```sql
-- 查看支持的引擎
SHOW ENGINES;
-- 指定引擎
CREATE TABLE t (id INT) ENGINE=InnoDB;
-- 修改引擎
ALTER TABLE t ENGINE=InnoDB;
-- 查看表引擎
SHOW TABLE STATUS LIKE 't'\G
```

## 二、核心要点
| 特性 | InnoDB | MyISAM |
|---|---|---|
| 事务 | 支持 | 不支持 |
| 行级锁 | 支持 | 只有表锁 |
| 外键 | 支持 | 不支持 |
| 崩溃恢复 | 支持（redo log） | 不支持 |
| 全文索引 | 5.6+ 支持 | 支持 |
| 计数 | COUNT(*) 需扫描 | 保存行数，快 |
| 适用场景 | 写多、事务、并发 | 读多、只读报表 |

## 三、详细讲解
MySQL 插件式存储引擎中，InnoDB 是 5.5+ 默认引擎，支持事务、行锁、外键、崩溃恢复，是绝大多数业务首选。MyISAM 表锁、无事务，但在纯读场景 COUNT(*) 快、占用小。现代版本基本都用 InnoDB，MyISAM 逐渐淘汰。还有 MEMORY、ARCHIVE 等特殊引擎。

## 四、代码示例
```sql
CREATE TABLE t_innodb (id INT PRIMARY KEY, name VARCHAR(20)) ENGINE=InnoDB;
CREATE TABLE t_myisam (id INT PRIMARY KEY, name VARCHAR(20)) ENGINE=MyISAM;
SHOW TABLE STATUS WHERE Name IN ('t_innodb','t_myisam');
```

## 五、易错点
- MyISAM 不支持事务，ROLLBACK 无效。
- 混合引擎的表不能建外键关联。
- 修改引擎会重建表，大表需谨慎。

## 六、进阶
InnoDB 的聚簇索引、change buffer、double write 机制是其高性能与可靠性的核心。
