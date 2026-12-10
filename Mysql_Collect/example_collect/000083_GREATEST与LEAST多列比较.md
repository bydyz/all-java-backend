# 000083 GREATEST / LEAST 多列比较

> 示例库：score(student_id, chinese, math, english)。

## 一、需求场景
求每个学生多门课中的最高分、最低分，以及最高与最低的差值（极差）。

## 二、SQL 语句
```sql
SELECT student_id,
       chinese, math, english,
       GREATEST(chinese, math, english) AS max_score,
       LEAST(chinese, math, english)    AS min_score,
       GREATEST(chinese, math, english) - LEAST(chinese, math, english) AS score_range
FROM score
ORDER BY score_range DESC;
```

## 三、命令执行顺序
1. FROM 读取每行的三科成绩。
2. GREATEST 取多列最大值，LEAST 取最小值。
3. 计算极差 = 最大 - 最小。
4. ORDER BY 极差降序输出。

## 四、最后得到的结果（示意）
```
+-----------+--------+------+--------+----------+----------+------------+
| student_id| chinese| math | english| max_score| min_score| score_range|
+-----------+--------+------+--------+----------+----------+------------+
|         2 |     60 |   95 |     70 |       95 |       60 |         35 |
|         1 |     80 |   85 |     78 |       85 |       78 |          7 |
+-----------+--------+------+--------+----------+----------+------------+
```

## 五、替代的 SQL 语句
用 UNION ALL 转多行再聚合（列数可变时更灵活）：
```sql
SELECT student_id, MAX(s), MIN(s)
FROM (
  SELECT student_id, chinese s FROM score
  UNION ALL SELECT student_id, math FROM score
  UNION ALL SELECT student_id, english FROM score
) t GROUP BY student_id;
```

## 六、MyBatis-Plus XML 书写
Mapper 接口：
```java
List<ScoreRangeVO> selectScoreRange();
```
XML：
```xml
<select id="selectScoreRange" resultType="com.example.vo.ScoreRangeVO">
  SELECT student_id,
         GREATEST(chinese, math, english) AS max_score,
         LEAST(chinese, math, english) AS min_score
  FROM score
  ORDER BY max_score DESC
</select>
```
