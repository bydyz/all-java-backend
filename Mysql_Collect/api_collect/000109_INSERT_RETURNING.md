# 000109 INSERT ... RETURNING（8.0.21+）

## 一、语法格式
```sql
-- 返回插入生成的值
INSERT INTO t (name) VALUES ('a'), ('b')
RETURNING id, name;

-- 也可用于 REPLACE
REPLACE INTO t (id, name) VALUES (1, 'x') RETURNING id, name;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| RETURNING | 返回实际插入/替换后的列值 |
| 典型用途 | 获取自增 id，替代 LAST_INSERT_ID() |
| 多行 | 返回所有插入行的值 |
| 版本 | MySQL 8.0.21+（INSERT），REPLACE 8.0.21+ |

## 三、详细讲解
RETURNING 让 INSERT 直接返回插入后的行数据，尤其方便获取自增主键或默认值。相比先 INSERT 再 LAST_INSERT_ID() 查询，一次往返即可拿到结果，简化应用逻辑。

## 四、代码示例
```sql
CREATE TABLE t (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(20));
INSERT INTO t (name) VALUES ('张三'), ('李四') RETURNING id, name;
```
执行结果：
```
+----+------+
| id | name |
+----+------+
|  1 | 张三 |
|  2 | 李四 |
+----+------+
```

## 五、易错点
- 5.7 及早期 8.0 不支持，注意版本。
- RETURNING 返回的是插入后的值（含自增、默认值）。
- INSERT ... SELECT ... RETURNING 也支持，但返回所有插入行。

## 六、进阶
MyBatis 中可用 useGeneratedKeys 达到类似效果（见实例篇 MyBatis 写法）。
