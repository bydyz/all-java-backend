package org.rc.otherKnowledge.collectionFramework_usage.iterator_usage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/**
 * Iterator 常用用法：遍历集合，并在遍历过程中安全地删除符合条件的元素。
 */
public class demo001 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("Java", "Python", "C++", "Go", "Rust"));

        // ① 标准遍历模板：hasNext() 判断是否还有元素，next() 取出并移动游标
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String lang = it.next();
            System.out.println(lang);
        }

        // ② 常用场景：边遍历边删除，只能用迭代器自身的 remove()
        //    若改为 list.remove(...) 会触发 ConcurrentModificationException（fail-fast）
        //    注意：remove() 必须紧跟 next() 调用，且一次 next() 后只能调用一次
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String lang = it2.next();
            if (lang.length() <= 2) {   // 删除名字长度不超过 2 的元素（C++、Go）
                it2.remove();
            }
        }
        System.out.println("删除后：" + list);   // [Java, Python, Rust]
    }
}
