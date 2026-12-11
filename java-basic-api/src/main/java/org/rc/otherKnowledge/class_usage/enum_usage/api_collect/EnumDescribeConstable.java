package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.lang.constant.ConstantDesc;
import java.util.Optional;

/**
 * 知识点：describeConstable() —— Java 12 新增，文档原文完全未覆盖。
 *
 * Enum 实现了 java.lang.constant.Constable 接口，此方法返回一个 Optional<EnumDesc<E>>，
 * EnumDesc 是可在常量池中被描述的"符号化常量描述符"，
 * 主要用于动态常量 API（如 MethodHandle/ConstantBootstraps、条件注解等底层场景）。
 * 由于枚举常量是编译期常量，因此总是返回非空 Optional。
 */
public class EnumDescribeConstable {

    enum Color {
        RED, GREEN
    }

    public static void main(String[] args) {
        Optional<Enum.EnumDesc<Color>> desc = Color.RED.describeConstable();

        // 枚举常量总能被描述，所以 present = true
        System.out.println("isPresent : " + desc.isPresent()); // true
        desc.ifPresent(d -> {
            System.out.println("描述符 : " + d);                 // Color.RED
            // EnumDesc 本身是一个 ConstantDesc（常量描述符）
            ConstantDesc cd = d;
            System.out.println("作为常量描述符 : " + cd);
            try {
                // 描述符可以解析回原来的枚举常量
                Color resolved = d.resolveConstantDesc(java.lang.invoke.MethodHandles.lookup());
                System.out.println("解析回常量 : " + resolved + " , == RED? " + (resolved == Color.RED));
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        });
    }
}


/*
 * ===== 运行结果 =====
 * isPresent : true
 * 描述符 : EnumDesc[EnumDescribeConstable$Color.RED]
 * 作为常量描述符 : EnumDesc[EnumDescribeConstable$Color.RED]
 * 解析回常量 : RED , == RED? true
 */
