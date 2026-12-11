package org.rc.apiCollect.javafxApi.util.Callback.api_collect;

import javafx.util.Callback;

/**
 * 知识点：Callback 的实现类与匿名类写法
 *
 * 除 lambda 外，还可以用实现类或匿名类实现 Callback。
 * 当逻辑较复杂、需要状态或复用时，实现类更合适。
 */
public class CallbackClass {
    public static void main(String[] args) {
        // 实现类
        Callback<String, String> upper = new UpperCallback();
        System.out.println("转大写: " + upper.call("hello"));

        // 匿名类
        Callback<Integer, Boolean> isEven = new Callback<Integer, Boolean>() {
            @Override
            public Boolean call(Integer n) {
                return n % 2 == 0;
            }
        };
        System.out.println("4 是偶数: " + isEven.call(4));
        System.out.println("7 是偶数: " + isEven.call(7));

        /* ===== 运行结果 =====
         * 转大写: HELLO
         * 4 是偶数: true
         * 7 是偶数: false
         */
    }

    /** 把字符串转大写的 Callback 实现 */
    static class UpperCallback implements Callback<String, String> {
        @Override
        public String call(String s) {
            return s == null ? null : s.toUpperCase();
        }
    }
}
