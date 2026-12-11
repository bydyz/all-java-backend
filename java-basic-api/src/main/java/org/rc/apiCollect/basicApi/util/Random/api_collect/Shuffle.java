package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 知识点：洗牌 —— Collections.shuffle(list, Random)
 *
 * 通过传入 Random 实例控制随机源，顺序被打乱；固定种子可复现洗牌结果。
 */
public class Shuffle {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5));

        Collections.shuffle(list, new java.util.Random(20));
        System.out.println("洗牌后: " + list);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 洗牌后: [5, 2, 1, 3, 4]
         */
    }
}
