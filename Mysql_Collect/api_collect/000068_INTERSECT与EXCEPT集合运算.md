# 000068 INTERSECT / EXCEPT 集合运算

## 一、语法格式
```sql
SELECT ... FROM ...
INTERSECT [ALL|DISTINCT]
SELECT ... FROM ...;

SELECT ... FROM ...
EXCEPT [ALL|DISTINCT]
SELECT ... FROM ...;
```
> MySQL 8.0.31 起支持 INTERSECT / EXCEPT；老版本需用 INNER JOIN / NOT EXISTS 模拟。

## 二、核心要点
| 运算 | 含义 | 老版本替代 |
|---|---|---|
| INTERSECT | 两个结果集的交集（都出现的行） | INNER JOIN 或 IN |
| EXCEPT | 存在于第一个、不存在于第二个（差集） | NOT EXISTS / LEFT JOIN ... IS NULL |
| DISTINCT | 默认去重 | - |
| ALL | 保留重复 | - |

## 三、详细讲解
INTERSECT 返回同时出现在两个 SELECT 结果中的行；EXCEPT 返回第一个有、第二个没有的行。两者默认 DISTINCT 去重，加 ALL 保留重复。要求两个 SELECT 列数与类型兼容。

## 四、代码示例
```sql
-- 既是学生又是助教的 id（交集）
SELECT id FROM student
INTERSECT
SELECT id FROM assistant;

-- 选了数学但没选英语的学生（差集）
SELECT student_id FROM score WHERE course_id=1
EXCEPT
SELECT student_id FROM score WHERE course_id=2;
```
执行结果（示意）：
```
交集: id = {2,5}
差集: student_id = {1,3,4}
```

## 五、易错点
- 列数必须一致，否则报错。
- 多运算混合时 INTERSECT 优先级高于 EXCEPT / UNION，建议加括号明确。
- 老版本 MySQL 不支持，注意版本兼容。

## 六、等价老版本写法
```sql
-- INTERSECT 模拟
SELECT DISTINCT s.id FROM student s INNER JOIN assistant a ON s.id=a.id;
-- EXCEPT 模拟
SELECT DISTINCT s.student_id FROM score s
WHERE s.course_id=1 AND NOT EXISTS (
  SELECT 1 FROM score x WHERE x.student_id=s.student_id AND x.course_id=2);
```
