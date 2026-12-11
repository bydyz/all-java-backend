package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 05：实现接口与泛型 record
 * ============================================================================
 *
 * 【实现接口】
 *   record 可以 implements 一个或多个接口，不能 extends 类。
 *
 * 【泛型 record】
 *   在 record 名后声明类型参数，组件可使用这些参数：
 *       public record Pair<A, B>(A first, B second) {}
 *
 * 【静态工厂 / 实例方法】
 *   泛型 record 常配静态工厂方法 of(...)，以及返回新 record 的实例方法。
 *
 * 【演示文件】
 *     Record05_GenericAndInterface.java —— 直接运行 main
 */
public class Record05_GenericAndInterface {

    interface Shape {
        double area();
    }

    record Rect(double w, double h) implements Shape {
        @Override
        public double area() {
            return w * h;
        }
    }

    record Pair<A, B>(A first, B second) {
        public static <A, B> Pair<A, B> of(A a, B b) {
            return new Pair<>(a, b);
        }

        public Pair<B, A> swap() {
            return new Pair<>(second, first);
        }
    }

    public static void main(String[] args) {
        System.out.println("========== Record 05：泛型与接口 ==========");
        Rect rect = new Rect(3, 4);
        System.out.println("Rect 面积 = " + rect.area());

        Pair<String, Integer> pair = Pair.of("age", 18);
        System.out.println("pair = " + pair);
        System.out.println("pair.swap() = " + pair.swap());

        // ========== Record 05：泛型与接口 ==========
        // Rect 面积 = 12.0
        // pair = Pair[first=age, second=18]
        // pair.swap() = Pair[first=18, second=age]
    }
}
