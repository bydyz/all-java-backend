package org.rc.apiCollect.javafxApi.util.Pair.api_collect;

import javafx.util.Pair;

import java.util.HashMap;
import java.util.Map;

/**
 * 知识点：equals() / hashCode() —— Pair 可作为 Map 的复合键
 *
 * Pair 正确实现了 equals 和 hashCode：key 与 value 都相等才相等。
 * 因此可用 Pair 表示二维坐标等复合键。
 */
public class PairEquals {
    public static void main(String[] args) {
        Pair<Integer, Integer> a = new Pair<>(1, 2);
        Pair<Integer, Integer> b = new Pair<>(1, 2);
        Pair<Integer, Integer> c = new Pair<>(2, 1);

        System.out.println("a.equals(b) = " + a.equals(b)); // true
        System.out.println("a.equals(c) = " + a.equals(c)); // false
        System.out.println("hashCode 相同 = " + (a.hashCode() == b.hashCode())); // true

        // 作为 Map 的复合键
        Map<Pair<Integer, Integer>, String> grid = new HashMap<>();
        grid.put(new Pair<>(1, 2), "A");
        System.out.println("grid.get(1,2) = " + grid.get(new Pair<>(1, 2)));

        /* ===== 运行结果 =====
         * a.equals(b) = true
         * a.equals(c) = false
         * hashCode 相同 = true
         * grid.get(1,2) = A
         */
    }
}
