# 000041 ALTER TABLE 修改表

## 一、语法格式

```sql
ALTER TABLE 表名 操作;
-- 常见操作
ADD COLUMN 列名 类型           -- 加列
DROP COLUMN 列名               -- 删列
MODIFY COLUMN 列名 新类型      -- 改类型
CHANGE COLUMN 旧名 新名 类型   -- 改名+改类型
ADD INDEX 索引名 (列)          -- 加索引
DROP INDEX 索引名              -- 删索引
RENAME TO 新表名               -- 改表名
```

## 二、核心要点

- `ALTER TABLE` 修改已存在表的结构，是 DDL 操作，隐式提交。
- MySQL 8.0 支持**快速加列**（instant add column），大表加列到末尾不会锁表重建。
- 修改列类型、删除列通常需要重建表，大表操作需谨慎，应在业务低峰执行。
- 生产环境大表 DDL 建议使用 `pt-online-schema-change` 或 `gh-ost` 在线变更工具。

## 三、参数说明

| 操作 | 说明 |
|------|------|
| `ADD COLUMN` | 增加列，可用 `AFTER 列` 指定位置 |
| `DROP COLUMN` | 删除列 |
| `MODIFY` | 修改列类型/属性 |
| `CHANGE` | 重命名列 |
| `RENAME TO` | 重命名表 |

## 四、代码示例

```sql
-- 增加列
ALTER TABLE student ADD COLUMN phone VARCHAR(20) COMMENT '手机号' AFTER age;

-- 修改列类型
ALTER TABLE student MODIFY COLUMN age SMALLINT DEFAULT 0;

-- 重命名列
ALTER TABLE student CHANGE COLUMN phone mobile VARCHAR(20);

-- 删除列
ALTER TABLE student DROP COLUMN mobile;

-- 增加索引
ALTER TABLE student ADD INDEX idx_name (name);

-- 重命名表
ALTER TABLE student RENAME TO students;
```

## 五、执行结果

```text
Query OK, 0 rows affected (0.03 sec)
Records: 0  Duplicates: 0  Warnings: 0
```

## 六、易错点与进阶

1. **易错**：MODIFY 时需写完整列定义，否则会丢失原有属性（如 NOT NULL、COMMENT）。
2. **易错**：大表 ALTER 可能长时间锁表，影响业务。
3. **进阶**：MySQL 8.0 的 `ALGORITHM=INPLACE, LOCK=NONE` 可减少锁表时间。
4. **进阶**：先评估 DDL 对业务的影响，选择低峰期执行。
