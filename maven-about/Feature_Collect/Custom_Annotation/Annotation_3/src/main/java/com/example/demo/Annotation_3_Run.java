package com.example.demo;

import java.lang.reflect.Method;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 启动类：Annotation_3 模块的应用入口。
 *
 * <p>与 Annotation_1_Run / Annotation_2_Run 思路一致：启动类既做入口，
 * 也顺带演示自定义注解的使用。本模块的参数级注解 @ParamCheck
 * 标注在 startup 方法的两个参数上，main 里通过反射读取并校验，
 * 然后再启动 Spring Boot 应用。</p>
 *
 * <p>执行流程：main → 反射读取注解 → 校验实参 → SpringApplication.run(...)。</p>
 */
// @SpringBootApplication 是组合注解，等价于 @Configuration + @EnableAutoConfiguration + @ComponentScan：
// 开启自动配置，并扫描当前包（com.example.demo）及其子包下的 Spring 组件。
@SpringBootApplication
public class Annotation_3_Run {

    /**
     * 被 @ParamCheck 标注的方法（模拟一个“应用初始化”方法）。
     *
     * <p>两个参数分别演示：
     * ① appName：必填 + 最小长度 2，显式指定显示名；
     * ② env：非必填，显示名省略，用反射拿真实参数名。</p>
     *
     * @param appName 应用名称
     * @param env     运行环境（可选）
     */
    public void startup(
            @ParamCheck(name = "应用名称", required = true, minLength = 2, message = "应用名称至少2个字符") String appName,
            @ParamCheck(required = false) String env) {
        // 方法体留空：注解的读取在 main 中完成，与业务方法本身无关。
    }

    /**
     * 程序入口。
     *
     * @param args 命令行参数，原样传给 Spring Boot
     * @throws NoSuchMethodException 找不到 startup 方法时抛出
     */
    public static void main(String[] args) throws NoSuchMethodException {

        // ① 拿方法的元数据对象：按名字 + 参数类型精确查找 startup 方法。
        Method method = Annotation_3_Run.class.getMethod("startup", String.class, String.class);

        // ② 拿方法的参数数组，逐个检查 @ParamCheck。
        java.lang.reflect.Parameter[] params = method.getParameters();
        System.out.println("【启动类读取到的参数注解】共 " + params.length + " 个参数：");
        for (java.lang.reflect.Parameter param : params) {
            // 先判断是否存在，避免 getAnnotation 返回 null 后直接调用属性导致 NPE。
            if (param.isAnnotationPresent(ParamCheck.class)) {
                ParamCheck rule = param.getAnnotation(ParamCheck.class);
                // name 省略时用反射拿到的真实参数名（依赖 pom 中 -parameters 配置）。
                String displayName = rule.name().isEmpty() ? param.getName() : rule.name();
                System.out.println("  参数[" + displayName + "] 必填=" + rule.required()
                        + "，最小长度=" + rule.minLength() + "，提示=" + rule.message());
            } else {
                System.out.println("  参数[" + param.getName() + "] 没有 @ParamCheck");
            }
        }

        // ③ 调用通用校验器对一组实参做校验，复用 Annotation_3_Demo 中的逻辑。
        //    这里传合法值，校验应全部通过。
        Annotation_3_Demo.checkParams(method, new Object[] {"annotation-app", "dev"});

        // ④ 再启动 Spring Boot 应用，并把命令行参数交给 Spring 处理。
        //    放在最后：即使 Spring 启动失败，上面的注解读取结果也已打印出来。
        SpringApplication.run(Annotation_3_Run.class, args);
    }
}
