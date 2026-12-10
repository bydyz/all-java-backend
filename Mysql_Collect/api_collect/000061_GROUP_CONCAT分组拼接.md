# 000061 GROUP_CONCAT 分组拼接

## 一、语法格式

```sql
GROUP_CONCAT([DISTINCT] 列 [ORDER BY 列 [ASC|DESC]]
             [SEPARATOR '分隔符'])
```

## 二、核心要点

- `GROUP_CONCAT` 把**组内多行**拼接成一个字符串，配合 GROUP BY 使用。
- 默认分隔符是逗号 `,`，可用 `SEPARATOR` 修改。
- 支持 `DISTINCT` 去重和 `ORDER BY` 排序。
- 结果长度受 `group_concat_max_len` 限制（默认 1024 字节），超出会被截断。
- 常用于行转列、标签聚合、ID列表汇总。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `DISTINCT` | 去除重复值 |
| `ORDER BY` | 组内排序 |
| `SEPARATOR` | 自定义分隔符 |
| `group_concat_max_len` | 最大长度配置 |

## 四、代码示例

```sql
-- 每个班级的学生姓名列表
SELECT class_id, GROUP_CONCAT(name) AS students
FROM student
GROUP BY class_id;

-- 自定义分隔符 + 排序 + 去重
SELECT class_id,
  GROUP_CONCAT(DISTINCT name ORDER BY age DESC SEPARATOR '、') AS students
FROM student
GROUP BY class_id;

-- 每个学生所学课程
SELECT s.name, GROUP_CONCAT(c.course_name SEPARATOR '/') AS courses
FROM student s
JOIN score sc ON s.id = sc.student_id
JOIN course c ON sc.course_id = c.id
GROUP BY s.id, s.name;

-- 调整最大长度
SET SESSION group_concat_max_len = 10240;
```

## 五、执行结果

```text
+----------+---------------------+
| class_id | students            |
+----------+---------------------+
|        1 | 张三,赵六,钱七       |
|        2 | 李四,孙八           |
|        3 | 王五                |
+----------+---------------------+
```

## 六、易错点与进阶

1. **易错**：结果被截断（默认 1024 字节），需调大 `group_concat_max_len`。
2. **易错**：NULL 值会被忽略，组内全 NULL 时返回 NULL。
3. **进阶**：配合 `DISTINCT` 可去除重复标签/ID。
4. **进阶**：`GROUP_CONCAT` 拼接的 ID 列表可用于动态 SQL 或 IN 条件。
