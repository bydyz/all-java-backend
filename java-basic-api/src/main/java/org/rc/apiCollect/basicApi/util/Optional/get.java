package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.get() —— 取出容器中的值（空容器会抛异常）
 * ============================================================================
 * 【方法签名】 public T get()
 * 【引入版本】 JDK 1.8
 *
 * 【核心作用】
 * 返回 Optional 中包装的值。若容器为空则抛出 NoSuchElementException("No value present")。
 * 这是"最原始"的取值方式，官方在 JDK 10 之后更推荐用 orElseThrow()。
 *
 * 【JDK 17 源码】
 *   public T get() {
 *       if (value == null) {
 *           throw new NoSuchElementException("No value present");
 *       }
 *       return value;
 *   }
 *
 * 【参数】 无
 * 【返回】 容器中的非 null 值
 * 【异常】 NoSuchElementException —— 容器为空时
 *
 * 【使用场景】
 *  1. 已通过 isPresent() 确认有值后的取值（但更推荐用 ifPresent / orElse）；
 *  2. 明确知道一定有值的内部逻辑，例如 stream().findFirst() 后自行断言；
 *  3. 单元测试中验证取值结果。
 *
 * 【经典反模式】
 *   if (opt.isPresent()) {           // 先判断
 *       return opt.get();            // 再 get —— 等价于直接 orElse(default)
 *   } else {
 *       return default;
 *   }
 *   -> 应改成 return opt.orElse(default);
 *
 * 【易错点】
 *  1. 不做任何判断直接 get()，等于把 NPE 换成了 NoSuchElementException，
 *     并没有真正解决"值可能不存在"的问题；
 *  2. get() 不能抛自定义异常；需要自定义异常请用 orElseThrow(Supplier)；
 *  3. JDK 10+ 的无参 orElseThrow() 与 get() 行为完全一致，语义更清晰。
 *
 * 【相关 API】 orElse() / orElseGet() / orElseThrow() / isPresent()
 * ============================================================================
 */
public class get {

    public static void main(String[] args) {
        // ① 有值时正常取出
        Optional<String> opt = Optional.of("hello");
        System.out.println("取出: " + opt.get());                // hello

        // ② 空容器时抛出 NoSuchElementException
        Optional<String> emptyOpt = Optional.empty();
        try {
            String value = emptyOpt.get();
            System.out.println("这行永远不会执行: " + value);
        } catch (NoSuchElementException e) {
            System.out.println("空容器 get() 抛出: " + e.getClass().getSimpleName()
                    + "，消息: " + e.getMessage());
        }

        // ③ 先判断再 get（可用，但不如 orElse 简洁）
        if (opt.isPresent()) {
            System.out.println("判断后取值: " + opt.get());
        }

        // ④ 推荐写法：直接用 orElse / orElseGet / orElseThrow
        System.out.println("orElse 兜底: " + emptyOpt.orElse("默认值"));
        try {
            emptyOpt.orElseThrow(IllegalStateException::new);
        } catch (IllegalStateException e) {
            System.out.println("orElseThrow 抛出自定义异常: " + e.getClass().getSimpleName());
        }
    }

    @Test
    public void testGet() {
        assertEquals("hello", Optional.of("hello").get());
        assertThrows(NoSuchElementException.class, () -> Optional.empty().get());
    }
}
