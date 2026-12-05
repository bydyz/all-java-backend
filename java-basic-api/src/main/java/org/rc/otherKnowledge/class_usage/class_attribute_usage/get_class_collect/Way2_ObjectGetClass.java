package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

/**
 * ============================================================================
 * 获取 Class 对象的方式二：对象.getClass()
 * ============================================================================
 *
 * 【语法】
 *     对象.getClass();
 *     例：String s = "abc"; Class<?> c = s.getClass();
 *
 * 【底层原理】
 *     getClass() 定义在 java.lang.Object 中，签名是：
 *         public final native Class<?> getClass();
 *     它是 final + native 方法，子类无法重写，由 JVM 直接返回对象头部中记录的
 *     实际类型指针所对应的 Class 对象。
 *
 * 【特点】
 *     1. 返回“运行时实际类型”，而不是变量的编译期声明类型。
 *        例：Object o = "abc"; o.getClass() 返回 String.class，不是 Object.class。
 *     2. 必须先有对象实例，因此所属类一定已经完成初始化
 *        （new 是主动引用，会触发静态块执行）。
 *     3. 返回值静态类型是 Class<?>（通配符），不像 类名.class 那样有精确泛型。
 *     4. 基本类型不是对象，不能调用 getClass()；要用 int.class 或 Integer.TYPE。
 *
 * 【适用场景】
 *     - 拿到一个未知对象时判断其真实类型（框架、工具类常用）。
 *     - 多态场景下的精确类型识别。
 *     - 泛型擦除后通过对象反推类型，如 obj.getClass()。
 *
 * 【注意】
 *     对同一类型的所有实例，getClass() 返回的是同一个 Class 对象。
 */
public class Way2_ObjectGetClass {

    public static void main(String[] args) {
        System.out.println("===== 方式二：对象.getClass() =====\n");

        // ① 基本用法
        String s = "hello";
        Class<?> c1 = s.getClass();
        System.out.println("s.getClass()      → " + c1);

        // ② 关键：返回运行时类型，与变量声明类型无关
        Object obj = "hello";
        Class<?> c2 = obj.getClass();
        System.out.println("Object o = \"hello\"");
        System.out.println("o.getClass()      → " + c2 + "（是 String，不是 Object）");

        // ③ 同一类型的所有实例共享同一个 Class 对象
        String s1 = "a";
        String s2 = new String("b");
        System.out.println("\ns1.getClass() == s2.getClass()  → " + (s1.getClass() == s2.getClass()));
        System.out.println("s1.getClass() == String.class   → " + (s1.getClass() == String.class));

        // ④ 多态：父类引用指向子类对象
        Number num = Integer.valueOf(10);
        System.out.println("Number n = 10; n.getClass()     → " + num.getClass());

        // ⑤ 数组的 getClass()
        int[] arr = new int[3];
        System.out.println("int[] arr.getClass()            → " + arr.getClass());

        // ⑥ 错误示例：基本类型不是对象，下面这行编译不过
        // int x = 10; x.getClass();  // 编译错误：int 是基本类型，没有方法
    }
}
