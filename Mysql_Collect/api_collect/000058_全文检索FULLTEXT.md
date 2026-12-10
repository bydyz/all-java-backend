# 000058 全文检索 FULLTEXT

## 一、语法格式

```sql
-- 创建全文索引
CREATE FULLTEXT INDEX 索引名 ON 表名(列);
-- 或建表时
FULLTEXT KEY 索引名 (列)

-- 查询
SELECT 列 FROM 表名
WHERE MATCH(列) AGAINST('关键词' [搜索模式]);
```

## 二、核心要点

- 全文索引用于对**大段文本**做关键词检索，比 `LIKE '%xx%'` 快得多。
- InnoDB 支持全文索引，字段类型需为 CHAR/VARCHAR/TEXT。
- 搜索模式：
  - `IN NATURAL LANGUAGE MODE`（默认）：自然语言搜索
  - `IN BOOLEAN MODE`：布尔搜索，支持 `+`（必须包含）、`-`（排除）、`*`（通配符）
- 有最小词长限制（`innodb_ft_min_token_size`，默认 3），短词不索引。
- 中文分词需要 ngram 解析器（MySQL 5.7+ 支持）。

## 三、参数说明

| 模式 | 说明 |
|------|------|
| `NATURAL LANGUAGE` | 默认，按相关性排序 |
| `BOOLEAN MODE` | 布尔操作符 |
| `+` | 必须包含 |
| `-` | 必须不含 |
| `*` | 前缀通配 |

## 四、代码示例

```sql
-- 建表带全文索引
CREATE TABLE article (
  id INT PRIMARY KEY,
  title VARCHAR(200),
  content TEXT,
  FULLTEXT KEY ft_content (title, content)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO article VALUES
  (1, 'MySQL教程', '学习MySQL数据库查询优化'),
  (2, 'Java编程', 'Java编程思想与实践');

-- 自然语言搜索
SELECT id, title FROM article
WHERE MATCH(title, content) AGAINST('MySQL');

-- 布尔搜索：必须含MySQL，不能含Java
SELECT id, title FROM article
WHERE MATCH(title, content) AGAINST('+MySQL -Java' IN BOOLEAN MODE);

-- 中文全文索引（ngram，建表时指定 WITH PARSER ngram）
-- FULLTEXT KEY ft (content) WITH PARSER ngram
```

## 五、执行结果

```text
+----+----------+
| id | title    |
+----+----------+
|  1 | MySQL教程 |
+----+----------+
```

## 六、易错点与进阶

1. **易错**：默认最小词长 3，搜索 2 字词（如"数据"）可能无结果。
2. **易错**：中文默认按空格分词，需 `WITH PARSER ngram` 才能按词组切分。
3. **进阶**：全文检索有停用词表，常见词被忽略。
4. **进阶**：相关性可用 `MATCH...AGAINST` 作为 SELECT 列查看得分。
