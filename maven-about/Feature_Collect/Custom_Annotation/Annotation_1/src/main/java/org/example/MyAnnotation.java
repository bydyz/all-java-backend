package org.example;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 最简单的自定义注解：只声明一个 value 属性。
 *
 * 注解本质上是一种特殊的接口（编译后同样是 .class 文件），
 * 它本身不写业务逻辑，只是给程序元素（类、方法、字段等）打一个“标记”，
 * 具体要拿这个标记做什么，由读取它的代码（比如反射）来决定。
 */
// @Target 限定这个注解可以标注在什么位置。
// 这里只允许标注在方法上；如果标到类或字段上，编译期就会直接报错。
// 常见的其他取值：TYPE(类/接口)、FIELD(字段)、PARAMETER(参数)、CONSTRUCTOR(构造方法)。
@Target(ElementType.METHOD)
// @Retention 决定注解的生命周期（保留到哪个阶段）。
// RUNTIME：保留到程序运行期，并写进 class 文件，所以运行时能通过反射读取到它。
// SOURCE：只在源码里有效，编译后丢弃；CLASS：保留在 class 文件里但运行时读不到。
// 如果这里不是 RUNTIME，AnnotationDemo 中的 getAnnotation(...) 就取不到这个注解。
@Retention(RetentionPolicy.RUNTIME)
public @interface MyAnnotation {

    /**
     * 注解的属性，写法类似接口中的方法声明，但不需要也不能写实现。
     *
     * 属性名叫 value 有特殊待遇：使用时如果只给 value 赋值，
     * 可以简写成 @MyAnnotation("xxx"), 不必写 @MyAnnotation(value = "xxx")。
     * default "hello" 表示默认值：只写 @MyAnnotation 而不传参时，value 就是 "hello"。
     */
    String value() default "hello";
}
