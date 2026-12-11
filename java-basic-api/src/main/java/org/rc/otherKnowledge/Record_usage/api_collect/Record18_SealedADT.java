package org.rc.otherKnowledge.Record_usage.api_collect;

/**
 * ============================================================================
 * Record 知识点 18：record + sealed interface 组成代数数据类型（ADT）
 * ============================================================================
 *
 * 【要点】
 *   - sealed interface 用 permits 限定实现类；record 实现它作为不可变变体。
 *   - Java 17 中 instanceof 模式匹配已正式：obj instanceof Num n 可直接绑定变量。
 *   - switch 模式匹配（case Num(int v)）在 Java 17 是预览特性，需要 --enable-preview；
 *     本文件为兼容默认 Java 17 编译，采用 instanceof 模式匹配演示。
 *
 * 【演示文件】
 *     Record18_SealedADT.java —— 直接运行 main
 */
public class Record18_SealedADT {

    sealed interface Expr permits Num, Add, Mul {}
    record Num(int v) implements Expr {}
    record Add(Expr l, Expr r) implements Expr {}
    record Mul(Expr l, Expr r) implements Expr {}

    static int eval(Expr e) {
        if (e instanceof Num n) {
            return n.v();
        } else if (e instanceof Add a) {
            return eval(a.l()) + eval(a.r());
        } else if (e instanceof Mul m) {
            return eval(m.l()) * eval(m.r());
        }
        throw new IllegalStateException("未知表达式: " + e);
    }

    public static void main(String[] args) {
        System.out.println("========== Record 18：sealed + record ADT ==========");
        // (1 + 2) * 3 = 9
        Expr expr = new Mul(new Add(new Num(1), new Num(2)), new Num(3));
        System.out.println("表达式 = " + expr);
        System.out.println("求值结果 = " + eval(expr));
        System.out.println("Expr 是否 sealed = " + Expr.class.isSealed());

        // ========== Record 18：sealed + record ADT ==========
        // 表达式 = Mul[l=Add[l=Num[v=1], r=Num[v=2]], r=Num[v=3]]
        // 求值结果 = 9
        // Expr 是否 sealed = true
    }
}
