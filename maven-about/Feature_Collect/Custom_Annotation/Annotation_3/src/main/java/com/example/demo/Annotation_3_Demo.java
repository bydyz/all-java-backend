package com.example.demo;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/**
 * Annotation_3 模块的运行示例：演示“给方法参数加注解 → 反射读取 → 执行校验”的完整流程。
 *
 * <p>这是一个普通 Java 程序（不需要启动 Spring），直接运行 main 即可。
 * 核心结论依然成立：注解只是数据标记，不会自己生效，必须有读取代码来消费它。</p>
 */
public class Annotation_3_Demo {

    /**
     * 被 @ParamCheck 标注的业务方法（这里用“用户注册”做例子）。
     *
     * <p>三个参数分别演示三种标注情况：
     * ① username：必填且最小长度 3，name 显式指定；
     * ② email：非必填，name 省略（用反射拿真实参数名）；
     * ③ age：不标注注解，演示“没有注解时跳过校验”。</p>
     *
     * @param username 用户名
     * @param email    邮箱（可选）
     * @param age      年龄（本例不校验）
     */
    public void register(
            @ParamCheck(name = "用户名", required = true, minLength = 3, message = "用户名至少3个字符") String username,
            @ParamCheck(required = false) String email,
            int age) {
        // 方法体留空即可：注解的读取和校验都在 checkParams 中完成，
        // 与业务方法本身是否执行无关。
    }

    /**
     * 通用参数校验器：读取方法参数上的 @ParamCheck，并对传入的实参做检查。
     *
     * <p>这是本模块的核心，演示参数级注解的标准读取套路：
     * 拿 Method → getParameters() 拿参数数组 → 逐个取注解 → 判空 → 读属性 → 校验。</p>
     *
     * @param method 要检查的方法（已按名字从 Class 上取到）
     * @param args   调用该方法时传入的实参，与参数一一对应
     * @return 校验是否全部通过
     */
    public static boolean checkParams(Method method, Object[] args) {
        boolean allPass = true;

        // ① getParameters() 返回 Parameter[]，顺序与方法声明一致。
        //    需要 JDK 8+；若想拿到真实参数名，编译时必须加 -parameters。
        Parameter[] parameters = method.getParameters();

        System.out.println("----- 开始校验方法 " + method.getName() + " 的 " + parameters.length + " 个参数 -----");

        // ② 遍历每个参数。用下标 i 同时拿到参数元数据和对应的实参 args[i]。
        for (int i = 0; i < parameters.length; i++) {
            Parameter parameter = parameters[i];
            Object value = args[i];

            // ③ 先判断参数上有没有 @ParamCheck；没有就跳过，不参与校验。
            if (!parameter.isAnnotationPresent(ParamCheck.class)) {
                System.out.println("[跳过] 第 " + i + " 个参数（" + parameter.getName() + "）没有 @ParamCheck");
                continue;
            }

            // ④ 取出注解实例，像调用接口方法一样读取规则。
            ParamCheck rule = parameter.getAnnotation(ParamCheck.class);

            // name 为空时用反射拿到的真实参数名，否则用注解里指定的显示名。
            String displayName = rule.name().isEmpty() ? parameter.getName() : rule.name();

            // ⑤ 按规则校验实参。
            String error = null;
            if (value == null) {
                // 情况一：必填参数却传了 null
                if (rule.required()) {
                    error = "必填参数为空";
                }
                // 非必填参数传 null 是允许的，直接通过。
            } else if (value instanceof String) {
                // 情况二：字符串参数，检查最小长度
                String str = (String) value;
                if (rule.required() && str.trim().isEmpty()) {
                    error = "必填字符串为空";
                } else if (rule.minLength() > 0 && str.length() < rule.minLength()) {
                    error = "长度 " + str.length() + " 小于要求 " + rule.minLength();
                }
            }
            // 其他类型（如 int）本例不校验，仅演示“能读到注解”。

            // ⑥ 输出校验结果。
            if (error == null) {
                System.out.println("[通过] " + displayName + " = " + value);
            } else {
                System.out.println("[失败] " + displayName + " → " + error + "（提示：" + rule.message() + "）");
                allPass = false;
            }
        }

        System.out.println("----- 校验结束，结果：" + (allPass ? "全部通过" : "存在失败") + " -----");
        return allPass;
    }

    /**
     * 程序入口：演示两次校验，一次全部合法、一次故意传入非法值。
     *
     * @param args 命令行参数（本例未使用）
     * @throws NoSuchMethodException 找不到 register 方法时抛出
     */
    public static void main(String[] args) throws NoSuchMethodException {

        // ① 拿到方法的元数据对象。register 是 public 实例方法，
        //    getMethod("register", String.class, String.class, int.class) 按名字+参数类型精确查找。
        //    只写方法名的 getMethod("register") 在这里会抛 NoSuchMethodException，
        //    因为该方法是重载敏感的三参数版本。
        Method method = Annotation_3_Demo.class.getMethod(
                "register", String.class, String.class, int.class);

        // ② 第一次：合法参数（用户名长度≥3，邮箱非必填传 null）
        System.out.println("========== 第一次校验：合法参数 ==========");
        checkParams(method, new Object[] {"张三丰", null, 25});

        // ③ 第二次：非法参数（用户名只有 2 个字符，触发 minLength 校验失败）
        System.out.println("========== 第二次校验：非法参数 ==========");
        checkParams(method, new Object[] {"李四", "test@example.com", 30});
    }
}
