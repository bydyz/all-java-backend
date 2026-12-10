# 000066 INTERSECT / EXCEPT 集合运算实战

> MySQL 8.0.31+；示例库：student / course / score。

## 一、需求场景
1) 找出同时选了"数学"和"英语"的学生（交集）。
2) 找出选了数学但没选英语的学生（差集）。

假设 course: 1=数学, 2=英语。

## 二、SQL 语句
```sql
-- 交集：同时选两门
SELECT student_id FROM score WHERE course_id=1
INTERSECT
SELECT student_id FROM score WHERE course_id=2;

-- 差集：选数学没选英语
SELECT student_id FROM score WHERE course_id=1
EXCEPT
SELECT student_id FROM score WHERE course_id=2;
```

## 三、命令执行顺序
1. 分别执行上下两个 SELECT 得到结果集。
2. INTERSECT 取两集合公共行并去重；EXCEPT 取上集合减去下集合。
3. 输出最终 id 列表。

## 四、最后得到的结果（示意）
```
交集 student_id: 2, 5
差集 student_id: 1, 3, 4
```

## 五、替代的 SQL 语句
```sql
-- 交集：GROUP BY + HAVING（老版本通用）
SELECT student_id FROM score
WHERE course_id IN (1,2)
GROUP BY student_id HAVING COUNT(DISTINCT course_id)=2;

-- 差集：NOT EXISTS
SELECT DISTINCT s.student_id FROM score s
WHERE s.course_id=1 AND NOT EXISTS (
  SELECT 1 FROM score x
  WHERE x.student_id=s.student_id AND x.course_id=2);
```

## 六、MyBatis-Plus XML 书写
Mapper 接口：
```java
List<Integer> selectBothCourses();
```
XML（老版本兼容写法，推荐）：
```xml
<select id="selectBothCourses" resultType="java.lang.Integer">
  SELECT student_id FROM score
  WHERE course_id IN (1, 2)
  GROUP BY student_id
  HAVING COUNT(DISTINCT course_id) = 2
</select>
```
