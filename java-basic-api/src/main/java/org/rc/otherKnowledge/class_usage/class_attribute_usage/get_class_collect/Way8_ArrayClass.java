package org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect;

/**
 * ============================================================================
 * 获取 Class 对象的方式八：数组的 .class（含 Class.forName 反向获取）
 * ============================================================================
 *
 * 【语法】
 *     一维数组：  Class<int[]> c    = int[].class;
 *     多维数组：  Class<int[][]> c2 = int[][].class;
 *     对象数组：  Class<String[]> c3 = String[].class;
 *     通过对象：  int[] arr = new int[3]; Class<?> c4 = arr.getClass();
 *
 * 【数组的 JVM 内部描述符（getName() 的返回值）】
 *     int[]          → "[I"
 *     long[]         → "[J"
 *     String[]       → "[Ljava.lang.String;"
 *     int[][]        → "[[I"
 *     引用类型数组用 "[L全限定类名;" 表示，基本类型数组用固定字母：
 *     B(byte) C(char) D(double) F(float) I(int) J(long) S(short) Z(boolean)
 *
 * 【特点】
 *     1. 数组也是对象，有属于自己的 Class 对象，与元素类型的 Class 不同。
 *     2. int[].class != int.class；getComponentType() 可以拿到元素类型。
 *     3. 数组 Class 可以用 Class.forName("[I") 反向获取，注意传的是描述符而非类名。
 *     4. 多维数组每多一维，描述符多一个 "["。
 *
 * 【适用场景】
 *     - 反射中识别数组参数、处理变长参数（varargs 本质是数组）。
 *     - JSON 序列化/反序列化框架判断集合与数组类型。
 */
public class Way8_ArrayClass {

    public static void main(String[] args) throws Exception {
        System.out.println("===== 方式八：数组的 .class =====\n");

        // ① 基本类型数组
        Class<int[]> intArrayClass = int[].class;
        System.out.println("int[].class       → " + intArrayClass);
        System.out.println("  getName()       → " + intArrayClass.getName());   // [I
        System.out.println("  isArray()       → " + intArrayClass.isArray());     // true
        System.out.println("  getComponentType() → " + intArrayClass.getComponentType()); // int

        // ② 引用类型数组
        Class<String[]> strArrayClass = String[].class;
        System.out.println("\nString[].class    → " + strArrayClass);
        System.out.println("  getName()       → " + strArrayClass.getName()); // [Ljava.lang.String;

        // ③ 多维数组
        Class<int[][]> twoDim = int[][].class;
        System.out.println("\nint[][].class     → " + twoDim);
        System.out.println("  getName()       → " + twoDim.getName()); // [[I
        System.out.println("  getComponentType() → " + twoDim.getComponentType()); // class [I

        // ④ 通过数组对象 getClass()
        int[] arr = new int[3];
        System.out.println("\narr.getClass() == int[].class ? " + (arr.getClass() == int[].class));

        // ⑤ 反向：用 JVM 描述符通过 Class.forName 获取数组的 Class
        Class<?> c1 = Class.forName("[I");
        System.out.println("\nClass.forName(\"[I\") → " + c1 + "，== int[].class ? " + (c1 == intArrayClass));

        // ⑥ 错误示例：下面这行会抛 ClassNotFoundException（要用 [I 而不是 int[]）
        // Class.forName("int[]");
    }
}
