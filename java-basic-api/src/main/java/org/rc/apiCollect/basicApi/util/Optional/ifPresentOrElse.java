package org.rc.apiCollect.basicApi.util.Optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * Optional.ifPresentOrElse(Consumer, Runnable) —— 有值/无值双分支处理（JDK 9）
 * ============================================================================
 * 【方法签名】
 *   public void ifPresentOrElse(Consumer&lt;? super T&gt; action, Runnable emptyAction)
 * 【引入版本】 JDK 9
 *
 * 【核心作用】
 * 一次性给出"有值怎么做、没值怎么做"两个分支，语义完整，
 * 替代 Java 8 中 if (opt.isPresent()) {...} else {...} 的写法。
 *
 * 【JDK 17 源码】
 *   public void ifPresentOrElse(Consumer&lt;? super T&gt; action, Runnable emptyAction) {
 *       if (value != null) {
 *           action.accept(value);
 *       } else {
 *           emptyAction.run();
 *       }
 *   }
 *   -> 哪一个分支被走到，才对对应回调做空检查；因此：
 *      · 有值且 action 为 null -> NPE；
 *      · 空值且 emptyAction 为 null -> NPE。
 *
 * 【参数】
 *  action      —— 有值时的消费动作，接收 T，无返回值
 *  emptyAction —— 无值时的动作，Runnable 无参无返回值
 * 【返回】 void
 * 【异常】 NullPointerException —— 被执行的那个分支的回调为 null 时
 *
 * 【使用场景】
 *  1. 查询结果有值就更新 UI，没值就显示空状态提示；
 *  2. 缓存命中/未命中的双分支逻辑；
 *  3. 替代冗长的 if-else 模板代码。
 *
 * 【易错点】
 *  1. 第二个参数是 Runnable（无参），不是 Consumer，不能拿到值；
 *  2. 两个回调都是 void，处理结果要带给外部需用 AtomicReference 或容器对象；
 *  3. Java 8 不可用，需 Java 9+；
 *  4. 如果只是"有值才处理"，用 ifPresent() 即可，不必硬塞一个空分支。
 *
 * 【相关 API】 ifPresent() / isPresent() / orElseGet()
 * ============================================================================
 */
public class ifPresentOrElse {

    public static void main(String[] args) {
        // ① 有值分支
        Optional<String> present = Optional.of("张三");
        present.ifPresentOrElse(
                name -> System.out.println("有值，欢迎: " + name),
                () -> System.out.println("无值，显示游客"));
        // 输出：有值，欢迎: 张三

        // ② 空值分支
        Optional<String> empty = Optional.empty();
        empty.ifPresentOrElse(
                name -> System.out.println("有值，欢迎: " + name),
                () -> System.out.println("无值，显示游客"));
        // 输出：无值，显示游客

        // ③ 把处理结果带到外部（lambda 需 effectively final 的容器）
        AtomicReference<String> display = new AtomicReference<>();
        Optional.ofNullable((String) null).ifPresentOrElse(
                display::set,
                () -> display.set("匿名用户"));
        System.out.println("最终显示: " + display.get());        // 匿名用户

        // ④ 对比 Java 8 老写法
        String oldWay;
        if (present.isPresent()) {
            oldWay = present.get();
        } else {
            oldWay = "匿名用户";
        }
        System.out.println("老写法结果: " + oldWay);
    }

    @Test
    public void testIfPresentOrElse() {
        AtomicReference<String> result = new AtomicReference<>();
        Optional.of("a").ifPresentOrElse(result::set, () -> result.set("empty"));
        assertEquals("a", result.get());

        Optional.<String>empty().ifPresentOrElse(result::set, () -> result.set("empty"));
        assertEquals("empty", result.get());

        assertThrows(NullPointerException.class, () -> Optional.of("a").ifPresentOrElse(null, () -> {}));
        assertThrows(NullPointerException.class, () -> Optional.empty().ifPresentOrElse(v -> {}, null));
    }
}
