package org.example;

import java.lang.reflect.Method;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 启动类：应用的入口。
 * 这里同时演示自定义注解的使用：标注一个方法，并在启动时通过反射读取它。
 * AnnotationDemo 中也有同样的演示，两者互不影响。
 */
// @SpringBootApplication 是组合注解，等价于 @Configuration + @EnableAutoConfiguration + @ComponentScan，
// 开启自动配置并扫描当前包及其子包下的组件。
@SpringBootApplication
public class Annotation_1_Run {

    /**
     * 被 @MyAnnotation 标记的方法，value 为 "hello annotation"。
     * 方法体为空即可：注解的使用不依赖方法体，重点在于方法上的标记以及 main 中的读取。
     */
    @MyAnnotation("hello annotation 222")
    public void test() {
    }

    public static void main(String[] args) throws NoSuchMethodException {
        // 启动时先用反射读取方法上的自定义注解并打印 value。
        // getMethod("test") 按名字查找 public 方法，找不到会抛 NoSuchMethodException。
        Method method = Annotation_1_Run.class.getMethod("test");
        MyAnnotation annotation = method.getAnnotation(MyAnnotation.class);
        System.out.println(annotation.value());

        // 再启动 Spring Boot 应用，并把命令行参数传给 Spring。
        SpringApplication.run(Annotation_1_Run.class, args);
    }
}
