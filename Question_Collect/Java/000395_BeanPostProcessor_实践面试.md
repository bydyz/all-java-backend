# BeanPostProcessor · 最佳实践、坑点与面试追问

> **难度定位**：精通 ｜ **所属主题**：BeanPostProcessor ｜ **层次 5/5**：最佳实践、坑点与面试追问
> **前置知识**：七、Spring 核心 IoC 相关内容 ｜ **对应地图**：`README.md` 编号 000395

---

## 0. 一句话总结

> BeanPostProcessor的核心在于：**Bean后置处理器**。掌握它需要从「最佳实践、坑点与面试追问」这一角度深入理解，
> 并能够结合代码示例说明其最佳实践、常见坑点与排查与优化。

---

## 1. 本篇学习目标

学完本篇，你应当能够：

1. 用自己的话说明 **BeanPostProcessor** 在「最佳实践、坑点与面试追问」维度的核心结论；
2. 理解并复述以下 6 个关键要点；
3. 结合代码示例，说清楚它的最佳实践和常见坑点；
4. 在面试中遇到相关问题，能按结构化思路作答。

**关键要点一览**：

1. Bean后置处理器
2. 在初始化前后执行
3. postProcessBeforeInitialization
4. postProcessAfterInitialization
5. AOP代理在此生成
6. Spring扩展点核心

---

## 2. 核心要点详解

### 2.1 Bean后置处理器

**核心结论**：Bean后置处理器。

在「最佳实践、坑点与面试追问」这个层次上，我们重点看它的 **最佳实践**。理解 BeanPostProcessor 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，Bean后置处理器，这是认识 BeanPostProcessor 的出发点。
- 从最佳实践看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，BeanPostProcessor 通常与相邻主题配合使用，共同解决七、Spring 核心 IoC中的一类问题。
- 容易忽略的一点是：Bean后置处理器 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「Bean后置处理器」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「Bean后置处理器」重要？
- 答：因为它直接决定了 BeanPostProcessor 在最佳实践上的表现，是理解该知识点的核心。
- 问：「Bean后置处理器」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「Bean后置处理器」与 常见坑点 联系起来思考，能帮助你从多个角度掌握 BeanPostProcessor。


### 2.2 在初始化前后执行

**核心结论**：在初始化前后执行。

在「最佳实践、坑点与面试追问」这个层次上，我们重点看它的 **常见坑点**。理解 BeanPostProcessor 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，在初始化前后执行，这是认识 BeanPostProcessor 的出发点。
- 从常见坑点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，BeanPostProcessor 通常与相邻主题配合使用，共同解决七、Spring 核心 IoC中的一类问题。
- 容易忽略的一点是：在初始化前后执行 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「在初始化前后执行」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「在初始化前后执行」重要？
- 答：因为它直接决定了 BeanPostProcessor 在常见坑点上的表现，是理解该知识点的核心。
- 问：「在初始化前后执行」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「在初始化前后执行」与 排查与优化 联系起来思考，能帮助你从多个角度掌握 BeanPostProcessor。


### 2.3 postProcessBeforeInitialization

**核心结论**：postProcessBeforeInitialization。

在「最佳实践、坑点与面试追问」这个层次上，我们重点看它的 **排查与优化**。理解 BeanPostProcessor 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，postProcessBeforeInitialization，这是认识 BeanPostProcessor 的出发点。
- 从排查与优化看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，BeanPostProcessor 通常与相邻主题配合使用，共同解决七、Spring 核心 IoC中的一类问题。
- 容易忽略的一点是：postProcessBeforeInitialization 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「postProcessBeforeInitialization」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「postProcessBeforeInitialization」重要？
- 答：因为它直接决定了 BeanPostProcessor 在排查与优化上的表现，是理解该知识点的核心。
- 问：「postProcessBeforeInitialization」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「postProcessBeforeInitialization」与 最佳实践 联系起来思考，能帮助你从多个角度掌握 BeanPostProcessor。


### 2.4 postProcessAfterInitialization

**核心结论**：postProcessAfterInitialization。

