# 000040 CREATE TABLE 建表

## 一、语法格式

```sql
CREATE TABLE [IF NOT EXISTS] 表名 (
  列名 数据类型 [约束] [COMMENT '注释'],
  列名2 数据类型 [约束],
  PRIMARY KEY (列),
  INDEX 索引名 (列)
) [ENGINE=InnoDB] [DEFAULT CHARSET=utf8mb4] [COMMENT='表注释'];
```

## 二、核心要点

- `CREATE TABLE` 创建表结构，需定义列名、数据类型、约束。
- `IF NOT EXISTS` 避免表已存在时报错。
- 常用存储引擎 InnoDB（支持事务、行锁、外键）。
- 推荐字符集 `utf8mb4`（支持 emoji）。
- 建表是 DDL 操作，隐式提交，不可回滚。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `IF NOT EXISTS` | 表不存在才创建 |
| `PRIMARY KEY` | 主键 |
| `ENGINE` | 存储引擎，默认 InnoDB |
| `CHARSET` | 字符集，推荐 utf8mb4 |
| `COMMENT` | 注释 |

## 四、代码示例

```sql
CREATE TABLE IF NOT EXISTS student (
  id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  name VARCHAR(50) NOT NULL COMMENT '姓名',
  age INT DEFAULT 0 COMMENT '年龄',
  gender CHAR(1) DEFAULT NULL COMMENT '性别',
  class_id BIGINT COMMENT '班级ID',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_class_id (class_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';
```

## 五、执行结果

```text
Query OK, 0 rows affected (0.02 sec)
```

## 六、易错点与进阶

1. **易错**：VARCHAR 长度设置过大或过小，需按实际业务评估。
2. **易错**：不使用 utf8mb4 导致无法存储 emoji。
3. **进阶**：`CREATE TABLE ... LIKE 旧表` 复制表结构；`CREATE TABLE ... AS SELECT` 复制结构和数据（无索引约束）。
4. **进阶**：合理设计字段类型、建立必要索引，是性能优化的基础。
