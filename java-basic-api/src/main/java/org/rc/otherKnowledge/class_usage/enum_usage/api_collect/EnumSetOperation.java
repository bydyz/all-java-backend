package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.util.EnumSet;

/**
 * 知识点：EnumSet 的常用操作（文档原文只提到创建，未展开操作与原理）。
 *
 * 支持 add/remove/contains 等常规 Set 操作，底层是位向量：
 *  - 常量数 <= 64 时用 RegularEnumSet（单个 long），> 64 时用 JumboEnumSet（long[]）；
 *  - 不允许加入 null（会抛 NullPointerException）；
 *  - 非 null 且不属于该枚举的元素，add 返回 false 而非抛异常。
 */
public class EnumSetOperation {

    enum Permission {
        READ, WRITE, EXECUTE
    }

    public static void main(String[] args) {
        EnumSet<Permission> set = EnumSet.noneOf(Permission.class);

        set.add(Permission.READ);
        set.add(Permission.WRITE);
        System.out.println("add 后 : " + set);                       // [READ, WRITE]
        System.out.println("contains READ : " + set.contains(Permission.READ)); // true

        set.remove(Permission.WRITE);
        System.out.println("remove 后 : " + set);                    // [READ]

        set.addAll(EnumSet.allOf(Permission.class));
        System.out.println("addAll 后 : " + set);                    // [READ, WRITE, EXECUTE]

        set.retainAll(EnumSet.of(Permission.READ, Permission.EXECUTE));
        System.out.println("retainAll 后 : " + set);                 // [READ, EXECUTE]

        EnumSet<Permission> copy = set.clone(); // EnumSet 实现了 Cloneable
        System.out.println("clone : " + copy);                       // [READ, EXECUTE]

        // 不允许 null
        try {
            set.add(null);
        } catch (NullPointerException e) {
            System.out.println("add(null) -> NullPointerException");
        }
    }
}


/*
 * ===== 运行结果 =====
 * add 后 : [READ, WRITE]
 * contains READ : true
 * remove 后 : [READ]
 * addAll 后 : [READ, WRITE, EXECUTE]
 * retainAll 后 : [READ, EXECUTE]
 * clone : [READ, EXECUTE]
 * add(null) -> NullPointerException
 */
