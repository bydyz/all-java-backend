# 000071 生成列 GENERATED ALWAYS AS

## 一、语法格式
```sql
CREATE TABLE t (
  a INT,
  b INT,
  c INT GENERATED ALWAYS AS (a + b) [VIRTUAL | STORED]
);
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| VIRTUAL | 默认值，不占存储，读取时计算 |
| STORED | 实际存储，占空间但可建索引 |
| 表达式 | 只能引用同表列，需确定性函数 |
| 不可直接写值 | INSERT 时不能给生成列赋值（写 DEFAULT） |

## 三、详细讲解
生成列是由表达式自动计算出来的列。VIRTUAL 列不落盘、查询时计算，节省空间；STORED 列落盘、可建索引，适合频繁按计算结果过滤。常用于把 JSON 字段、金额计算、拼接结果"物化"成可索引列。

## 四、代码示例
```sql
CREATE TABLE order_item (
  id INT PRIMARY KEY,
  price DECIMAL(10,2),
  qty INT,
  amount DECIMAL(10,2) GENERATED ALWAYS AS (price * qty) STORED,
  total_with_tax DECIMAL(10,2) GENERATED ALWAYS AS (price * qty * 1.06) VIRTUAL,
  INDEX idx_amount (amount)
);

INSERT INTO order_item(id,price,qty) VALUES (1, 10.00, 3);
SELECT amount, total_with_tax FROM order_item WHERE id=1;
```
执行结果：
```
+--------+-----------------+
| amount | total_with_tax  |
+--------+-----------------+
|  30.00 |           31.80 |
+--------+-----------------+
```

## 五、易错点
- 表达式不能用非确定性函数（如 NOW()、RAND()）。
- STORED 列在建表后修改表达式会重建表。
- 生成列不能作为外键（部分版本有限制）。

## 六、进阶
MySQL 8.0.13+ 支持在生成列上建二级索引，实现"表达式索引"效果。
