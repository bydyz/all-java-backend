package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.util.EnumSet;

/**
 * 知识点：EnumSet 的创建（静态工厂方法）。
 *
 * EnumSet 是专门为枚举设计的 Set 实现，内部用位向量（long[]）表示，
 * 比 HashSet 更快、更省内存。它只能通过静态工厂方法创建。
 */
public class EnumSetCreate {

    enum Day {
        MON, TUE, WED, THU, FRI, SAT, SUN
    }

    public static void main(String[] args) {
        EnumSet<Day> all = EnumSet.allOf(Day.class);       // 全部常量
        EnumSet<Day> none = EnumSet.noneOf(Day.class);     // 空集合
        EnumSet<Day> of = EnumSet.of(Day.MON, Day.WED);    // 指定若干个
        EnumSet<Day> range = EnumSet.range(Day.MON, Day.THU); // 区间（按 ordinal，含端点）
        EnumSet<Day> complement = EnumSet.complementOf(of); // 补集

        System.out.println("all = " + all);
        System.out.println("none = " + none);
        System.out.println("of = " + of);
        System.out.println("range(MON~THU) = " + range);
        System.out.println("complement of " + of + " = " + complement);

        // 迭代顺序 = 声明顺序（ordinal 顺序），与插入顺序无关
        System.out.println("迭代顺序 : " + EnumSet.of(Day.SUN, Day.MON, Day.FRI));
    }
}


/*
 * ===== 运行结果 =====
 * all = [MON, TUE, WED, THU, FRI, SAT, SUN]
 * none = []
 * of = [MON, WED]
 * range(MON~THU) = [MON, TUE, WED, THU]
 * complement of [MON, WED] = [TUE, THU, FRI, SAT, SUN]
 * 迭代顺序 : [MON, FRI, SUN]
 */
