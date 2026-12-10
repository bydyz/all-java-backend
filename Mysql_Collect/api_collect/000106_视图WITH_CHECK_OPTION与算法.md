# 000106 视图 WITH CHECK OPTION 与算法

## 一、语法格式
```sql
-- 创建视图
CREATE [OR REPLACE] VIEW v_adult AS
SELECT id, name, age FROM student WHERE age >= 18
WITH [CASCADED | LOCAL] CHECK OPTION;

-- 指定算法
CREATE VIEW v_merge ALGORITHM=MERGE AS SELECT ...;
CREATE VIEW v_tmp ALGORITHM=TEMPTABLE AS SELECT ...;

-- 查看/删除
SHOW CREATE VIEW v_adult;
DROP VIEW v_adult;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| WITH CHECK OPTION | 通过视图更新数据时，必须满足视图 WHERE 条件 |
| CASCADED | 检查本视图及所有底层视图条件（默认） |
| LOCAL | 只检查本视图条件 |
| ALGORITHM=MERGE | 视图定义与外层查询合并（通常更高效） |
| ALGORITHM=TEMPTABLE | 先物化视图为临时表 |

## 三、详细讲解
WITH CHECK OPTION 防止通过视图插入/更新出"视图看不到"的数据。例如 v_adult 只看成年人，若允许插入 age=15，插入后该行在视图中消失，造成混乱——CHECK OPTION 会拒绝这种写入。ALGORITHM 决定视图如何执行：MERGE 合并查询条件、可利用索引；TEMPTABLE 先生成临时表。

## 四、代码示例
```sql
CREATE VIEW v_adult AS
SELECT id, name, age FROM student WHERE age >= 18
WITH CASCADED CHECK OPTION;

INSERT INTO v_adult VALUES (99, '未成年', 15);  -- 报错：CHECK OPTION failed
INSERT INTO v_adult VALUES (100, '成年', 20);   -- 成功
```

## 五、易错点
- 含 GROUP BY/DISTINCT/聚合的视图通常不可更新。
- CHECK OPTION 只对通过该视图的写入生效。
- 视图依赖的表结构变更可能导致视图失效。

## 六、进阶
视图常用于权限控制（隐藏敏感列）与简化复杂查询，但过度嵌套会影响性能。
