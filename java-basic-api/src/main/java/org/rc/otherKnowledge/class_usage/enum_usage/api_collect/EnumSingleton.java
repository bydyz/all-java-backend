package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

/**
 * 知识点：用枚举实现单例 —— 文档原文在"注意事项"中提及但未给出示例。
 *
 * 这是《Effective Java》推荐的单例最佳实现方式：
 *  - 构造器私有且 JVM 保证只初始化一次 → 天然线程安全、防反射调用构造器；
 *  - 枚举序列化只写 name，反序列化按 name 找回实例 → 天然防反序列化破坏；
 *  - clone() 被 Enum 禁止 → 天然防克隆。
 *
 * 对比：双重检查锁/静态内部类单例都需要额外处理反射和序列化。
 */
public class EnumSingleton {

    enum Singleton {
        INSTANCE;

        private int counter = 0;

        public void increment() {
            counter++;
        }

        public int getCounter() {
            return counter;
        }

        // 单例 encapsulates 业务逻辑
        public String doWork(String task) {
            increment();
            return "[" + counter + "] 处理完成: " + task;
        }
    }

    public static void main(String[] args) {
        Singleton a = Singleton.INSTANCE;
        Singleton b = Singleton.INSTANCE;
        System.out.println("是同一实例? " + (a == b)); // true

        System.out.println(a.doWork("任务A"));
        System.out.println(b.doWork("任务B")); // 计数器在两处调用间共享
        System.out.println("最终计数 : " + Singleton.INSTANCE.getCounter()); // 2
    }
}


/*
 * ===== 运行结果 =====
 * 是同一实例? true
 * [1] 处理完成: 任务A
 * [2] 处理完成: 任务B
 * 最终计数 : 2
 */
