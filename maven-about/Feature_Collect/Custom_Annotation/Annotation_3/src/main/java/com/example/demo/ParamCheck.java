package com.example.demo;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义注解：方法参数校验注解（模仿 Spring Validation 中 @NotNull / @Size 的思路）。
 *
 * <p>它用来给方法参数附加“校验规则”，例如是否必填、最小长度、校验失败提示。
 * 与前两个模块不同，本注解标注的目标是 **参数（PARAMETER）**：
 * Annotation_1 标在方法上，Annotation_2 标在字段上，本模块标在参数上。
 * 读取时用 java.lang.reflect.Parameter 对象。</p>
 *
 * <p>注解本身不含任何校验逻辑，只负责“携带规则”；
 * 真正执行校验的是 {@link Annotation_3_Demo} 中的 checkParams 方法。</p>
 *
 * @author demo
 * @since 1.0
 */
// @Documented：让这个注解出现在 Javadoc 中，纯文档用途，不影响运行。
@Documented
// @Target(ElementType.PARAMETER)：只允许标注在方法参数上；
// 标到方法、类、字段上都会编译报错。
// 想同时支持多种位置可写成数组：@Target({PARAMETER, FIELD})。
@Target(ElementType.PARAMETER)
// @Retention(RetentionPolicy.RUNTIME)：保留到运行期并写进 class 文件，
// 这样运行时才能通过 Parameter.getAnnotation(ParamCheck.class) 读到它。
// 若改成 SOURCE/CLASS，反射读取的结果会是 null。
@Retention(RetentionPolicy.RUNTIME)
public @interface ParamCheck {

    /**
     * 参数的显示名称（用于校验失败时提示）。
     *
     * <p>带默认值 ""：不写时表示“使用反射拿到的真实参数名”。
     * 注意：要拿到真实参数名（而非 arg0/arg1），编译时必须加 -parameters，
     * 本模块已在 pom.xml 的 maven-compiler-plugin 中配置。</p>
     *
     * @return 参数显示名，空字符串表示用反射获取
     */
    String name() default "";

    /**
     * 是否必填。
     *
     * <p>默认 true：不写这个属性就表示参数必填。
     * 可选参数要显式写 required = false。</p>
     *
     * @return 是否必填
     */
    boolean required() default true;

    /**
     * 字符串参数的最小长度。
     *
     * <p>默认 0 表示不校验长度；大于 0 时，参数值长度小于它就是校验失败。
     * 这是注解属性支持基本类型 int 的示例。</p>
     *
     * @return 最小长度，0 表示不校验
     */
    int minLength() default 0;

    /**
     * 校验失败时的提示信息。
     *
     * <p>默认是一句通用提示；业务上可写成「用户名不能为空」这类具体信息。
     * 注解属性默认值必须是编译期常量，所以这里只能写字面量。</p>
     *
     * @return 校验失败提示
     */
    String message() default "参数校验失败";
}
