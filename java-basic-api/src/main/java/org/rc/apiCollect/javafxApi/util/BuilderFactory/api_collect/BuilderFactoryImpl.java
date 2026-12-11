package org.rc.apiCollect.javafxApi.util.BuilderFactory.api_collect;

import javafx.util.Builder;
import javafx.util.BuilderFactory;

/**
 * 知识点：BuilderFactory 的实现 —— 按类型返回对应 Builder
 *
 * BuilderFactory 只有一个方法 getBuilder(Class<?>)，
 * 根据传入类型返回对应构建器；不支持的类型返回 null。
 */
public class BuilderFactoryImpl {
    public static void main(String[] args) {
        BuilderFactory factory = new PersonBuilderFactory();

        Builder<?> personBuilder = factory.getBuilder(Person.class);
        if (personBuilder != null) {
            Object obj = personBuilder.build();
            System.out.println("构建出: " + obj);
        }

        Builder<?> unsupported = factory.getBuilder(String.class);
        System.out.println("String 类型是否有 Builder: " + (unsupported != null));

        /* ===== 运行结果 =====
         * 构建出: Person{name='默认', age=20}
         * String 类型是否有 Builder: false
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

    static class PersonBuilderFactory implements BuilderFactory {
        @Override
        public Builder<?> getBuilder(Class<?> type) {
            if (type == Person.class) {
                return () -> new Person("默认", 20); // lambda 实现 Builder<Person>
            }
            return null;
        }
    }
}