在「最佳实践、坑点与面试追问」这个层次上，我们重点看它的 **最佳实践**。理解 BeanPostProcessor 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，postProcessAfterInitialization，这是认识 BeanPostProcessor 的出发点。
- 从最佳实践看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，BeanPostProcessor 通常与相邻主题配合使用，共同解决七、Spring 核心 IoC中的一类问题。
- 容易忽略的一点是：postProcessAfterInitialization 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「postProcessAfterInitialization」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「postProcessAfterInitialization」重要？
- 答：因为它直接决定了 BeanPostProcessor 在最佳实践上的表现，是理解该知识点的核心。
- 问：「postProcessAfterInitialization」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「postProcessAfterInitialization」与 常见坑点 联系起来思考，能帮助你从多个角度掌握 BeanPostProcessor。


### 2.5 AOP代理在此生成

**核心结论**：AOP代理在此生成。

在「最佳实践、坑点与面试追问」这个层次上，我们重点看它的 **常见坑点**。理解 BeanPostProcessor 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，AOP代理在此生成，这是认识 BeanPostProcessor 的出发点。
- 从常见坑点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，BeanPostProcessor 通常与相邻主题配合使用，共同解决七、Spring 核心 IoC中的一类问题。
- 容易忽略的一点是：AOP代理在此生成 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「AOP代理在此生成」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「AOP代理在此生成」重要？
- 答：因为它直接决定了 BeanPostProcessor 在常见坑点上的表现，是理解该知识点的核心。
- 问：「AOP代理在此生成」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「AOP代理在此生成」与 排查与优化 联系起来思考，能帮助你从多个角度掌握 BeanPostProcessor。


### 2.6 Spring扩展点核心

**核心结论**：Spring扩展点核心。

在「最佳实践、坑点与面试追问」这个层次上，我们重点看它的 **排查与优化**。理解 BeanPostProcessor 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，Spring扩展点核心，这是认识 BeanPostProcessor 的出发点。
- 从排查与优化看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，BeanPostProcessor 通常与相邻主题配合使用，共同解决七、Spring 核心 IoC中的一类问题。
- 容易忽略的一点是：Spring扩展点核心 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「Spring扩展点核心」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「Spring扩展点核心」重要？
- 答：因为它直接决定了 BeanPostProcessor 在排查与优化上的表现，是理解该知识点的核心。
- 问：「Spring扩展点核心」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「Spring扩展点核心」与 最佳实践 联系起来思考，能帮助你从多个角度掌握 BeanPostProcessor。


---

## 3. 深度剖析：三个关键角度

### 3.1 最佳实践

围绕 **BeanPostProcessor** 的最佳实践，可以从以下几个层面理解：

1. **是什么**：Bean后置处理器。
2. **为什么**：在初始化前后执行 —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 BeanPostProcessor 在实际场景中如何体现。
4. **注意什么**：postProcessBeforeInitialization。

> 提示：把「最佳实践」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 七、Spring 核心 IoC 的知识体系中，BeanPostProcessor 的最佳实践不是孤立的。它既依赖于 Bean后置处理器 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「在初始化前后执行」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 BeanPostProcessor 的最佳实践与相邻概念混淆。关键区别在于：postProcessBeforeInitialization。抓住这一区别，就能在面试和实践中准确表达。


### 3.2 常见坑点

围绕 **BeanPostProcessor** 的常见坑点，可以从以下几个层面理解：

1. **是什么**：Bean后置处理器。
2. **为什么**：在初始化前后执行 —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 BeanPostProcessor 在实际场景中如何体现。
4. **注意什么**：postProcessBeforeInitialization。

> 提示：把「常见坑点」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 七、Spring 核心 IoC 的知识体系中，BeanPostProcessor 的常见坑点不是孤立的。它既依赖于 Bean后置处理器 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「在初始化前后执行」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 BeanPostProcessor 的常见坑点与相邻概念混淆。关键区别在于：postProcessBeforeInitialization。抓住这一区别，就能在面试和实践中准确表达。


### 3.3 排查与优化

围绕 **BeanPostProcessor** 的排查与优化，可以从以下几个层面理解：

1. **是什么**：Bean后置处理器。
2. **为什么**：在初始化前后执行 —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 BeanPostProcessor 在实际场景中如何体现。
4. **注意什么**：postProcessBeforeInitialization。

> 提示：把「排查与优化」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 七、Spring 核心 IoC 的知识体系中，BeanPostProcessor 的排查与优化不是孤立的。它既依赖于 Bean后置处理器 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「在初始化前后执行」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 BeanPostProcessor 的排查与优化与相邻概念混淆。关键区别在于：postProcessBeforeInitialization。抓住这一区别，就能在面试和实践中准确表达。


