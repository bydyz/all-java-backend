package org.example;

import java.lang.reflect.Method;

/**
 * 自定义注解的使用示例：先标注方法，再在运行时通过反射把注解读出来。
 * 单独放在这个类里，不影响 Spring Boot 启动类 Annotation_1_Run。
 */
public class AnnotationDemo {

    /**
     * 被注解标记的方法。
     * 这里使用了 value 属性的简写形式 @MyAnnotation("hello annotation")，
     * 等价的完整写法是 @MyAnnotation(value = "hello annotation")。
     * 方法体留空即可：注解的效果不依赖方法体，重点在于方法上的标记以及后面的读取。
     */
    @MyAnnotation("hello annotation 111")
    public void test() {
    }

    /**
     * 程序入口：演示如何在运行时读取方法上的注解信息。
     */
    public static void main(String[] args) throws NoSuchMethodException {
        // 第一步：拿到方法的元数据对象 Method。
        // AnnotationDemo.class 是这个类的字节码对象，getMethod("test") 按名字查找 public 方法。
        // 如果找不到名为 test 的方法会抛 NoSuchMethodException，所以 main 上声明了 throws。
        Method method = AnnotationDemo.class.getMethod("test");

        // 第二步：从 Method 上取出 MyAnnotation 类型的注解。
        // 只有注解被 @Retention(RetentionPolicy.RUNTIME) 修饰时，这里才可能取到；
        // 如果方法上没有标注这个注解，getAnnotation 返回 null。
        MyAnnotation annotation = method.getAnnotation(MyAnnotation.class);

        // 第三步：像调用方法一样读取注解属性的值，这里会输出：hello annotation。
        // 注意：若第二步返回 null 还继续调用 value()，就会抛出 NullPointerException。
        System.out.println(annotation.value());
    }
}
