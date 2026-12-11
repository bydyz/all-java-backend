package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.util.Random;

/**
 * 知识点：随机验证码（从字符池中按下标随机取字符拼接）
 */
public class RandomCode {
    public static String randomCode(int len) {
        String pool = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append(pool.charAt(random.nextInt(pool.length())));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("6位验证码: " + randomCode(6)); // 例如 "K7XQ2M"

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 6位验证码: 6RN9LT
         */
    }
}