---

## 3A. 典型应用场景

**BeanPostProcessor** 在以下场景中经常被用到：

### 场景1：日常开发中的基础用法

- 背景：在七、Spring 核心 IoC相关开发中，这类场景十分常见。
- 做法：运用「Bean后置处理器」这一要点来处理。
- 关键：注意 最佳实践，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景2：复杂业务场景下的进阶应用

- 背景：在七、Spring 核心 IoC相关开发中，这类场景十分常见。
- 做法：运用「在初始化前后执行」这一要点来处理。
- 关键：注意 常见坑点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景3：性能优化与问题排查

- 背景：在七、Spring 核心 IoC相关开发中，这类场景十分常见。
- 做法：运用「postProcessBeforeInitialization」这一要点来处理。
- 关键：注意 排查与优化，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景4：面试中被重点考察的场景

- 背景：在七、Spring 核心 IoC相关开发中，这类场景十分常见。
- 做法：运用「postProcessAfterInitialization」这一要点来处理。
- 关键：注意 最佳实践，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

---

## 4. 代码示例

下面通过代码直观展示 **BeanPostProcessor**：

```java
// 场景：BeanPostProcessor
public class Demo {
    public static void main(String[] args) {
        System.out.println("演示：" + "BeanPostProcessor");
    }
}
```

**代码解读**：

- 上述示例围绕「BeanPostProcessor」展开，体现了 Bean后置处理器。
- 关注 最佳实践 相关的部分，这是本层次（最佳实践、坑点与面试追问）的重点。
- 建议亲手运行并修改代码，观察行为变化，加深理解。

---

## 5. 正例与反例对照

### ✅ 推荐做法

- 遵循「Bean后置处理器」的原理来使用 BeanPostProcessor。
- 结合 常见坑点 选择合适的使用方式。
- 在理解 在初始化前后执行 的基础上做设计决策。

### ❌ 常见错误

- 只记住表面用法，不理解「postProcessBeforeInitialization」背后的原因。
- 忽视 排查与优化，导致在不合适的场景误用。
- 脱离 七、Spring 核心 IoC 的整体语境孤立记忆，无法灵活运用。

---

## 6. 面试高频问答

### Q1：生产环境使用BeanPostProcessor有哪些最佳实践？

**答**：实践中应遵循：Bean后置处理器。同时在初始化前后执行。好的实践能避免线上问题。


### Q2：使用BeanPostProcessor最常见的坑是什么？

**答**：最常见的坑是忽视「postProcessBeforeInitialization」。此外要注意Bean后置处理器，否则容易出现隐蔽的 bug。


### Q3：面试中如何回答好BeanPostProcessor相关问题？

**答**：建议按'是什么→为什么→怎么做→有什么坑'的结构回答，并覆盖Bean后置处理器与在初始化前后执行等要点，展示系统性理解。


### Q4：BeanPostProcessor如何做性能优化？

**答**：优化方向包括postProcessBeforeInitialization以及在初始化前后执行。具体要结合监控数据定位瓶颈，避免过早优化。


---

## 7. 知识网络串联

**BeanPostProcessor** 不是孤立的知识点，它与以下内容相关联：

- **上游**：七、Spring 核心 IoC 的基础概念，是理解 BeanPostProcessor 的前提。
- **本主题**：Bean后置处理器。
- **下游**：更进阶的应用与面试追问，对应本主题的后续层次（编号 000396）。
- **横向**：同模块中的其他主题，与 BeanPostProcessor 共同构成完整知识体系。

把 BeanPostProcessor 放进这张网络中记忆，比孤立背诵更有效。

---

## 8. 巩固思考题

1. 请用一句话概括 BeanPostProcessor 的核心思想。
2. 在初始化前后执行 —— 这句话在实际代码中如何体现？
3. 如果场景中不满足「postProcessBeforeInitialization」的前提，会发生什么？
4. 尝试不看书，完整复述 BeanPostProcessor 在「最佳实践、坑点与面试追问」层次的全部要点。

---

## 9. 本篇章小结

- BeanPostProcessor的核心结论：Bean后置处理器。
- 本篇从「最佳实践、坑点与面试追问」层次展开，重点讲了最佳实践、常见坑点和排查与优化。
- 已掌握的标志：能结合代码说明 BeanPostProcessor 的行为，并能回答上述面试题。

