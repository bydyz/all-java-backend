# 000114 utf8mb4 字符集与 emoji 支持

## 一、语法格式
```sql
-- 查看字符集
SHOW VARIABLES LIKE 'character%';
SHOW CHARSET LIKE 'utf8%';

-- 建库/表指定
CREATE DATABASE db DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_0900_ai_ci;
CREATE TABLE t (name VARCHAR(50)) CHARSET=utf8mb4;

-- 连接字符集
SET NAMES utf8mb4;
-- JDBC URL
-- jdbc:mysql://host/db?useUnicode=true&characterEncoding=utf8
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| utf8 | MySQL 的 utf8 是 utf8mb3，最多 3 字节，不支持 emoji |
| utf8mb4 | 真正的 UTF-8，最多 4 字节，支持 emoji 与生僻字 |
| utf8mb4_0900_ai_ci | 8.0 默认排序规则，Unicode 9.0 |
| 连接 | 客户端、连接、结果字符集要一致，否则乱码 |

## 三、详细讲解
MySQL 的 `utf8` 其实是 utf8mb3，无法存储 4 字节字符（emoji、部分生僻字）。现在应统一用 utf8mb4。字符集问题常出现在"连接字符集"与"表字符集"不一致时——插入时乱码或报错 "Incorrect string value"。确保库、表、列、连接四处字符集统一。

## 四、代码示例
```sql
-- 存储 emoji
CREATE TABLE t (id INT PRIMARY KEY, content VARCHAR(100) CHARSET utf8mb4);
SET NAMES utf8mb4;
INSERT INTO t VALUES (1, '你好😀');  -- 成功
SELECT * FROM t;
```

## 五、易错点
- 用 utf8（utf8mb3）存 emoji 会报 Incorrect string value。
- VARCHAR 索引长度在 utf8mb4 下按 4 字节算，注意索引长度限制。
- 改表字符集会重建表，大表需评估。

## 六、进阶
8.0 默认字符集已是 utf8mb4，5.7 需手动设置。迁移老库注意排序规则差异。
