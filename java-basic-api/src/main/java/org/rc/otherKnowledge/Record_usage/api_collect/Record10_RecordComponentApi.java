package org.rc.otherKnowledge.Record_usage.api_collect;

import java.lang.reflect.AnnotatedType;
import java.lang.reflect.Method;
import java.lang.reflect.RecordComponent;
import java.lang.reflect.Type;
import java.util.List;

/**
 * ============================================================================
 * Record 知识点 10：RecordComponent 的 API（总述仅演示了 3 个，此处补全）
 * ============================================================================
 *
 * RecordComponent 是 java.lang.reflect 下的类，代表 record 的一个组件。
 * 常用方法：
 *   - String getName()              组件名
 *   - Class<?> getType()            组件的运行时 Class
 *   - Type getGenericType()         组件的泛型 Type（含泛型信息）—— 总述未演示
 *   - Method getAccessor()          对应的访问器方法 —— 总述未演示其细节
 *   - AnnotatedType getAnnotatedType()  带注解的类型 —— 总述未演示
 *   - String toString()             描述性字符串 —— 总述未演示
 *
 * 另外，RecordComponent 实现了 AnnotatedElement，因此有
 * getAnnotations()/getDeclaredAnnotations()/getAnnotation(Class) 等注解 API。
 *
 * 【演示文件】
 *     Record10_RecordComponentApi.java —— 直接运行 main
 */
public class Record10_RecordComponentApi {

    record Box<T>(String label, List<T> items, int count) {}

    public static void main(String[] args) {
        System.out.println("========== Record 10：RecordComponent API ==========");
        RecordComponent[] comps = Box.class.getRecordComponents();
        for (RecordComponent rc : comps) {
            System.out.println("--- 组件 ---");
            System.out.println("  getName()          = " + rc.getName());
            System.out.println("  getType()          = " + rc.getType().getTypeName());
            Type gt = rc.getGenericType();
            System.out.println("  getGenericType()   = " + gt.getTypeName());
            Method accessor = rc.getAccessor();
            System.out.println("  getAccessor()      = " + accessor.getName()
                    + "() , 返回类型 " + accessor.getReturnType().getSimpleName());
            AnnotatedType at = rc.getAnnotatedType();
            System.out.println("  getAnnotatedType() = " + at.getType().getTypeName());
            System.out.println("  toString()         = " + rc);
        }

        // ========== Record 10：RecordComponent API ==========
        // --- 组件 ---
        //   getName()          = label
        //   getType()          = java.lang.String
        //   getGenericType()   = java.lang.String
        //   getAccessor()      = label() , 返回类型 String
        //   getAnnotatedType() = java.lang.String
        //   toString()         = java.lang.String label
        // --- 组件 ---
        //   getName()          = items
        //   getType()          = java.util.List
        //   getGenericType()   = java.util.List<T>
        //   getAccessor()      = items() , 返回类型 List
        //   getAnnotatedType() = java.util.List<T>
        //   toString()         = java.util.List items
        // --- 组件 ---
        //   getName()          = count
        //   getType()          = int
        //   getGenericType()   = int
        //   getAccessor()      = count() , 返回类型 int
        //   getAnnotatedType() = int
        //   toString()         = int count
    }
}
