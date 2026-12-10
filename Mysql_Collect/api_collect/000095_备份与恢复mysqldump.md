# 000095 备份与恢复（mysqldump）

## 一、语法格式
```bash
# 备份单个库（含建表与数据）
mysqldump -u root -p db_name > db_backup.sql

# 备份指定表
mysqldump -u root -p db_name t1 t2 > tables.sql

# 只备份结构
mysqldump -u root -p -d db_name > schema.sql

# 只备份数据
mysqldump -u root -p -t db_name > data.sql

# 备份所有库
mysqldump -u root -p --all-databases > all.sql

# 恢复
mysql -u root -p db_name < db_backup.sql
```

## 二、核心要点
| 参数 | 说明 |
|---|---|
| --single-transaction | InnoDB 一致性快照备份，不锁表（推荐） |
| --master-data=2 | 记录 binlog 位点，用于时间点恢复 |
| -d / --no-data | 只导结构 |
| -t / --no-create-info | 只导数据 |
| --routines --events --triggers | 包含存储过程/事件/触发器 |
| --hex-blob | 二进制字段用十六进制，避免乱码 |

## 三、详细讲解
mysqldump 是逻辑备份工具，导出 SQL 脚本，可读性好、跨版本兼容。对 InnoDB 用 `--single-transaction` 在事务内一致性读取，不阻塞写操作。大库（TB 级）mysqldump 慢，应考虑物理备份 Percona XtraBackup 或快照。恢复时先建空库再 source 脚本。

## 四、代码示例
```bash
# 生产推荐：一致性 + binlog 位点 + 存储过程
mysqldump -u root -p --single-transaction \
  --master-data=2 --routines --events --triggers \
  --hex-blob db_name > full_backup.sql

# 恢复
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS db_name;"
mysql -u root -p db_name < full_backup.sql
```

## 五、易错点
- MyISAM 表用 --single-transaction 无法保证一致性，需 --lock-tables。
- 备份文件含敏感数据，注意权限与加密。
- 字符集不一致会导致恢复乱码，指定 --default-character-set=utf8mb4。

## 六、进阶
定期全量备份 + binlog 增量，可实现任意时间点恢复（PITR）。
