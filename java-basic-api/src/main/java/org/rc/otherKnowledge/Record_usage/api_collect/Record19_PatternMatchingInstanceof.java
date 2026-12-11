package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 19：instanceof 模式匹配绑定 record（Java 16+）
 * ============================================================================
 *
 * 【要点】
 *   Java 16 起 instanceof 模式匹配正式：obj instanceof Type t 在匹配成功后
 *   直接声明并绑定变量 t，省去强制转换。适用于 record 与普通类。
 *
 *   record 的解构模式（case Point(int x, int y)）属于 switch 模式匹配，
 *   在 Java 17 是预览特性，Java 21 才转正；本文件聚焦 Java 17 稳定特性。
 *
 * 【演示文件】
 *     Record19_PatternMatchingInstanceof.java —— 直接运行 main
 */
public class Record19_PatternMatchingInstanceof {

    record Point(int x, int y) {}
    record Line(Point start, Point end) {}

    public static void main(String[] args) {
        System.out.println("========== Record 19：instanceof 模式匹配 ==========");
        Object obj = new Point(3, 5);

        // 传统写法：先判断再强转
        if (obj instanceof Point) {
            Point p = (Point) obj;
            System.out.println("传统强转: " + (p.x() + p.y()));
        }

        // 模式匹配：判断 + 绑定一步完成
        if (obj instanceof Point p) {
            System.out.println("模式匹配: " + (p.x() + p.y()));
        }

        Object line = new Line(new Point(0, 0), new Point(1, 2));
        if (line instanceof Line l) {
            System.out.println("嵌套 record 绑定: " + l.start() + " -> " + l.end());
        }

        // ========== Record 19：instanceof 模式匹配 ==========
        // 传统强转: 8
        // 模式匹配: 8
        // 嵌套 record 绑定: Point[x=0, y=0] -> Point[x=1, y=2]
    }
}
