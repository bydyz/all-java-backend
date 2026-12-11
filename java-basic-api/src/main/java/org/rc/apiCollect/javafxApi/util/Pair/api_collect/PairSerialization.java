package org.rc.apiCollect.javafxApi.util.Pair.api_collect;

import javafx.util.Pair;

import java.io.*;

/**
 * 知识点：Pair 实现 Serializable —— 对象序列化
 *
 * Pair 实现了 java.io.Serializable，只要 K、V 也可序列化，
 * 就可以 Pair 整体写入流再读回。
 */
public class PairSerialization {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        Pair<String, Integer> original = new Pair<>("score", 100);

        // 序列化到字节数组
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(original);
        }

        // 反序列化
        try (ObjectInputStream ois = new ObjectInputStream(
                new ByteArrayInputStream(bos.toByteArray()))) {
            Pair<String, Integer> restored = (Pair<String, Integer>) ois.readObject();
            System.out.println("恢复的 key   = " + restored.getKey());
            System.out.println("恢复的 value = " + restored.getValue());
            System.out.println("与原对象相等 = " + restored.equals(original));
        }

        /* ===== 运行结果 =====
         * 恢复的 key   = score
         * 恢复的 value = 100
         * 与原对象相等 = true
         */
    }
}
