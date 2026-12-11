package org.rc.apiCollect.javafxApi.util.StringConverter.api_collect;

import javafx.util.StringConverter;

/**
 * 知识点：StringConverter 统一启动入口（Launcher）
 *
 * 汇总演示自定义转换器的双向转换（纯控制台，无需 GUI）。
 */
public class StringConverterLauncher {
    public static void main(String[] args) {
        System.out.println("=== JavaFX StringConverter 演示 ===");

        StringConverter<Integer> money = new StringConverter<Integer>() {
            @Override public String toString(Integer v) { return "¥" + v; }
            @Override public Integer fromString(String s) { return Integer.parseInt(s.replace("¥", "")); }
        };

        String text = money.toString(88);
        System.out.println("toString(88) = " + text);
        System.out.println("fromString(\"" + text + "\") = " + money.fromString(text));

        System.out.println("=== 演示结束 ===");
    }
}
