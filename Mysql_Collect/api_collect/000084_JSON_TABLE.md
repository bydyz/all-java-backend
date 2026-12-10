# 000084 JSON_TABLE（8.0）

## 一、语法格式
```sql
SELECT jt.*
FROM 表 t,
JSON_TABLE(
  t.json_col, '$.路径[*]'
  COLUMNS (
    列1 类型 PATH '$.字段1',
    列2 类型 PATH '$.字段2' DEFAULT '...' ON EMPTY,
    NESTED PATH '$.子数组[*]' COLUMNS (...)
  )
) AS jt;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| 作用 | 把 JSON 文档转成关系型行列表 |
| COLUMNS | 定义抽取的列及 PATH |
| NESTED PATH | 处理嵌套数组，展开为多行 |
| ON EMPTY / ON ERROR | 缺失或错误时的默认值 |
| 版本 | MySQL 8.0.4+ |

## 三、详细讲解
JSON_TABLE 是把半结构化 JSON "拉平"成表的强大工具。给定 JSON 数组路径，它为每个元素生成一行，COLUMNS 定义每列从哪个 JSON 字段取值。适合把存 JSON 的业务字段（如订单明细、配置项）转成可 JOIN、可聚合的关系数据。

## 四、代码示例
```sql
SET @j = '[{"name":"张三","age":20},{"name":"李四","age":22}]';
SELECT jt.name, jt.age
FROM JSON_TABLE(@j, '$[*]' COLUMNS (
  name VARCHAR(20) PATH '$.name',
  age  INT          PATH '$.age'
)) AS jt;
```
执行结果：
```
+------+------+
| name | age  |
+------+------+
| 张三 |   20 |
| 李四 |   22 |
+------+------+
```

## 五、易错点
- PATH 写错返回 NULL，需仔细核对 JSON 结构。
- 类型不匹配会导致转换失败或 NULL。
- 大 JSON 展开行数多，注意性能。

## 六、进阶
实战见实例篇 000078（JSON 数组统计）。
