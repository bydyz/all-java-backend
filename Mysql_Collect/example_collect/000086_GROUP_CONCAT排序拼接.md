# 000086 GROUP_CONCAT 排序拼接与去重

> 示例库：student(name, class_id, age)。

## 一、需求场景
按班级把学生姓名拼接成字符串，要求按年龄排序、去重、自定义分隔符。

## 二、SQL 语句
```sql
-- 基本拼接
SELECT class_id, GROUP_CONCAT(name) AS names
FROM student GROUP BY class_id;

-- 排序 + 自定义分隔符 + 去重
SELECT class_id,
       GROUP_CONCAT(DISTINCT name ORDER BY age DESC SEPARATOR '、') AS names,
       COUNT(DISTINCT name) AS cnt
FROM student
GROUP BY class_id;

-- 调整拼接长度上限
SET SESSION group_concat_max_len = 10240;
```

## 三、命令执行顺序
1. FROM 读取数据。
2. GROUP BY 按班级分组。
3. GROUP_CONCAT 在组内：DISTINCT 去重 → ORDER BY 排序 → SEPARATOR 分隔拼成字符串。
4. 输出拼接结果与计数。

## 四、最后得到的结果（示意）
```
+----------+---------------------+-----+
| class_id | names               | cnt |
+----------+---------------------+-----+
|        1 | 赵六、张三、钱七     |   3 |
+----------+---------------------+-----+
```
按年龄降序拼接。

## 五、替代的 SQL 语句
MySQL 8.0 可用 JSON_ARRAYAGG 返回数组（见 000084）：
```sql
SELECT class_id, JSON_ARRAYAGG(name) FROM student GROUP BY class_id;
```

## 六、MyBatis-Plus XML 书写
Mapper 接口：
```java
List<ClassNamesVO> selectNames();
```
XML：
```xml
<select id="selectNames" resultType="com.example.vo.ClassNamesVO">
  SELECT class_id,
         GROUP_CONCAT(DISTINCT name ORDER BY age DESC SEPARATOR '、') AS names
  FROM student GROUP BY class_id
</select>
```
