# 000107 窗口函数 EXCLUDE 帧排除行

## 一、语法格式
```sql
OVER (
  ORDER BY ...
  ROWS BETWEEN N PRECEDING AND N FOLLOWING
  [EXCLUDE NO OTHERS | EXCLUDE CURRENT ROW | EXCLUDE GROUP | EXCLUDE TIES]
)
```

## 二、核心要点
| 取值 | 说明 |
|---|---|
| EXCLUDE NO OTHERS | 默认，不排除任何行 |
| EXCLUDE CURRENT ROW | 排除当前行 |
| EXCLUDE GROUP | 排除与当前行 ORDER BY 值相同的整组 |
| EXCLUDE TIES | 排除同值组但保留当前行 |
| 版本 | MySQL 8.0 |

## 三、详细讲解
EXCLUDE 允许在窗口帧内进一步排除特定行。典型用途是"计算其他人的平均值"——用 EXCLUDE CURRENT ROW 把当前行排除，或用 EXCLUDE GROUP 排除整个同值分组。这在留一法（leave-one-out）分析、对比当前与整体时非常实用。

## 四、代码示例
```sql
SELECT name, score,
  AVG(score) OVER (ORDER BY id ROWS BETWEEN UNBOUNDED PRECEDING
                   AND UNBOUNDED FOLLOWING EXCLUDE CURRENT ROW) AS avg_others
FROM score WHERE course_id=1;
```
结果：每行的 avg_others 是"除自己外所有人的平均分"。

## 五、易错点
- EXCLUDE 必须在帧定义（ROWS/RANGE BETWEEN）之后。
- 无 ORDER BY 时帧为整体，EXCLUDE CURRENT ROW 仍生效。
- 结果行数不变，只是参与计算的行被排除。

## 六、进阶
EXCLUDE GROUP + RANGE 可排除并列值组，做组内对比分析。
