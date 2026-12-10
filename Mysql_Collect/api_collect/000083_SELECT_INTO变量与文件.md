# 000083 SELECT ... INTO 变量与导出文件

## 一、语法格式
```sql
-- 存入用户变量（单行）
SELECT col INTO @var FROM t WHERE ... LIMIT 1;

-- 存入存储过程局部变量
SELECT COUNT(*) INTO total FROM t;

-- 导出到服务端文件（需 FILE 权限、secure_file_priv）
SELECT * FROM t INTO OUTFILE '/tmp/out.csv'
  FIELDS TERMINATED BY ',' OPTIONALLY ENCLOSED BY '"'
  LINES TERMINATED BY '\n';

-- 导出为单值/一行
SELECT col INTO DUMPFILE '/tmp/one.bin' FROM t LIMIT 1;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| INTO 变量 | 查询必须返回单行，多行列数需匹配变量数 |
| INTO OUTFILE | 写到**数据库服务器**本地，非客户端 |
| secure_file_priv | 限制可导出目录，为空表示不限制，NULL 表示禁止 |
| 覆盖保护 | OUTFILE 目标文件不能已存在 |

## 三、详细讲解
SELECT INTO 变量常用于存储过程中把查询结果赋值给变量继续处理。INTO OUTFILE 用于服务端批量导出，性能高，但受 FILE 权限和 secure_file_priv 限制，且文件写在服务器上。安全起见多数生产环境禁用，改用 mysqldump 或客户端导出。

## 四、代码示例
```sql
-- 存储过程中取学生总数
DELIMITER //
CREATE PROCEDURE p_count(OUT cnt INT)
BEGIN
  SELECT COUNT(*) INTO cnt FROM student;
END//
DELIMITER ;
CALL p_count(@c);
SELECT @c;
```
执行结果：@c 为 student 表行数。

## 五、易错点
- INTO 变量查询返回多行会报错（除非用 LIMIT 1 或聚合）。
- INTO OUTFILE 文件已存在会失败，且无法覆盖。
- 路径是服务器路径，权限/目录问题常见。

## 六、进阶
导入用 `LOAD DATA INFILE`（见 000039），与 INTO OUTFILE 配套。
