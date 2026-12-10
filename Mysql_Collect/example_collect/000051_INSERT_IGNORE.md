# 000051 INSERT IGNORE 忽略冲突

## 一、需求场景

批量导入学生数据，遇到重复学号（主键冲突）时跳过，不中断导入。

## 二、SQL 语句

```sql
INSERT IGNORE INTO student (id, name, age, class_id) VALUES
  (1, '张三(重复)', 20, 1),   -- id=1已存在，忽略
  (100, '新同学A', 20, 1),    -- 插入
  (101, '新同学B', 19, 2);    -- 插入
```

## 三、命令执行顺序

1. **INSERT IGNORE INTO** —— 尝试插入每一行
2. 遇到唯一键/主键冲突时**忽略该行**，继续处理后续行
3. 非冲突行正常插入

> 关键点：IGNORE 会把某些错误（重复键、非法值）降级为警告，不中断语句。与 ON DUPLICATE KEY UPDATE 的区别：IGNORE 跳过，DUPLICATE 更新。

## 四、最后得到的结果

```text
Query OK, 2 rows affected, 1 warning (0.01 sec)
Records: 3  Duplicates: 1  Warnings: 1

SELECT id, name FROM student WHERE id IN (1,100,101);
+-----+----------+
| id  | name     |
+-----+----------+
|   1 | 张三      |  <- 保持原值，未被覆盖
| 100 | 新同学A  |
| 101 | 新同学B  |
+-----+----------+
```

## 五、替代的 SQL 语句

```sql
-- 替代1：ON DUPLICATE KEY UPDATE（冲突时更新）
INSERT INTO student (id, name) VALUES (1, '张三(更新)')
ON DUPLICATE KEY UPDATE name = VALUES(name);

-- 替代2：REPLACE（冲突时删除再插入）
REPLACE INTO student (id, name, age) VALUES (1, '张三', 21);

-- 替代3：先查后插（应用层判断，避免并发问题需配合锁）
INSERT INTO student (id, name) SELECT 200, '新同学C'
WHERE NOT EXISTS (SELECT 1 FROM student WHERE id = 200);
```

## 六、MyBatis-Plus 的 XML 中如何书写

```xml
<insert id="insertIgnoreStudents">
    INSERT IGNORE INTO student (id, name, age, class_id) VALUES
    <foreach collection="students" item="s" separator=",">
        (#{s.id}, #{s.name}, #{s.age}, #{s.classId})
    </foreach>
</insert>
```

对应的 Mapper 接口方法：

```java
/** 忽略冲突批量插入 */
int insertIgnoreStudents(@Param("students") List<Student> students);
```

> 说明：INSERT IGNORE 适合幂等的批量导入。但会吞掉其他错误（如数据类型错误），生产环境需权衡。
