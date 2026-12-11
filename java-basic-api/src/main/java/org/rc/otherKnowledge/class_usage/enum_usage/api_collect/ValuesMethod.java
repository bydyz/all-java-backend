package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：values() —— 编译器为枚举自动生成的静态方法。
 *
 * 返回按声明顺序排列的全部常量数组；每次调用都会 clone 内部的 $VALUES，
 * 因此拿到的是全新的数组对象。高频调用路径建议只取一次并缓存。
 */
public class ValuesMethod {

    enum Color {
        RED, GREEN, BLUE
    }

    // 高频场景：缓存一次，避免每次调用 values() 都 clone 数组
    private static final Color[] CACHE = Color.values();

    public static void main(String[] args) {
        Color[] all = Color.values();
        for (Color c : all) {
            System.out.println(c + " ordinal=" + c.ordinal());
        }

        // 两次调用返回的是不同数组（$VALUES.clone() 的结果）
        System.out.println("两次 values() 是同一数组? " + (Color.values() == Color.values())); // false

        // 修改返回的数组不会影响枚举常量本身
        all[0] = null;
        System.out.println("修改返回数组不影响枚举: " + Color.RED); // RED

        System.out.println("缓存长度: " + CACHE.length); // 3
    }
}


/*
 * ===== 运行结果 =====
 * RED ordinal=0
 * GREEN ordinal=1
 * BLUE ordinal=2
 * 两次 values() 是同一数组? false
 * 修改返回数组不影响枚举: RED
 * 缓存长度: 3
 */
