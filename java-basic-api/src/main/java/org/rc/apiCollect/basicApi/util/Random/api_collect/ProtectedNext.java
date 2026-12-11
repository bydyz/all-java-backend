package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：protected int next(int bits) —— 覆写自定义随机源
 *
 * Random 内部所有 nextXxx() 最终都依赖该 protected 方法产生指定位数的随机位。
 * 通过继承并覆写它，可实现自定义/可复现的随机算法。外部无法直接调用。
 */
public class ProtectedNext {

    /** 自定义随机源：简单演示，实际应替换为自己的算法，返回 [0, 2^bits) */
    static class MyRandom extends Random {
        @Override
        protected int next(int bits) {
            // 这里调用父类实现仅作演示；真实场景可换成任意位生成算法
            return super.next(bits);
        }
    }

    public static void main(String[] args) {
        MyRandom r = new MyRandom();
        System.out.println("自定义源 nextInt(100): " + r.nextInt(100));
        System.out.println("自定义源 nextDouble(): " + r.nextDouble());

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 自定义源 nextInt(100): 15
         * 自定义源 nextDouble(): 0.8778032399904437
         */
    }
}
