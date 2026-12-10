# 000046 GROUP_CONCAT 拼接查询

## 一、需求场景

查询每个班级的学生名单（姓名拼成一个字符串），并按年龄降序排列姓名。

## 二、SQL 语句

```sql
SELECT
  class_id,
  GROUP_CONCAT(name ORDER BY age DESC SEPARATOR '、') AS student_names,
  COUNT(*) AS student_count
FROM student
GROUP BY class_id;
```

## 三、命令执行顺序

1. **FROM student**
2. **GROUP BY class_id** —— 按班级分组
3. **SELECT** —— GROUP_CONCAT 把每组的姓名按年龄降序拼接，用"、"分隔
4. 结果按班级ID顺序输出

> 关键点：GROUP_CONCAT 把多行合并成一行字符串，是行转列的常用手段。默认分隔符是逗号。

## 四、最后得到的结果

```text
+----------+---------------------+---------------+
| class_id | student_names       | student_count |
+----------+---------------------+---------------+
|        1 | 赵六、张三、钱七     |             3 |
|        2 | 孙八、李四           |             2 |
|        3 | 王五                |             1 |
+----------+---------------------+---------------+
```

## 五、替代的 SQL 语句

```sql
-- 替代1：DISTINCT 去重拼接
SELECT class_id, GROUP_CONCAT(DISTINCT gender) FROM student GROUP BY class_id;

-- 替代2：拼接带分数的学生名
SELECT s.class_id,
  GROUP_CONCAT(CONCAT(s.name, ':', sc.score) ORDER BY sc.score DESC) AS name_scores
FROM student s JOIN score sc ON s.id = sc.student_id
GROUP BY s.class_id;

-- 替代3：拼接ID列表用于IN
SELECT GROUP_CONCAT(id) AS ids FROM student WHERE class_id = 1;
```

## 六、MyBatis-Plus 的 XML 中如何书写

```xml
<select id="classStudentNames" resultType="com.example.vo.ClassNamesVO">
    SELECT class_id AS classId,
      GROUP_CONCAT(name ORDER BY age DESC SEPARATOR '、') AS studentNames,
      COUNT(*) AS studentCount
    FROM student
    GROUP BY class_id
</select>
```

对应的 Mapper 接口方法与 VO：

```java
/** 班级学生名单 */
List<ClassNamesVO> classStudentNames();

@Data
public class ClassNamesVO {
    private Integer classId;
    private String studentNames;
    private Long studentCount;
}
```

> 说明：结果可能被 group_concat_max_len（默认1024）截断，长名单需调大该参数。
