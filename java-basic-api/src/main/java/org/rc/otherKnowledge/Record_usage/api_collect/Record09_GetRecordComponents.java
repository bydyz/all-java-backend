package org.rc.otherKnowledge.Record_usage.api_collect;

import java.lang.reflect.RecordComponent;

/**
 * ============================================================================
 * Record 知识点 09：Class.getRecordComponents()
 * ============================================================================
 *
 * 【方法签名】
 *     public RecordComponent[] getRecordComponents()
 *
 * 【作用】
 *   返回该 record 的所有组件（按声明顺序）。
 *
 * 【返回值 / 语义】
 *   - record 类型：返回 RecordComponent[]，无组件时返回长度为 0 的数组。
 *   - 非 record 类型：返回 null（这是重点，遍历前要判空，否则 NPE）。
 *
 * 【演示文件】
 *     Record09_GetRecordComponents.java —— 直接运行 main
 */
public class Record09_GetRecordComponents {

    record Point(int x, int y) {}
    record Empty() {}
    static class Ordinary {}

    public static void main(String[] args) {
        System.out.println("========== Record 09：getRecordComponents() ==========");
        RecordComponent[] comps = Point.class.getRecordComponents();
        System.out.println("Point 组件数 = " + comps.length);
        for (RecordComponent rc : comps) {
            System.out.println("  组件: " + rc.getName() + " : " + rc.getType().getSimpleName());
        }

        System.out.println("Empty 组件数 = " + Empty.class.getRecordComponents().length);

        RecordComponent[] none = Ordinary.class.getRecordComponents();
        System.out.println("普通类 getRecordComponents() = " + none + "  （非 record 返回 null）");

        // ========== Record 09：getRecordComponents() ==========
        // Point 组件数 = 2
        //   组件: x : int
        //   组件: y : int
        // Empty 组件数 = 0
        // 普通类 getRecordComponents() = null  （非 record 返回 null）
    }
}
