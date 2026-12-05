package com.example.demo;

import java.lang.reflect.Field;

/**
 * Annotation_2 模块的运行示例：演示“给字段加注解 → 用反射读取注解”的完整流程。
 *
 * <p>本类是普通 Java 程序（不需要启动 Spring），直接运行 main 方法即可看到结果。
 * 核心结论：注解本身只是数据标记，不会自己生效；必须有读取代码，它才有意义。</p>
 */
public class Annotation_2_Demo {

    /**
     * 一个普通的 POJO，用 @ColumnInfo 给字段贴上“列映射”标签。
     * 这里故意设计了三种情况：全写属性、只写部分属性（用默认值）、完全不写注解。
     */
    static class User {

        /** 必填属性 name + 显式指定 nullable=false，comment 用默认值。 */
        @ColumnInfo(name = "id", nullable = false, comment = "主键ID")
        private Long id;

        /** 指定 name / length / comment，nullable 省略（取默认值 true）。 */
        @ColumnInfo(name = "user_name", length = 64, comment = "用户名")
        private String username;

        /** 只写必填的 name，其余三个属性全部取默认值。 */
        @ColumnInfo(name = "email")
        private String email;

        /** 故意不加注解的字段：用于演示“没有注解时反射返回 null”的情况。 */
        private String transientToken;
    }

    /**
     * 程序入口：遍历 User 的所有字段，把每个字段上的 @ColumnInfo 信息打印出来。
     *
     * <p>整体思路（反射读取注解的固定套路）：
     * ① 拿到 Class 元数据对象；
     * ② 从 Class 上取字段/方法等元素；
     * ③ 调用 getAnnotation(Xxx.class) 取注解；
     * ④ 判空后调用注解属性取值。</p>
     *
     * @param args 命令行参数（本例未使用）
     */
    public static void main(String[] args) {

        // ① 拿到运行期的类元数据对象。注意 columnInfo 的 @Retention 必须是 RUNTIME，
        //    否则下面无论怎么取都拿不到注解。
        Class<User> clazz = User.class;

        System.out.println("===== 开始扫描 " + clazz.getSimpleName() + " 的字段注解 =====");

        // ② getDeclaredFields() 能拿到本类声明的所有字段（包括 private），
        //    但不包括父类字段；若只想取 public 字段可用 getFields()。
        for (Field field : clazz.getDeclaredFields()) {

            // ③ 先判断字段上是否存在该注解，避免下面直接调用属性时抛 NullPointerException。
            //    没有注解时 isAnnotationPresent 返回 false。
            if (!field.isAnnotationPresent(ColumnInfo.class)) {
                System.out.println("[跳过] 字段 " + field.getName() + " 上没有 @ColumnInfo");
                continue;
            }

            // ④ 取出注解实例。它相当于一个“配置对象”，可以像调用接口方法一样读属性。
            ColumnInfo columnInfo = field.getAnnotation(ColumnInfo.class);

            // ⑤ 逐项读取属性并打印。这里输出的内容就来自注解里写的值或 default 默认值。
            System.out.printf(
                    "[命中] Java字段名=%-14s 列名=%-10s 允许为空=%-5s 长度=%-4d 说明=%s%n",
                    field.getName(),
                    columnInfo.name(),
                    columnInfo.nullable(),
                    columnInfo.length(),
                    columnInfo.comment());
        }

        System.out.println("===== 扫描结束 =====");
    }
}
