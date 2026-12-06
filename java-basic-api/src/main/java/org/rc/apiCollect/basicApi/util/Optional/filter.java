package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.filter(Predicate) —— 按条件保留值，不满足就变成空容器
 * ============================================================================
 * 【方法签名】 public Optional&lt;T&gt; filter(Predicate&lt;? super T&gt; predicate)
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 对容器中的值做条件判断：有值且条件为 true -> 返回原 Optional；
 * 有值但条件为 false -> 返回 empty()；本来就是空 -> 直接返回 this（仍为空）。
 * 常用于在链式调用中做"守门员"。
 *
 * 【JDK 17 源码】
 *   public Optional&lt;T&gt; filter(Predicate&lt;? super T&gt; predicate) {
 *       Objects.requireNonNull(predicate);       // 无论容器是否为空都会检查
 *       if (!isPresent()) {
 *           return this;
 *       } else {
 *           return predicate.test(value) ? this : empty();
 *       }
 *   }
 *   -> 空容器时 predicate 不会被调用，但 predicate 本身为 null 仍会立刻 NPE。
 *
 * 【参数】 predicate —— 判断条件，返回 true 表示保留
 * 【返回】 满足条件的原 Optional，否则空 Optional
 * 【异常】 NullPointerException —— predicate 为 null 时（即使容器为空）
 *
 * 【使用场景】
 *  1. 校验后再处理：findFirst().filter(u -&gt; u.getAge() &gt;= 18)；
 *  2. 链式过滤多个条件：filter(...).filter(...)；
 *  3. 与 map 组合：先过滤类型/范围，再映射成另一种值。
 *
 * 【易错点】
 *  1. filter 返回 false 时值被"丢弃"，后续链路无法再取回原值；
 *  2. predicate 应该是纯判断，不要在里面做修改外部状态等副作用；
 *  3. 它不会抛"校验失败"异常，只会静默变成 empty —— 需要报错场景请用
 *     orElseThrow 或 ifPresentOrElse 配合处理；
 *  4. filter 里的 null 不会传给 predicate（空容器直接短路）。
 *
 * 【相关 API】 map() / flatMap() / isPresent() / orElseThrow()
 * ============================================================================
 */
public class filter {

    public static void main(String[] args) {
        // ① 条件成立：保留原 Optional
        Optional<String> opt = Optional.of("hello");
        Optional<String> kept = opt.filter(s -> s.length() > 3);
        System.out.println("保留结果: " + kept);                  // Optional[hello]

        // ② 条件不成立：变成空容器
        Optional<String> dropped = opt.filter(s -> s.length() > 10);
        System.out.println("过滤掉: " + dropped);                 // Optional.empty

        // ③ 空容器：直接返回，predicate 不执行
        Optional<String> empty = Optional.empty();
        System.out.println("空容器过滤后: " + empty.filter(s -> {
            System.out.println("这行不会输出");
            return true;
        }));

        // ④ 链式过滤 + map：只处理成年用户
        Optional<String> adultName = Optional.of("张三")
                .filter(name -> name.length() >= 2)
                .filter(name -> !name.isBlank())
                .map(name -> "用户: " + name);
        System.out.println("链式结果: " + adultName);            // Optional[用户: 张三]

        // ⑤ 与 orElse 配合，把"过滤失败"转成默认值
        String result = Optional.of("a").filter(s -> s.length() > 1).orElse("太短");
        System.out.println("兜底结果: " + result);               // 太短

        // ⑥ predicate 为 null：即使空容器也会抛 NPE
        try {
            Optional.empty().filter(null);
        } catch (NullPointerException e) {
            System.out.println("filter(null) 抛出: NullPointerException");
        }
    }

    @Test
    public void testFilter() {
        assertEquals("hello", Optional.of("hello").filter(s -> s.length() > 3).get());
        assertTrue(Optional.of("a").filter(s -> s.length() > 3).isEmpty());
        assertTrue(Optional.empty().filter(s -> true).isEmpty());
        assertThrows(NullPointerException.class, () -> Optional.empty().filter(null));
    }
}
