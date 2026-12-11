package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：toString() —— Enum 中不是 final，默认返回 name()，可重写为展示文案。
 *
 * 注意：重写 toString() 后，valueOf() 仍然只认 name()，二者并不对称。
 * 需要按展示名反查时必须自行实现。
 */
public class ToStringMethod {

    enum Color {
        RED("红色"),
        GREEN("绿色");

        private final String label;

        Color(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    public static void main(String[] args) {
        System.out.println(Color.RED);            // 红色（调用重写后的 toString）
        System.out.println(Color.RED.name());     // RED（name 不受影响）

        // valueOf 只认常量名
        System.out.println(Color.valueOf("RED")); // 红色

        // 按展示名解析会失败
        try {
            Color.valueOf("红色");
        } catch (IllegalArgumentException e) {
            System.out.println("按展示名解析失败 -> " + e.getMessage());
        }
    }
}


/*
 * ===== 运行结果 =====
 * 红色
 * RED
 * 红色
 * 按展示名解析失败 -> No enum constant org.rc.otherKnowledge.class_usage.enum_usage.api_collect.ToStringMethod.Color.红色
 */
