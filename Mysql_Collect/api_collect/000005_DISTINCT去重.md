# 000005 DISTINCT 去重

## 一、语法格式

```sql
SELECT DISTINCT 列名1, 列名2, ...
FROM 表名;
```

## 二、核心要点

- `DISTINCT` 用于返回**唯一不同**的值，消除结果集中的重复行。
- 作用于**其后所有列的组合**，而不是单列：`DISTINCT a, b` 判断的是 `(a,b)` 整体是否重复。
- DISTINCT 通常借助临时表或排序实现，大数据量时有性能开销。
- `SELECT DISTINCT *` 等价于按整行去重。

## 三、参数说明

| 参数 | 说明 |
|------|------|
| `DISTINCT` | 放在 SELECT 关键字之后、第一个列之前 |
| 多列 | 对所有列的组合去重 |
| 与 COUNT | `COUNT(DISTINCT col)` 统计不重复值个数 |

## 四、代码示例

```sql
-- 查询所有不重复的班级
SELECT DISTINCT class_id FROM student;

-- 多列组合去重（班级+性别的组合）
SELECT DISTINCT class_id, gender FROM student;

-- 统计不同班级数量
SELECT COUNT(DISTINCT class_id) AS class_count FROM student;

-- DISTINCT 与 ORDER BY 配合
SELECT DISTINCT class_id FROM student ORDER BY class_id DESC;
```

## 五、执行结果

```text
+----------+
| class_id |
+----------+
|        1 |
|        2 |
|        3 |
+----------+
```

## 六、易错点与进阶

1. **易错**：`SELECT name, DISTINCT age` 是错误的，DISTINCT 必须紧跟 SELECT。
2. **易错**：认为 `DISTINCT a, b` 是对 a 和 b 分别去重——实际是对组合去重。
3. **进阶**：`DISTINCT` 可用 `GROUP BY` 替代，某些场景 GROUP BY 性能更好且语义更清晰。
4. **进阶**：`COUNT(DISTINCT col)` 在大表上开销较大，可考虑用近似去重（如 Bitmap）方案。