- **下一步**：编号 000396，或回到 `README.md` 按顺序推进。

> 本文档基于主题知识库结构化整理，核心要点经过归纳；建议结合实战与官方文档持续深化。

---

## 10. 核心要点速记卡

下面把 **BeanPostProcessor** 的要点整理成速记卡，便于复习时快速回顾（对应层次：最佳实践、坑点与面试追问）。

### 卡片 1：Bean后置处理器

- **关键词**：Bean后置处理器
- **一句话**：BeanPostProcessor —— Bean后置处理器。
- **本层次视角**：从「最佳实践、坑点与面试追问」看，重点是 最佳实践。
- **记忆锚点**：记住「Bean后置处理器」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 常见坑点。
- **自测**：能否用 30 秒讲清楚「Bean后置处理器」？

### 卡片 2：在初始化前后执行

- **关键词**：在初始化前后执行
- **一句话**：BeanPostProcessor —— 在初始化前后执行。
- **本层次视角**：从「最佳实践、坑点与面试追问」看，重点是 常见坑点。
- **记忆锚点**：记住「在初始化前后执行」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 排查与优化。
- **自测**：能否用 30 秒讲清楚「在初始化前后执行」？

### 卡片 3：postProcessBeforeInitialization

- **关键词**：postProcessBeforeInitial
- **一句话**：BeanPostProcessor —— postProcessBeforeInitialization。
- **本层次视角**：从「最佳实践、坑点与面试追问」看，重点是 排查与优化。
- **记忆锚点**：记住「postProcessBeforeInitialization」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 最佳实践。
- **自测**：能否用 30 秒讲清楚「postProcessBeforeInitialization」？

### 卡片 4：postProcessAfterInitialization

- **关键词**：postProcessAfterInitiali
- **一句话**：BeanPostProcessor —— postProcessAfterInitialization。
- **本层次视角**：从「最佳实践、坑点与面试追问」看，重点是 最佳实践。
- **记忆锚点**：记住「postProcessAfterInitialization」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 常见坑点。
- **自测**：能否用 30 秒讲清楚「postProcessAfterInitialization」？

### 卡片 5：AOP代理在此生成

- **关键词**：AOP代理在此生成
- **一句话**：BeanPostProcessor —— AOP代理在此生成。
- **本层次视角**：从「最佳实践、坑点与面试追问」看，重点是 常见坑点。
- **记忆锚点**：记住「AOP代理在此生成」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 排查与优化。
- **自测**：能否用 30 秒讲清楚「AOP代理在此生成」？

### 卡片 6：Spring扩展点核心

- **关键词**：Spring扩展点核心
- **一句话**：BeanPostProcessor —— Spring扩展点核心。
- **本层次视角**：从「最佳实践、坑点与面试追问」看，重点是 排查与优化。
- **记忆锚点**：记住「Spring扩展点核心」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 最佳实践。
- **自测**：能否用 30 秒讲清楚「Spring扩展点核心」？

---

## 11. 综合自测与复盘

### 自测一：核心概念复述

> 题目：请完整复述 BeanPostProcessor 在「最佳实践、坑点与面试追问」层次的核心内容。

**参考答案要点**：

- Bean后置处理器
- 在初始化前后执行
- postProcessBeforeInitialization
- postProcessAfterInitialization
- AOP代理在此生成
- Spring扩展点核心

### 自测二：要点应用

> 题目：结合 最佳实践 说明 Bean后置处理器 在实际中的体现。

**答题思路**：先给出结论「Bean后置处理器」，
再从 常见坑点 角度展开，最后用代码示例佐证。

### 自测三：避坑分析

> 题目：使用 BeanPostProcessor 时有哪些常见误区？

**答题思路**：重点指出「postProcessBeforeInitialization」相关的误区，
并说明在 排查与优化 上应如何规避。

### 复盘清单

- [ ] 我已理解：Bean后置处理器
- [ ] 我已理解：在初始化前后执行
- [ ] 我已理解：postProcessBeforeInitialization
- [ ] 我已理解：postProcessAfterInitialization
- [ ] 我已理解：AOP代理在此生成
- [ ] 我已理解：Spring扩展点核心

完成以上自测，说明你已经掌握 BeanPostProcessor 的「最佳实践、坑点与面试追问」层次。

---

## 12. 分层讲解补充

### 补充 1：Bean后置处理器 的理解路径

