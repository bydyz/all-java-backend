# 000100 COLLATE 显式排序规则

## 一、语法格式
```sql
-- 查询时指定排序规则
SELECT * FROM t ORDER BY name COLLATE utf8mb4_general_ci;
SELECT * FROM t WHERE name = 'abc' COLLATE utf8mb4_bin;

-- 建表/列指定
CREATE TABLE t (
  name VARCHAR(50) COLLATE utf8mb4_unicode_ci
) DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 查看可用排序规则
SHOW COLLATION LIKE 'utf8mb4%';
```

## 二、核心要点
| 后缀 | 含义 |
|---|---|
| _ci | case-insensitive，大小写不敏感 |
| _cs | case-sensitive，大小写敏感 |
| _bin | 按二进制比较，区分大小写和重音 |
| unicode_ci vs general_ci | unicode 更准确（多语言），general 更快 |

## 三、详细讲解
COLLATE 决定字符串比较与排序的规则。默认大小写不敏感（_ci），所以 `WHERE name='ABC'` 能匹配 'abc'。需要区分大小写时用 _bin 或 _cs 排序规则。注意比较规则影响唯一索引判重：ci 下 'abc' 和 'ABC' 视为重复。

## 四、代码示例
```sql
-- 默认 ci：大小写不敏感
SELECT 'abc' = 'ABC';  -- 1

-- 强制二进制：区分大小写
SELECT 'abc' = 'ABC' COLLATE utf8mb4_bin;  -- 0

-- 中文按拼音排序（gbk 环境下）
SELECT name FROM student ORDER BY name COLLATE gbk_chinese_ci;
```

## 五、易错点
- 不同 COLLATE 的列 JOIN / 比较会报 "Illegal mix of collations"。
- 改排序规则可能改变唯一约束的判重结果，需谨慎。
- utf8mb4_0900_ai_ci 是 8.0 默认，与 5.7 的 unicode_ci 行为不同。

## 六、进阶
多语言系统建议统一用 utf8mb4 + utf8mb4_0900_ai_ci（8.0）或 unicode_ci（5.7）。
