# 000059 类型转换 CAST 与 CONVERT

## 一、语法格式

```sql
CAST(表达式 AS 类型)
CONVERT(表达式, 类型)
CONVERT(表达式 USING 字符集)   -- 转字符集

-- 类型：BINARY / CHAR / DATE / DATETIME / TIME / SIGNED / UNSIGNED / DECIMAL / FLOAT
```

## 二、核心要点

- `CAST` 和 `CONVERT(expr, type)` 功能相同，用于显式类型转换。
- `CONVERT(expr USING charset)` 用于**字符集转换**。
- 隐式转换（如字符串与数字比较）可能导致**索引失效**或意外结果，应尽量显式。
- 简写：`+0` 转数字、`CONCAT('', x)` 转字符串。

## 三、参数说明

| 目标类型 | 说明 |
|----------|------|
| `CHAR` | 字符串 |
| `SIGNED` / `UNSIGNED` | 有/无符号整数 |
| `DECIMAL(m,d)` | 精确小数 |
| `DATE` / `DATETIME` | 日期类型 |
| `BINARY` | 二进制，区分大小写 |

## 四、代码示例

```sql
-- 字符串转数字
SELECT CAST('123' AS SIGNED) + 1 AS result;       -- 124
SELECT CONVERT('45.6', DECIMAL(10,2)) AS num;     -- 45.60

-- 数字转字符串
SELECT CAST(100 AS CHAR) AS str;

-- 字符串转日期
SELECT CAST('2026-12-10' AS DATE) AS d;
SELECT STR_TO_DATE('2026/12/10', '%Y/%m/%d') AS d2;

-- 日期格式化为字符串
SELECT DATE_FORMAT(NOW(), '%Y-%m-%d') AS s;

-- 字符集转换
SELECT CONVERT('中文' USING gbk) AS gbk_str;

-- 避免隐式转换导致索引失效
SELECT * FROM student WHERE phone = CAST(13800000001 AS CHAR);
```

## 五、执行结果

```text
+--------+
| result |
+--------+
|    124 |
+--------+
```

## 六、易错点与进阶

1. **易错**：字符串列与数字比较（`WHERE phone = 138...`）会隐式转换，导致索引失效。
2. **易错**：`CAST('abc' AS SIGNED)` 返回 0 并可能产生警告。
3. **进阶**：`STR_TO_DATE` 与 `DATE_FORMAT` 分别用于字符串→日期、日期→字符串。
4. **进阶**：`BINARY` 转换可实现区分大小写的比较。
