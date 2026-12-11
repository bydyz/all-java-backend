package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 15：数组组件的防御性拷贝（浅不可变问题）
 * ============================================================================
 *
 * 【问题】
 *   record 只保证组件的「引用」不可变（final），组件指向的对象内容仍可变。
 *   数组组件若不做处理，外部可通过入参数组或访问器返回的数组修改内部状态。
 *   且自动 equals 对数组用引用比较（Objects.equals 对数组即 ==）。
 *
 * 【方案】
 *   入参在紧凑构造器里 clone，出参在覆盖的访问器里 clone。
 *
 * 【演示文件】
 *     Record15_DefensiveCopy.java —— 直接运行 main
 */
public class Record15_DefensiveCopy {

    record Basket(int[] items) {
        public Basket {
            items = items.clone();                 // 入参防御性拷贝
        }

        @Override
        public int[] items() {
            return items.clone();                  // 出参防御性拷贝
        }
    }

    public static void main(String[] args) {
        System.out.println("========== Record 15：数组防御性拷贝 ==========");
        int[] src = {1, 2, 3};
        Basket basket = new Basket(src);

        src[0] = 99;                               // 改入参，不影响内部
        System.out.println("改入参后 basket.items()[0] = " + basket.items()[0]);  // 1

        int[] out = basket.items();
        out[1] = 88;                               // 改出参，不影响内部
        System.out.println("改出参后 basket.items()[1] = " + basket.items()[1]);  // 2

        System.out.println("basket = " + java.util.Arrays.toString(basket.items()));
        System.out.println("两个同内容 Basket 相等? "
                + new Basket(new int[]{1,2,3}).equals(new Basket(new int[]{1,2,3})));
        // 注意：数组用 Objects.equals 是引用比较，这里为 false

        // ========== Record 15：数组防御性拷贝 ==========
        // 改入参后 basket.items()[0] = 1
        // 改出参后 basket.items()[1] = 2
        // basket = [1, 2, 3]
        // 两个同内容 Basket 相等? false
    }
}
