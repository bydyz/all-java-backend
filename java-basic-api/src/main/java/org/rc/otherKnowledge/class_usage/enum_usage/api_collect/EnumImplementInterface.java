package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：枚举实现接口。
 *
 * 枚举不能继承其他类（已隐式继承 java.lang.Enum），但可以实现一个或多个接口。
 * 可以统一实现，也可以让每个常量用常量体各自实现。
 */
public class EnumImplementInterface {

    interface Describable {
        String describe();
    }

    enum PayType implements Describable {
        // 每个常量用常量体各自实现接口方法
        ALIPAY("支付宝") {
            @Override
            public String describe() {
                return "第三方支付-支付宝";
            }
        },
        BANK("银行卡") {
            @Override
            public String describe() {
                return "银行渠道";
            }
        };

        private final String label;

        PayType(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    // 统一实现接口的示例
    enum Direction implements Runnable {
        UP, DOWN;

        @Override
        public void run() {
            System.out.println(this + " 方向移动");
        }
    }

    public static void main(String[] args) {
        Describable d = PayType.ALIPAY; // 多态：枚举向上转型为接口
        System.out.println(d.describe()); // 第三方支付-支付宝
        System.out.println(PayType.BANK.describe()); // 银行渠道

        Direction.UP.run(); // UP 方向移动
    }
}


/*
 * ===== 运行结果 =====
 * 第三方支付-支付宝
 * 银行渠道
 * UP 方向移动
 */
