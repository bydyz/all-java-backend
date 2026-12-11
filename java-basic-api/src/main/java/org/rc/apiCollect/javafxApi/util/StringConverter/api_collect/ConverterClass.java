package org.rc.apiCollect.javafxApi.util.StringConverter.api_collect;

import javafx.util.StringConverter;

/**
 * 知识点：StringConverter 的实现类写法
 *
 * 当转换逻辑较复杂或需要复用时，定义实现类更清晰。
 * 这里实现一个 TemperatureConverter（摄氏度 ↔ 带单位的字符串）。
 */
public class ConverterClass {
    public static void main(String[] args) {
        StringConverter<Double> c = new TemperatureConverter();

        System.out.println("toString(36.5) = " + c.toString(36.5));
        System.out.println("fromString(\"25.0°C\") = " + c.fromString("25.0°C"));

        /* ===== 运行结果 =====
         * toString(36.5) = 36.5°C
         * fromString("25.0°C") = 25.0
         */
    }

    /** 摄氏度转换器：Double ↔ "xx.x°C" */
    static class TemperatureConverter extends StringConverter<Double> {
        @Override
        public String toString(Double value) {
            return value == null ? "" : value + "°C";
        }

        @Override
        public Double fromString(String text) {
            if (text == null || text.isEmpty()) return null;
            return Double.parseDouble(text.replace("°C", "").trim());
        }
    }
}
