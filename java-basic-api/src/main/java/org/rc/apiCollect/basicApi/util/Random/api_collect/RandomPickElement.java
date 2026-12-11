package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.List;
import java.util.Random;

/**
 * 知识点：从数组 / 集合中随机取一个元素
 *
 * 核心：用 nextInt(size) 生成合法下标。
 */
public class RandomPickElement {
    public static void main(String[] args) {
        Random random = new Random();

        // 数组
        String[] names = {"张三", "李四", "王五", "赵六"};
        String pick = names[random.nextInt(names.length)];
        System.out.println("数组随机元素: " + pick);

        // 集合
        List<Integer> list = List.of(10, 20, 30, 40, 50);
        int picked = list.get(random.nextInt(list.size()));
        System.out.println("集合随机元素: " + picked);

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 数组随机元素: 李四
         * 集合随机元素: 50
         */
    }
}
