# 000039 REPLACE 与 LOAD DATA

## 一、语法格式

```sql
-- REPLACE：存在则删除后插入，不存在则插入
REPLACE INTO 表名 (列1, 列2) VALUES (值1, 值2);

-- LOAD DATA：高速导入文件数据
LOAD DATA [LOCAL] INFILE '文件路径'
INTO TABLE 表名
[CHARACTER SET 字符集]
FIELDS TERMINATED BY ',' OPTIONALLY ENCLOSED BY '"'
LINES TERMINATED BY '\n'
(列1, 列2, ...);
```

## 二、核心要点

- `REPLACE` 根据主键/唯一键判断：冲突则先删除旧行再插入新行。
- `REPLACE` 语义不同于 `INSERT ... ON DUPLICATE KEY UPDATE`（后者是更新）。
- `LOAD DATA INFILE` 是从文件批量导入数据的高性能方式，比逐条 INSERT 快很多。
- `LOCAL` 关键字表示从客户端读取文件。
- 导入前需确认字段分隔符、行分隔符、字符集。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `REPLACE INTO` | 替换插入 |
| `LOAD DATA INFILE` | 从文件导入 |
| `FIELDS TERMINATED BY` | 字段分隔符 |
| `LINES TERMINATED BY` | 行分隔符 |

## 四、代码示例

```sql
-- REPLACE 演示
REPLACE INTO student (id, name, age) VALUES (1, '张三', 21);
-- 若id=1已存在，先删后插；否则直接插入

-- 从CSV导入
LOAD DATA LOCAL INFILE 'D:/data/students.csv'
INTO TABLE student
CHARACTER SET utf8mb4
FIELDS TERMINATED BY ',' OPTIONALLY ENCLOSED BY '"'
LINES TERMINATED BY '\n'
(id, name, age, class_id);
```

## 五、执行结果

```text
Query OK, 10000 rows affected (0.35 sec)
Records: 10000  Deleted: 0  Skipped: 0  Warnings: 0
```

## 六、易错点与进阶

1. **易错**：REPLACE 会触发 DELETE + INSERT，可能触发删除触发器，且自增ID会变化。
2. **易错**：LOAD DATA 文件路径和权限问题，LOCAL 需在客户端允许。
3. **进阶**：`INSERT ... ON DUPLICATE KEY UPDATE` 通常比 REPLACE 更安全高效。
4. **进阶**：大批量导入时可先关闭索引，导入后再重建，提升速度。
