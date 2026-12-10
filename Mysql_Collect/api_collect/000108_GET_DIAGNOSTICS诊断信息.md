# 000108 GET DIAGNOSTICS 诊断信息（8.0）

## 一、语法格式
```sql
-- 获取上一条语句的诊断信息
GET [CURRENT] DIAGNOSTICS
  @row_count = ROW_COUNT,
  @num_errors = NUMBER,
  @condition = CONDITION_NUMBER;

-- 获取具体条件
GET DIAGNOSTICS CONDITION 1
  @errno = MYSQL_ERRNO,
  @msg   = MESSAGE_TEXT;

-- 诊断区域栈
GET STACKED DIAGNOSTICS ...;
```

## 二、核心要点
| 项 | 说明 |
|---|---|
| ROW_COUNT | 上条语句影响的行数 |
| NUMBER | 诊断区域中的条件数量 |
| MYSQL_ERRNO | MySQL 错误码 |
| MESSAGE_TEXT | 错误消息文本 |
| STACKED | 在异常处理程序中访问进入 handler 前的诊断区 |
| 版本 | MySQL 8.0 |

## 三、详细讲解
GET DIAGNOSTICS 让存储过程能读取上一条语句的执行结果信息（影响行数、警告、错误码）。配合 DECLARE HANDLER 可实现精细化的错误处理与日志。它取代了旧版只能通过 mysql_errno() 获取有限信息的不足。

## 四、代码示例
```sql
DELIMITER //
CREATE PROCEDURE p_update()
BEGIN
  DECLARE EXIT HANDLER FOR SQLEXCEPTION
  BEGIN
    GET DIAGNOSTICS CONDITION 1
      @errno = MYSQL_ERRNO, @msg = MESSAGE_TEXT;
    SELECT @errno AS err_code, @msg AS err_msg;
    ROLLBACK;
  END;
  START TRANSACTION;
  UPDATE account SET bal=bal-100 WHERE id=1;
  GET DIAGNOSTICS @affected = ROW_COUNT;
  IF @affected = 0 THEN SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT='无此账户'; END IF;
  COMMIT;
END//
DELIMITER ;
```

## 五、易错点
- 诊断信息会被下一条语句覆盖，需及时读取。
- STACKED 只在 handler 内部有意义。
- 需 8.0 版本，5.7 不支持。

## 六、进阶
结合 SIGNAL（见 000109 前序/存储过程篇）构造业务异常。
