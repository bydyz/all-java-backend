package org.rc.apiCollect.javafxApi.util.StringConverter.api_collect;

import javafx.util.StringConverter;

/**
 * 知识点：StringConverter 的匿名类实现
 *
 * StringConverter 有两个抽象方法（toString/fromString），不是函数式接口，
 * 不能用 lambda，需用匿名类或实现类。
 */
public class ConverterAnonymous {
    public static void main(String[] args) {
        StringConverter<Integer> converter = new StringConverter<Integer>() {
            @Override
            public String toString(Integer n) {
                return n == null ? "" : "数值:" + n;
            }

            @Override
            public Integer fromString(String s) {
                if (s == null || s.isEmpty()) return null;
                return Integer.parseInt(s.replace("数值:", ""));
            }
        };

        System.out.println("toString(42) = " + converter.toString(42));
        System.out.println("fromString(\"数值:42\") = " + converter.fromString("数值:42"));

        /* ===== 运行结果 =====
         * toString(42) = 数值:42
         * fromString("数值:42") = 42
         */
    }
}
