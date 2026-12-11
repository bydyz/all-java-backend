package org.rc.apiCollect.basicApi.util.Random.api_collect;

import java.math.BigInteger;
import java.security.SecureRandom;

/**
 * 知识点：安全随机（SecureRandom）生成令牌/密码
 *
 * Random 是线性同余伪随机、种子可预测，不能用于密码/令牌/盐值。
 * 安全场景改用 SecureRandom（系统熵源），性能较慢。
 */
public class SecureRandomPassword {
    public static void main(String[] args) {
        SecureRandom sr = new SecureRandom();

        byte[] token = new byte[16];
        sr.nextBytes(token);                                   // 加密强度随机字节
        String hex = new BigInteger(1, token).toString(16);
        System.out.println("随机令牌(hex): " + hex);

        // 也支持类似 Random 的取范围方法
        System.out.println("SecureRandom nextInt(100): " + sr.nextInt(100));

        /* ===== 运行结果（示例，每次运行随机值可能不同）=====
         * 随机令牌(hex): a75261359eb9510daa26ecf6786b7f7a
         * SecureRandom nextInt(100): 47
         */
    }
}
