package com.example.demo;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义注解：字段元信息注解（模仿 ORM 框架中 @Column 的作用）。
 *
 * <p>它用来给 Java 字段附加“映射到数据库列”的描述信息，例如列名、是否允许为空、
 * 最大长度、备注说明。注解本身不执行任何逻辑，只负责“携带数据”；
 * 真正读取并利用这些信息的是 {@link Annotation_2_Demo} 中的反射代码。</p>
 *
 * <p>与 Annotation_1 的 MyAnnotation 相比，本注解有四点不同：
 * ① 标注目标从“方法”换成了“字段”；
 * ② 属性从 1 个增加到 4 个，且覆盖 String / boolean / int 三种类型；
 * ③ 只有 name() 必填，其余属性都带默认值；
 * ④ 多了一个元注解 @Documented。</p>
 *
 * @author demo
 * @since 1.0
 */
// @Documented：把这个注解写进 Javadoc 文档（生成 API 文档时能看到它）。
// 它是一个“标记型元注解”，不影响运行时行为；不写也能正常使用。
@Documented
// @Target 限定本注解能标在哪些程序元素上。
// ElementType.FIELD 表示只能标在字段（成员变量）上；标到类/方法/参数上都会编译报错。
// 若想同时支持多个位置，可写成数组，例如：
// @Target({ElementType.FIELD, ElementType.METHOD})
@Target(ElementType.FIELD)
// @Retention 决定注解的生命周期。
// RUNTIME 表示注解会保留到运行期并写进 class 文件，因此运行时才能通过
// Field.getAnnotation(ColumnInfo.class) 反射读取到；若改成 SOURCE/CLASS，读取结果会是 null。
@Retention(RetentionPolicy.RUNTIME)
public @interface ColumnInfo {

    /**
     * 数据库列名（必填属性）。
     *
     * <p>这里没有写 default，所以使用时必须显式赋值，例如 @ColumnInfo(name = "user_name")；
     * 漏写会直接编译报错，这也是“必填属性”的实现方式。</p>
     *
     * <p>属性名叫 name，不是 value，因此不能简写成 @ColumnInfo("user_name")，
     * 必须写成 name = "..." 的形式（只有叫 value 的属性才支持简写）。</p>
     *
     * @return 列名
     */
    String name();

    /**
     * 该列是否允许存 NULL 值。
     *
     * <p>default true 表示默认值是 true：使用时不写这个属性，就等价于写了 nullable = true。
     * 需要非空约束时才显式写 nullable = false。</p>
     *
     * @return 是否允许为 null
     */
    boolean nullable() default true;

    /**
     * 字段最大长度（常用于 VARCHAR 类型）。
     *
     * <p>同样带默认值 255，不写时取 255；这是注解属性支持基本类型（int）的示例。</p>
     *
     * @return 最大长度
     */
    int length() default 255;

    /**
     * 字段说明/备注。
     *
     * <p>默认空字符串。注意：注解属性的默认值必须是“编译期常量”，
     * 所以这里只能写 "" 字面量，不能写 new String()、变量等非常量表达式。</p>
     *
     * @return 备注说明
     */
    String comment() default "";
}
