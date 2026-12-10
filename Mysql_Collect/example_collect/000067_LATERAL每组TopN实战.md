# 000067 LATERAL 每组 TopN 实战

> MySQL 8.0.14+；示例库：student / class。

## 一、需求场景
查询每个班级年龄最大的学生（每组取 1 条），要求返回班级名与学生信息。

## 二、SQL 语句
```sql
SELECT c.class_name, s.name, s.age
FROM class c
JOIN LATERAL (
  SELECT name, age FROM student
  WHERE class_id = c.id
  ORDER BY age DESC, id DESC
  LIMIT 1
) s ON TRUE
ORDER BY c.id;
```

## 三、命令执行顺序
1. FROM class c：遍历每个班级。
2. 对每个班级，执行 LATERAL 子查询（可引用 c.id），按年龄降序取 1 名学生。
3. JOIN ... ON TRUE 拼接结果。
4. ORDER BY c.id 输出。

## 四、最后得到的结果（示意）
```
+------------+------+-----+
| class_name | name | age |
+------------+------+-----+
| 一班       | 赵六 |  21 |
| 二班       | 孙八 |  20 |
+------------+------+-----+
```

## 五、替代的 SQL 语句
```sql
-- 方案1：窗口函数（通用，推荐）
SELECT class_name, name, age FROM (
  SELECT c.class_name, s.name, s.age,
         ROW_NUMBER() OVER (PARTITION BY s.class_id ORDER BY s.age DESC) rn
  FROM student s JOIN class c ON s.class_id=c.id
) t WHERE rn=1;

-- 方案2：相关子查询
SELECT c.class_name, s.name, s.age
FROM student s JOIN class c ON s.class_id=c.id
WHERE s.age = (SELECT MAX(age) FROM student WHERE class_id=c.id);
```

## 六、MyBatis-Plus XML 书写
Mapper 接口：
```java
List<TopStudentVO> selectTopPerClass();
```
XML（窗口函数兼容写法）：
```xml
<select id="selectTopPerClass" resultType="com.example.vo.TopStudentVO">
  SELECT class_name, name, age FROM (
    SELECT c.class_name, s.name, s.age,
           ROW_NUMBER() OVER (PARTITION BY s.class_id ORDER BY s.age DESC) AS rn
    FROM student s JOIN class c ON s.class_id = c.id
  ) t WHERE t.rn = 1
</select>
```
