package org.rc.apiCollect.javafxApi.util.Builder.api_collect;

import javafx.util.Builder;

/**
 * 知识点：Builder 接口的实现 —— 分步骤构建对象
 *
 * Builder<T> 只有一个方法 T build()。这里实现一个 PersonBuilder，
 * 演示流式链式调用：name().age().build()。
 */
public class BuilderImpl {
    public static void main(String[] args) {
        Person p = new PersonBuilder()
                .name("张三")
                .age(18)
                .build();

        System.out.println("构建结果: " + p);
        System.out.println("name = " + p.name + ", age = " + p.age);

        /* ===== 运行结果 =====
         * 构建结果: Person{name='张三', age=18}
         * name = 张三, age = 18
         */
    }

    static class Person {
        final String name;
        final int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }

    static class PersonBuilder implements Builder<Person> {
        private String name;
        private int age;

        public PersonBuilder name(String name) { this.name = name; return this; }
        public PersonBuilder age(int age) { this.age = age; return this; }

        @Override
        public Person build() {
            return new Person(name, age);
        }
    }
}
