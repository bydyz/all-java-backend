package org.rc.otherKnowledge.Record_usage.api_collect;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * Record 知识点 16：集合组件的不可变处理（List.copyOf）
 * ============================================================================
 *
 * 【问题】
 *   record Holder(List<String> list) 中 list 引用是 final，但内容可变。
 *
 * 【方案】
 *   在紧凑构造器里用 List.copyOf(...)（或 Collections.unmodifiableList）
 *   生成不可变副本并重新赋值给参数，从而写入字段。
 *   List.copyOf 还会拒绝 null 元素，得到真正不可变且可安全参与 equals/hashCode 的组件。
 *
 * 【演示文件】
 *     Record16_ImmutableCollection.java —— 直接运行 main
 */
public class Record16_ImmutableCollection {

    record Holder(List<String> list) {
        public Holder {
            list = List.copyOf(list);              // 不可变副本
        }
    }

    public static void main(String[] args) {
        System.out.println("========== Record 16：集合不可变处理 ==========");
        List<String> src = new ArrayList<>();
        src.add("a");
        Holder holder = new Holder(src);

        src.add("b");                              // 改原集合
        System.out.println("改原集合后 holder.list() = " + holder.list());  // [a]

        try {
            holder.list().add("c");                // 试图改内部集合
        } catch (UnsupportedOperationException e) {
            System.out.println("修改内部集合抛异常: " + e.getClass().getSimpleName());
        }

        System.out.println("两个同内容 Holder 相等? "
                + new Holder(List.of("a","b")).equals(new Holder(List.of("a","b"))));  // true

        // ========== Record 16：集合不可变处理 ==========
        // 改原集合后 holder.list() = [a]
        // 修改内部集合抛异常: UnsupportedOperationException
        // 两个同内容 Holder 相等? true
    }
}
