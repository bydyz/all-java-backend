package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 21：可变参数组件（varargs component）
 * ============================================================================
 *
 * 【要点】
 *   record 的最后一个组件可以是可变参数：record R(int... xs) {}
 *   同样要注意「浅不可变」：xs 是数组，外部可改内容，建议做防御性拷贝。
 *
 * 【演示文件】
 *     Record21_VarargsComponent.java —— 直接运行 main
 */
public class Record21_VarargsComponent {

    record Sum(int... nums) {
        public Sum {
            nums = nums.clone();                          // 防御性拷贝
        }

        int total() {
            int s = 0;
            for (int n : nums) s += n;
            return s;
        }
    }

    public static void main(String[] args) {
        System.out.println("========== Record 21：可变参数组件 ==========");
        Sum s = new Sum(1, 2, 3, 4);
        System.out.println("组件个数 = " + s.nums().length);
        System.out.println("求和 = " + s.total());
        System.out.println("toString = " + s);            // 数组以 [I@... 形式显示

        // ========== Record 21：可变参数组件 ==========
        // 组件个数 = 4
        // 求和 = 10
        // toString = Sum[nums=[I@6f496d9f]
    }
}