1. **初识**：Bean后置处理器。
2. **理解**：结合 最佳实践 弄懂它为什么成立。
3. **应用**：在代码中验证「Bean后置处理器」。
4. **深化**：思考它在 排查与优化 上的表现。
5. **串联**：与 七、Spring 核心 IoC 的其他知识关联记忆。

### 补充 2：在初始化前后执行 的理解路径

1. **初识**：在初始化前后执行。
2. **理解**：结合 最佳实践 弄懂它为什么成立。
3. **应用**：在代码中验证「在初始化前后执行」。
4. **深化**：思考它在 排查与优化 上的表现。
5. **串联**：与 七、Spring 核心 IoC 的其他知识关联记忆。

### 补充 3：postProcessBeforeInitialization 的理解路径

1. **初识**：postProcessBeforeInitialization。
2. **理解**：结合 最佳实践 弄懂它为什么成立。
3. **应用**：在代码中验证「postProcessBeforeInitialization」。
4. **深化**：思考它在 排查与优化 上的表现。
5. **串联**：与 七、Spring 核心 IoC 的其他知识关联记忆。

### 补充 4：postProcessAfterInitialization 的理解路径

1. **初识**：postProcessAfterInitialization。
2. **理解**：结合 最佳实践 弄懂它为什么成立。
3. **应用**：在代码中验证「postProcessAfterInitialization」。
4. **深化**：思考它在 排查与优化 上的表现。
5. **串联**：与 七、Spring 核心 IoC 的其他知识关联记忆。

### 补充 5：AOP代理在此生成 的理解路径

1. **初识**：AOP代理在此生成。
2. **理解**：结合 最佳实践 弄懂它为什么成立。
3. **应用**：在代码中验证「AOP代理在此生成」。
4. **深化**：思考它在 排查与优化 上的表现。
5. **串联**：与 七、Spring 核心 IoC 的其他知识关联记忆。

### 补充 6：Spring扩展点核心 的理解路径

1. **初识**：Spring扩展点核心。
2. **理解**：结合 最佳实践 弄懂它为什么成立。
3. **应用**：在代码中验证「Spring扩展点核心」。
4. **深化**：思考它在 排查与优化 上的表现。
5. **串联**：与 七、Spring 核心 IoC 的其他知识关联记忆。

---

## 13. 巩固强化（第 1 轮）

围绕 **BeanPostProcessor** 的「最佳实践、坑点与面试追问」层次，再做一轮强化记忆：

### 13.1 再看「Bean后置处理器」

- 结论：Bean后置处理器。
- 本层次（最佳实践、坑点与面试追问）关注：排查与优化。
- 自问：我能举出一个体现「Bean后置处理器」的例子吗？
- 提示：结合 七、Spring 核心 IoC 的知识背景理解。

### 13.2 再看「在初始化前后执行」

- 结论：在初始化前后执行。
- 本层次（最佳实践、坑点与面试追问）关注：最佳实践。
- 自问：我能举出一个体现「在初始化前后执行」的例子吗？
- 提示：结合 七、Spring 核心 IoC 的知识背景理解。

### 13.3 再看「postProcessBeforeInitialization」

- 结论：postProcessBeforeInitialization。
- 本层次（最佳实践、坑点与面试追问）关注：常见坑点。
- 自问：我能举出一个体现「postProcessBeforeInitialization」的例子吗？
- 提示：结合 七、Spring 核心 IoC 的知识背景理解。

### 13.4 再看「postProcessAfterInitialization」

- 结论：postProcessAfterInitialization。
- 本层次（最佳实践、坑点与面试追问）关注：排查与优化。
- 自问：我能举出一个体现「postProcessAfterInitialization」的例子吗？
- 提示：结合 七、Spring 核心 IoC 的知识背景理解。

### 13.5 再看「AOP代理在此生成」

- 结论：AOP代理在此生成。
- 本层次（最佳实践、坑点与面试追问）关注：最佳实践。
- 自问：我能举出一个体现「AOP代理在此生成」的例子吗？
- 提示：结合 七、Spring 核心 IoC 的知识背景理解。

### 13.6 再看「Spring扩展点核心」

- 结论：Spring扩展点核心。
- 本层次（最佳实践、坑点与面试追问）关注：常见坑点。
- 自问：我能举出一个体现「Spring扩展点核心」的例子吗？
- 提示：结合 七、Spring 核心 IoC 的知识背景理解。
