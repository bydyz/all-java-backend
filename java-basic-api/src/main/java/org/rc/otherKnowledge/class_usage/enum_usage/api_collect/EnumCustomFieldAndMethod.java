package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.util.HashMap;
import java.util.Map;

/**
 * 知识点：自定义字段、构造器与方法（以"业务码反查"为例）。
 *
 * 枚举本质上是类，可以声明字段、构造器（必须是 private）、普通方法、静态方法。
 * 典型用法：为每个常量绑定业务 code/desc，并提供 fromCode() 反查，
 * 避免用 ordinal() 做业务编号。
 */
public class EnumCustomFieldAndMethod {

    enum OrderStatus {
        CREATED(1, "已创建"),
        PAID(2, "已支付"),
        DELIVERED(3, "已签收"),
        CANCELLED(5, "已取消");

        private final int code;
        private final String desc;

        OrderStatus(int code, String desc) {
            this.code = code;
            this.desc = desc;
        }

        public int getCode() {
            return code;
        }

        public String getDesc() {
            return desc;
        }

        /** 方式一：遍历 values() 线性查找（常量少时够用） */
        public static OrderStatus fromCode(int code) {
            for (OrderStatus s : OrderStatus.values()) {
                if (s.code == code) {
                    return s;
                }
            }
            throw new IllegalArgumentException("未知状态码: " + code);
        }

        /** 方式二：静态 Map 缓存，O(1) 查找（常量多时推荐） */
        private static final Map<Integer, OrderStatus> CODE_MAP = new HashMap<>();
        static {
            for (OrderStatus s : OrderStatus.values()) {
                CODE_MAP.put(s.code, s);
            }
        }

        public static OrderStatus fromCodeFast(int code) {
            OrderStatus s = CODE_MAP.get(code);
            if (s == null) {
                throw new IllegalArgumentException("未知状态码: " + code);
            }
            return s;
        }
    }

    public static void main(String[] args) {
        OrderStatus s = OrderStatus.fromCode(2);
        System.out.println(s + " -> code=" + s.getCode() + ", desc=" + s.getDesc());
        System.out.println(OrderStatus.fromCodeFast(5)); // CANCELLED
    }
}


/*
 * ===== 运行结果 =====
 * PAID -> code=2, desc=已支付
 * CANCELLED
 */
