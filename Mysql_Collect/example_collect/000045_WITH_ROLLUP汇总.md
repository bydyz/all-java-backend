# 000045 WITH ROLLUP 汇总

## 一、需求场景

统计每个班级的人数，并在最后增加一行总计。

## 二、SQL 语句

```sql
SELECT
  COALESCE(class_id, '总计') AS class_id,
  COUNT(*) AS student_count
FROM student
GROUP BY class_id WITH ROLLUP;
```

## 三、命令执行顺序

1. **FROM student**
2. **GROUP BY class_id WITH ROLLUP** —— 按班级分组，额外生成一行超级汇总（class_id 为 NULL）
3. **SELECT** —— COALESCE 把汇总行的 NULL 显示为"总计"

> 关键点：WITH ROLLUP 会在结果末尾追加汇总行，该行的分组列为 NULL。用 COALESCE/IFNULL 可美化显示。

## 四、最后得到的结果

```text
+----------+---------------+
| class_id | student_count |
+----------+---------------+
| 1        |             3 |
| 2        |             2 |
| 3        |             1 |
| 总计     |             6 |
+----------+---------------+
```

## 五、替代的 SQL 语句

```sql
-- 替代1：UNION ALL 手动追加总计行
SELECT CAST(class_id AS CHAR) AS class_id, COUNT(*) AS student_count
FROM student GROUP BY class_id
UNION ALL
SELECT '总计', COUNT(*) FROM student;

-- 替代2：GROUPING() 区分真实NULL与汇总NULL（8.0）
SELECT class_id, COUNT(*), GROUPING(class_id) AS is_total
FROM student GROUP BY class_id WITH ROLLUP;

-- 多级 ROLLUP
SELECT class_id, gender, COUNT(*)
FROM student GROUP BY class_id, gender WITH ROLLUP;
```

## 六、MyBatis-Plus 的 XML 中如何书写

```xml
<select id="countWithRollup" resultType="com.example.vo.RollupVO">
    SELECT COALESCE(class_id, '总计') AS classId, COUNT(*) AS studentCount
    FROM student
    GROUP BY class_id WITH ROLLUP
</select>
```

对应的 Mapper 接口方法与 VO：

```java
/** 分组统计含总计行 */
List<RollupVO> countWithRollup();

@Data
public class RollupVO {
    private String classId;
    private Long studentCount;
}
```

> 说明：汇总行的分组列是 NULL，用 String 类型接收（COALESCE 转成"总计"）避免类型冲突。
