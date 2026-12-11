package org.rc.otherKnowledge.Record_usage.api_collect;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================================
 * Record 知识点 04：自动生成的 equals / hashCode / toString
 * ============================================================================
 *
 * 【equals】
 *   按组件逐一比较。引用组件用 Objects.equals；float/double 用
 *   Float.compare / Double.compare 语义，能正确处理 NaN 与 -0.0。
 *
 * 【hashCode】
 *   按所有组件计算，与 equals 保持一致。
 *
 * 【toString】
 *   格式固定为 类名[组件名=值, 组件名=值, ...]，可覆盖。
 *
 * 【演示文件】
 *     Record04_AutoEqualsHashCodeToString.java —— 直接运行 main
 */
public class Record04_AutoEqualsHashCodeToString {

    record User(long id, String name) {}

    record FP(double d) {}

    public static void main(String[] args) {
        System.out.println("========== Record 04：equals/hashCode/toString ==========");
        User a = new User(1, "a");
        User b = new User(1, "a");
        User c = new User(1, "b");

        System.out.println("a.equals(b) = " + a.equals(b) + "  （所有组件相同）");
        System.out.println("a.equals(c) = " + a.equals(c) + "  （name 不同）");
        System.out.println("a.hashCode()==b.hashCode() ? " + (a.hashCode() == b.hashCode()));
        System.out.println("toString: " + a);

        // 浮点：NaN 与 NaN 相等，-0.0 与 0.0 不等
        System.out.println("FP(NaN).equals(FP(NaN)) = "
                + new FP(Double.NaN).equals(new FP(Double.NaN)));
        System.out.println("FP(-0.0).equals(FP(0.0)) = "
                + new FP(-0.0).equals(new FP(0.0)));

        // 天然适合做 Map 的 key
        Map<User, String> map = new HashMap<>();
        map.put(a, "value");
        System.out.println("map.get(new User(1,\"a\")) = " + map.get(new User(1, "a")));

        // ========== Record 04：equals/hashCode/toString ==========
        // a.equals(b) = true  （所有组件相同）
        // a.equals(c) = false  （name 不同）
        // a.hashCode()==b.hashCode() ? true
        // toString: User[id=1, name=a]
        // FP(NaN).equals(FP(NaN)) = true
        // FP(-0.0).equals(FP(0.0)) = false
        // map.get(new User(1,"a")) = value
    }
}
