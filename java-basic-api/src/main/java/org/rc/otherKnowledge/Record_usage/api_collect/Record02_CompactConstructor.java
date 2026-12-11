package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 02：紧凑构造器（compact constructor）
 * ============================================================================
 *
 * 【语法】
 *     public Range {
 *         // 校验 / 规整；结尾隐式 this.lo = lo; this.hi = hi;
 *     }
 *
 * 【作用】
 *   校验参数、对参数做归一化处理。不写参数列表，不写字段赋值语句。
 *
 * 【关键语义】
 *   在紧凑构造器中对参数（如 lo）重新赋值，会写入最终字段。
 *   这是实现「防御性拷贝」「归一化」的标准位置。
 *
 * 【演示文件】
 *     Record02_CompactConstructor.java —— 直接运行 main
 */
public class Record02_CompactConstructor {

    record Range(int lo, int hi) {
        public Range {
            if (lo > hi) {
                int t = lo;
                lo = hi;
                hi = t;             // 重新赋值参数 → 隐式写入字段
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("========== Record 02：紧凑构造器 ==========");
        Range r = new Range(9, 3);
        System.out.println("new Range(9, 3) = " + r);   // Range[lo=3, hi=9]
        System.out.println("lo() = " + r.lo() + ", hi() = " + r.hi());

        // 演示抛异常校验
        record Positive(int n) {
            public Positive {
                if (n <= 0) throw new IllegalArgumentException("n 必须为正: " + n);
            }
        }
        try {
            new Positive(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("校验异常: " + e.getMessage());
        }

        // ========== Record 02：紧凑构造器 ==========
        // new Range(9, 3) = Range[lo=3, hi=9]
        // lo() = 3, hi() = 9
        // 校验异常: n 必须为正: -1
    }
}
