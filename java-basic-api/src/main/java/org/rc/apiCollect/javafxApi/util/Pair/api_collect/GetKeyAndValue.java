package org.rc.apiCollect.javafxApi.util.Pair.api_collect;

import javafx.util.Pair;

/**
 * 知识点：getKey() / getValue() —— 用 Pair 作为方法的多值返回
 *
 * Java 方法只能返回一个值，用 Pair 可以把两个结果打包返回。
 */
public class GetKeyAndValue {
    public static void main(String[] args) {
        Pair<String, Integer> parsed = parse("age=18");
        System.out.println("键: " + parsed.getKey());
        System.out.println("值: " + parsed.getValue());

        // 遍历时拆分 key/value
        Pair<String, String> kv = new Pair<>("name", "张三");
        System.out.println(kv.getKey() + " -> " + kv.getValue());

        /* ===== 运行结果 =====
         * 键: age
         * 值: 18
         * name -> 张三
         */
    }

    /** 解析 "k=v" 字符串，返回键值对 */
    private static Pair<String, Integer> parse(String s) {
        String[] parts = s.split("=");
        return new Pair<>(parts[0], Integer.parseInt(parts[1]));
    }
}
