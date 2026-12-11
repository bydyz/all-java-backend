package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 知识点：compareTo(E) —— Enum 实现了 Comparable，按 ordinal 比较。
 *
 * 因此枚举天然可自然排序，可直接用于 Collections.sort / Arrays.sort / TreeSet。
 */
public class CompareToMethod {

    enum Size {
        SMALL, MEDIUM, LARGE
    }

    public static void main(String[] args) {
        System.out.println(Size.SMALL.compareTo(Size.LARGE)); // -2（ordinal 0 - 2）
        System.out.println(Size.LARGE.compareTo(Size.SMALL)); // 2
        System.out.println(Size.MEDIUM.compareTo(Size.MEDIUM)); // 0

        List<Size> list = new ArrayList<>(Arrays.asList(Size.values()));
        Collections.shuffle(list);
        Collections.sort(list); // 按 ordinal 自然排序
        System.out.println("排序后 : " + list); // [SMALL, MEDIUM, LARGE]
    }
}


/*
 * ===== 运行结果 =====
 * -2
 * 2
 * 0
 * 排序后 : [SMALL, MEDIUM, LARGE]
 */
