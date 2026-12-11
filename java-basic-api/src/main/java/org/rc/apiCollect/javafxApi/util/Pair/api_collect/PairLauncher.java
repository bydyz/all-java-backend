package org.rc.apiCollect.javafxApi.util.Pair.api_collect;

import javafx.util.Pair;

/**
 * 知识点：Pair 统一启动入口（Launcher）
 *
 * Pair 是纯数据容器，无需 GUI，本入口汇总演示其核心能力：
 * 构造、读取、equals/hashCode、作为方法返回值。
 */
public class PairLauncher {
    public static void main(String[] args) {
        System.out.println("=== JavaFX Pair 演示 ===");

        Pair<String, Integer> p = new Pair<>("age", 18);
        System.out.println("构造: " + p);
        System.out.println("getKey: " + p.getKey());
        System.out.println("getValue: " + p.getValue());

        Pair<String, Integer> same = new Pair<>("age", 18);
        System.out.println("equals: " + p.equals(same));
        System.out.println("hashCode 一致: " + (p.hashCode() == same.hashCode()));

        System.out.println("=== 演示结束 ===");
    }
}
