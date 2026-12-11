package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Arrays;
import java.util.Random;

/**
 * 知识点：nextBytes(byte[] bytes) —— 用随机字节填充数组
 *
 * 常用于生成 token/盐值的字节来源（安全场景应改用 SecureRandom）。
 */
public class NextBytes {
    public static void main(String[] args) {
        Random random = new Random(9);

        byte[] bytes = new byte[8];
        random.nextBytes(bytes);
        System.out.println(Arrays.toString(bytes));

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * [11, -34, -21, -70, -40, -7, -78, 64]
         */
    }
}
