package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 08：Class.isRecord()
 * ============================================================================
 *
 * 【方法签名】
 *     public boolean isRecord()
 *
 * 【作用】
 *   判断此 Class 对象是否是 record 类型。
 *
 * 【返回值 / 语义】
 *   是 record 返回 true；普通类、接口、枚举、注解、数组、基本类型均返回 false。
 *   注意：这是 Class 的 API（Java 14+），不要与 java.lang.Record 混淆。
 *
 * 【演示文件】
 *     Record08_IsRecord.java —— 直接运行 main
 */
public class Record08_IsRecord {

    record Point(int x, int y) {}
    enum Color { RED, GREEN }
    interface Shape {}
    @interface Marker {}
    static class Ordinary {}

    public static void main(String[] args) {
        System.out.println("========== Record 08：Class.isRecord() ==========");
        System.out.println("Point.class.isRecord()    = " + Point.class.isRecord());
        System.out.println("Color.class.isRecord()    = " + Color.class.isRecord());
        System.out.println("Shape.class.isRecord()    = " + Shape.class.isRecord());
        System.out.println("Marker.class.isRecord()   = " + Marker.class.isRecord());
        System.out.println("Ordinary.class.isRecord() = " + Ordinary.class.isRecord());
        System.out.println("int.class.isRecord()      = " + int.class.isRecord());
        System.out.println("int[].class.isRecord()    = " + int[].class.isRecord());

        // ========== Record 08：Class.isRecord() ==========
        // Point.class.isRecord()    = true
        // Color.class.isRecord()    = false
        // Shape.class.isRecord()    = false
        // Marker.class.isRecord()   = false
        // Ordinary.class.isRecord() = false
        // int.class.isRecord()      = false
        // int[].class.isRecord()    = false
    }
}
