package com.example.demo;

import java.lang.reflect.Field;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 启动类：Annotation_2 模块的应用入口。
 *
 * <p>与 Annotation_1 的 Annotation_1_Run 思路一致：启动类既是程序入口，
 * 也顺带演示自定义注解的使用。区别是本模块的 ColumnInfo 是“字段级”注解，
 * 所以这里标注的是字段，读取时用的是 Field 对象，而不是 Method。</p>
 *
 * <p>执行流程：main 方法先用反射读取本类字段上的 @ColumnInfo 并打印，
 * 然后再调用 SpringApplication.run(...) 启动 Spring Boot 应用。</p>
 */
// @SpringBootApplication 是组合注解，等价于 @Configuration + @EnableAutoConfiguration + @ComponentScan：
// 开启自动配置，并扫描当前包（com.example.demo）及其子包下的 Spring 组件。
@SpringBootApplication
public class Annotation_2_Run {

    /**
     * 被 @ColumnInfo 标注的字段：模拟“应用名称”这一列的配置信息。
     *
     * <p>字段上标注的四个属性覆盖了三种情况：
     * name 必填；nullable / length / comment 显式赋值。
     * 字段本身不需要业务方法，重点在于字段上的“标记”以及 main 中的读取。</p>
     */
    @ColumnInfo(name = "app_name", nullable = false, length = 50, comment = "应用名称")
    private String appName;

    /**
     * 程序入口。
     *
     * @param args 命令行参数，原样传给 Spring Boot
     * @throws NoSuchFieldException 找不到名为 appName 的字段时抛出
     */
    public static void main(String[] args) throws NoSuchFieldException {

        // ① 拿字段的元数据对象 Field。
        // getDeclaredField("appName") 按名字查找“本类声明的”字段，包括 private；
        // 若想连父类字段一起找，需要沿 clazz.getSuperclass() 逐级查找。
        // 找不到会抛 NoSuchFieldException，所以 main 上声明了 throws。
        Field field = Annotation_2_Run.class.getDeclaredField("appName");

        // ② 从 Field 上取出 ColumnInfo 注解实例。
        // 只有 @Retention(RetentionPolicy.RUNTIME) 的注解才能在运行时取到；
        // 字段上没标注时会返回 null，直接调用属性会抛 NullPointerException。
        ColumnInfo columnInfo = field.getAnnotation(ColumnInfo.class);

        // ③ 像调用接口方法一样读取注解属性，把配置项打印出来。
        // 这一步与 Annotation_2_Demo 中的读取逻辑完全一致，只是标注目标换成了启动类的字段。
        System.out.println("【启动类读取到的注解】"
                + "列名=" + columnInfo.name()
                + "，允许为空=" + columnInfo.nullable()
                + "，长度=" + columnInfo.length()
                + "，说明=" + columnInfo.comment());

        // ④ 再启动 Spring Boot 应用，并把命令行参数交给 Spring 处理。
        // 这一步放在读注解之后：即使 Spring 启动失败，上面的注解读取结果也已经打印出来。
        SpringApplication.run(Annotation_2_Run.class, args);
    }
}
