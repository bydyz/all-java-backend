# Spring Boot 3 新特性 · 横向对比与选型

> **难度定位**：进阶 ｜ **所属主题**：Spring Boot 3 新特性 ｜ **层次 3/5**：横向对比与选型
> **前置知识**：十、Spring Boot 核心 相关内容 ｜ **对应地图**：`README.md` 编号 000613

---

## 0. 一句话总结

> Spring Boot 3 新特性的核心在于：**基于Spring Framework6**。掌握它需要从「横向对比与选型」这一角度深入理解，
> 并能够结合代码示例说明其方案A的特点、方案B的特点与选型依据。

---

## 1. 本篇学习目标

学完本篇，你应当能够：

1. 用自己的话说明 **Spring Boot 3 新特性** 在「横向对比与选型」维度的核心结论；
2. 理解并复述以下 6 个关键要点；
3. 结合代码示例，说清楚它的方案A的特点和方案B的特点；
4. 在面试中遇到相关问题，能按结构化思路作答。

**关键要点一览**：

1. 基于Spring Framework6
2. 要求Java17 baseline
3. jakarta替代javax
4. 支持GraalVM原生镜像
5. AutoConfiguration.imports
6. 可观测性改进Micrometer Tracing

---

## 2. 核心要点详解

### 2.1 基于Spring Framework6

**核心结论**：基于Spring Framework6。

在「横向对比与选型」这个层次上，我们重点看它的 **方案A的特点**。理解 Spring Boot 3 新特性 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，基于Spring Framework6，这是认识 Spring Boot 3 新特性 的出发点。
- 从方案A的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，Spring Boot 3 新特性 通常与相邻主题配合使用，共同解决十、Spring Boot 核心中的一类问题。
- 容易忽略的一点是：基于Spring Framework6 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「基于Spring Framework6」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「基于Spring Framework6」重要？
- 答：因为它直接决定了 Spring Boot 3 新特性 在方案A的特点上的表现，是理解该知识点的核心。
- 问：「基于Spring Framework6」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「基于Spring Framework6」与 方案B的特点 联系起来思考，能帮助你从多个角度掌握 Spring Boot 3 新特性。


### 2.2 要求Java17 baseline

**核心结论**：要求Java17 baseline。

在「横向对比与选型」这个层次上，我们重点看它的 **方案B的特点**。理解 Spring Boot 3 新特性 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，要求Java17 baseline，这是认识 Spring Boot 3 新特性 的出发点。
- 从方案B的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，Spring Boot 3 新特性 通常与相邻主题配合使用，共同解决十、Spring Boot 核心中的一类问题。
- 容易忽略的一点是：要求Java17 baseline 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「要求Java17 baseline」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「要求Java17 baseline」重要？
- 答：因为它直接决定了 Spring Boot 3 新特性 在方案B的特点上的表现，是理解该知识点的核心。
- 问：「要求Java17 baseline」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「要求Java17 baseline」与 选型依据 联系起来思考，能帮助你从多个角度掌握 Spring Boot 3 新特性。


### 2.3 jakarta替代javax

**核心结论**：jakarta替代javax。

在「横向对比与选型」这个层次上，我们重点看它的 **选型依据**。理解 Spring Boot 3 新特性 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，jakarta替代javax，这是认识 Spring Boot 3 新特性 的出发点。
- 从选型依据看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，Spring Boot 3 新特性 通常与相邻主题配合使用，共同解决十、Spring Boot 核心中的一类问题。
- 容易忽略的一点是：jakarta替代javax 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「jakarta替代javax」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「jakarta替代javax」重要？
- 答：因为它直接决定了 Spring Boot 3 新特性 在选型依据上的表现，是理解该知识点的核心。
- 问：「jakarta替代javax」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「jakarta替代javax」与 方案A的特点 联系起来思考，能帮助你从多个角度掌握 Spring Boot 3 新特性。


### 2.4 支持GraalVM原生镜像

**核心结论**：支持GraalVM原生镜像。

在「横向对比与选型」这个层次上，我们重点看它的 **方案A的特点**。理解 Spring Boot 3 新特性 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，支持GraalVM原生镜像，这是认识 Spring Boot 3 新特性 的出发点。
- 从方案A的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，Spring Boot 3 新特性 通常与相邻主题配合使用，共同解决十、Spring Boot 核心中的一类问题。
- 容易忽略的一点是：支持GraalVM原生镜像 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「支持GraalVM原生镜像」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「支持GraalVM原生镜像」重要？
- 答：因为它直接决定了 Spring Boot 3 新特性 在方案A的特点上的表现，是理解该知识点的核心。
- 问：「支持GraalVM原生镜像」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「支持GraalVM原生镜像」与 方案B的特点 联系起来思考，能帮助你从多个角度掌握 Spring Boot 3 新特性。


### 2.5 AutoConfiguration.imports

**核心结论**：AutoConfiguration.imports。

在「横向对比与选型」这个层次上，我们重点看它的 **方案B的特点**。理解 Spring Boot 3 新特性 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，AutoConfiguration.imports，这是认识 Spring Boot 3 新特性 的出发点。
- 从方案B的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，Spring Boot 3 新特性 通常与相邻主题配合使用，共同解决十、Spring Boot 核心中的一类问题。
- 容易忽略的一点是：AutoConfiguration.imports 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「AutoConfiguration.imports」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「AutoConfiguration.imports」重要？
- 答：因为它直接决定了 Spring Boot 3 新特性 在方案B的特点上的表现，是理解该知识点的核心。
- 问：「AutoConfiguration.imports」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「AutoConfiguration.imports」与 选型依据 联系起来思考，能帮助你从多个角度掌握 Spring Boot 3 新特性。


### 2.6 可观测性改进Micrometer Tracing

**核心结论**：可观测性改进Micrometer Tracing。

在「横向对比与选型」这个层次上，我们重点看它的 **选型依据**。理解 Spring Boot 3 新特性 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，可观测性改进Micrometer Tracing，这是认识 Spring Boot 3 新特性 的出发点。
- 从选型依据看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，Spring Boot 3 新特性 通常与相邻主题配合使用，共同解决十、Spring Boot 核心中的一类问题。
- 容易忽略的一点是：可观测性改进Micrometer Tracing 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「可观测性改进Micrometer Tracing」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「可观测性改进Micrometer Tracing」重要？
- 答：因为它直接决定了 Spring Boot 3 新特性 在选型依据上的表现，是理解该知识点的核心。
- 问：「可观测性改进Micrometer Tracing」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「可观测性改进Micrometer Tracing」与 方案A的特点 联系起来思考，能帮助你从多个角度掌握 Spring Boot 3 新特性。


---

## 3. 深度剖析：三个关键角度

### 3.1 方案A的特点

围绕 **Spring Boot 3 新特性** 的方案A的特点，可以从以下几个层面理解：

1. **是什么**：基于Spring Framework6。
2. **为什么**：要求Java17 baseline —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 Spring Boot 3 新特性 在实际场景中如何体现。
4. **注意什么**：jakarta替代javax。

> 提示：把「方案A的特点」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 十、Spring Boot 核心 的知识体系中，Spring Boot 3 新特性 的方案A的特点不是孤立的。它既依赖于 基于Spring Framework6 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「要求Java17 baseline」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 Spring Boot 3 新特性 的方案A的特点与相邻概念混淆。关键区别在于：jakarta替代javax。抓住这一区别，就能在面试和实践中准确表达。


### 3.2 方案B的特点

围绕 **Spring Boot 3 新特性** 的方案B的特点，可以从以下几个层面理解：

1. **是什么**：基于Spring Framework6。
2. **为什么**：要求Java17 baseline —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 Spring Boot 3 新特性 在实际场景中如何体现。
4. **注意什么**：jakarta替代javax。

> 提示：把「方案B的特点」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 十、Spring Boot 核心 的知识体系中，Spring Boot 3 新特性 的方案B的特点不是孤立的。它既依赖于 基于Spring Framework6 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「要求Java17 baseline」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 Spring Boot 3 新特性 的方案B的特点与相邻概念混淆。关键区别在于：jakarta替代javax。抓住这一区别，就能在面试和实践中准确表达。


### 3.3 选型依据

围绕 **Spring Boot 3 新特性** 的选型依据，可以从以下几个层面理解：

1. **是什么**：基于Spring Framework6。
2. **为什么**：要求Java17 baseline —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 Spring Boot 3 新特性 在实际场景中如何体现。
4. **注意什么**：jakarta替代javax。

> 提示：把「选型依据」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 十、Spring Boot 核心 的知识体系中，Spring Boot 3 新特性 的选型依据不是孤立的。它既依赖于 基于Spring Framework6 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「要求Java17 baseline」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 Spring Boot 3 新特性 的选型依据与相邻概念混淆。关键区别在于：jakarta替代javax。抓住这一区别，就能在面试和实践中准确表达。


---

## 3A. 典型应用场景

**Spring Boot 3 新特性** 在以下场景中经常被用到：

### 场景1：日常开发中的基础用法

- 背景：在十、Spring Boot 核心相关开发中，这类场景十分常见。
- 做法：运用「基于Spring Framework6」这一要点来处理。
- 关键：注意 方案A的特点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景2：复杂业务场景下的进阶应用

- 背景：在十、Spring Boot 核心相关开发中，这类场景十分常见。
- 做法：运用「要求Java17 baseline」这一要点来处理。
- 关键：注意 方案B的特点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景3：性能优化与问题排查

- 背景：在十、Spring Boot 核心相关开发中，这类场景十分常见。
- 做法：运用「jakarta替代javax」这一要点来处理。
- 关键：注意 选型依据，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景4：面试中被重点考察的场景

- 背景：在十、Spring Boot 核心相关开发中，这类场景十分常见。
- 做法：运用「支持GraalVM原生镜像」这一要点来处理。
- 关键：注意 方案A的特点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

---

## 4. 代码示例

下面通过代码直观展示 **Spring Boot 3 新特性**：

```java
// 场景：Spring Boot 3 新特性
public class Demo {
    public static void main(String[] args) {
        System.out.println("演示：" + "Spring Boot 3 新特性");
    }
}
```

**代码解读**：

- 上述示例围绕「Spring Boot 3 新特性」展开，体现了 基于Spring Framework6。
- 关注 方案A的特点 相关的部分，这是本层次（横向对比与选型）的重点。
- 建议亲手运行并修改代码，观察行为变化，加深理解。

---

## 5. 正例与反例对照

### ✅ 推荐做法

- 遵循「基于Spring Framework6」的原理来使用 Spring Boot 3 新特性。
- 结合 方案B的特点 选择合适的使用方式。
- 在理解 要求Java17 baseline 的基础上做设计决策。

### ❌ 常见错误

- 只记住表面用法，不理解「jakarta替代javax」背后的原因。
- 忽视 选型依据，导致在不合适的场景误用。
- 脱离 十、Spring Boot 核心 的整体语境孤立记忆，无法灵活运用。

---

## 6. 面试高频问答

### Q1：Spring Boot 3 新特性与同类方案相比有什么区别？

**答**：核心区别在于：基于Spring Framework6。而要求Java17 baseline则是它在另一维度的特点。选型时需要结合具体场景权衡。


### Q2：什么场景下应该选择Spring Boot 3 新特性？

**答**：当业务场景符合jakarta替代javax的特征时，选择它是合适的。反之则应考虑替代方案。


### Q3：Spring Boot 3 新特性有哪些优缺点？

**答**：优点体现在基于Spring Framework6；需要注意的是要求Java17 baseline。综合来看，没有银弹，需按场景取舍。


---

## 7. 知识网络串联

**Spring Boot 3 新特性** 不是孤立的知识点，它与以下内容相关联：

- **上游**：十、Spring Boot 核心 的基础概念，是理解 Spring Boot 3 新特性 的前提。
- **本主题**：基于Spring Framework6。
- **下游**：更进阶的应用与面试追问，对应本主题的后续层次（编号 000614）。
- **横向**：同模块中的其他主题，与 Spring Boot 3 新特性 共同构成完整知识体系。

把 Spring Boot 3 新特性 放进这张网络中记忆，比孤立背诵更有效。

---

## 8. 巩固思考题

1. 请用一句话概括 Spring Boot 3 新特性 的核心思想。
2. 要求Java17 baseline —— 这句话在实际代码中如何体现？
3. 如果场景中不满足「jakarta替代javax」的前提，会发生什么？
4. 尝试不看书，完整复述 Spring Boot 3 新特性 在「横向对比与选型」层次的全部要点。

---

## 9. 本篇章小结

- Spring Boot 3 新特性的核心结论：基于Spring Framework6。
- 本篇从「横向对比与选型」层次展开，重点讲了方案A的特点、方案B的特点和选型依据。
- 已掌握的标志：能结合代码说明 Spring Boot 3 新特性 的行为，并能回答上述面试题。

- **下一步**：编号 000614，或回到 `README.md` 按顺序推进。

> 本文档基于主题知识库结构化整理，核心要点经过归纳；建议结合实战与官方文档持续深化。

---

## 10. 核心要点速记卡

下面把 **Spring Boot 3 新特性** 的要点整理成速记卡，便于复习时快速回顾（对应层次：横向对比与选型）。

### 卡片 1：基于Spring Framework6

- **关键词**：基于Spring Framework6
- **一句话**：Spring Boot 3 新特性 —— 基于Spring Framework6。
- **本层次视角**：从「横向对比与选型」看，重点是 方案A的特点。
- **记忆锚点**：记住「基于Spring Framework6」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案B的特点。
- **自测**：能否用 30 秒讲清楚「基于Spring Framework6」？

### 卡片 2：要求Java17 baseline

- **关键词**：要求Java17 baseline
- **一句话**：Spring Boot 3 新特性 —— 要求Java17 baseline。
- **本层次视角**：从「横向对比与选型」看，重点是 方案B的特点。
- **记忆锚点**：记住「要求Java17 baseline」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 选型依据。
- **自测**：能否用 30 秒讲清楚「要求Java17 baseline」？

### 卡片 3：jakarta替代javax

- **关键词**：jakarta替代javax
- **一句话**：Spring Boot 3 新特性 —— jakarta替代javax。
- **本层次视角**：从「横向对比与选型」看，重点是 选型依据。
- **记忆锚点**：记住「jakarta替代javax」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案A的特点。
- **自测**：能否用 30 秒讲清楚「jakarta替代javax」？

### 卡片 4：支持GraalVM原生镜像

- **关键词**：支持GraalVM原生镜像
- **一句话**：Spring Boot 3 新特性 —— 支持GraalVM原生镜像。
- **本层次视角**：从「横向对比与选型」看，重点是 方案A的特点。
- **记忆锚点**：记住「支持GraalVM原生镜像」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案B的特点。
- **自测**：能否用 30 秒讲清楚「支持GraalVM原生镜像」？

### 卡片 5：AutoConfiguration.imports

- **关键词**：AutoConfiguration.import
- **一句话**：Spring Boot 3 新特性 —— AutoConfiguration.imports。
- **本层次视角**：从「横向对比与选型」看，重点是 方案B的特点。
- **记忆锚点**：记住「AutoConfiguration.imports」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 选型依据。
- **自测**：能否用 30 秒讲清楚「AutoConfiguration.imports」？

### 卡片 6：可观测性改进Micrometer Tracing

- **关键词**：可观测性改进Micrometer Tracing
- **一句话**：Spring Boot 3 新特性 —— 可观测性改进Micrometer Tracing。
- **本层次视角**：从「横向对比与选型」看，重点是 选型依据。
- **记忆锚点**：记住「可观测性改进Micrometer Tracing」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案A的特点。
- **自测**：能否用 30 秒讲清楚「可观测性改进Micrometer Tracing」？

---

## 11. 综合自测与复盘

### 自测一：核心概念复述

> 题目：请完整复述 Spring Boot 3 新特性 在「横向对比与选型」层次的核心内容。

**参考答案要点**：

- 基于Spring Framework6
- 要求Java17 baseline
- jakarta替代javax
- 支持GraalVM原生镜像
- AutoConfiguration.imports
- 可观测性改进Micrometer Tracing

### 自测二：要点应用

> 题目：结合 方案A的特点 说明 基于Spring Framework6 在实际中的体现。

**答题思路**：先给出结论「基于Spring Framework6」，
再从 方案B的特点 角度展开，最后用代码示例佐证。

### 自测三：避坑分析

> 题目：使用 Spring Boot 3 新特性 时有哪些常见误区？

**答题思路**：重点指出「jakarta替代javax」相关的误区，
并说明在 选型依据 上应如何规避。

### 复盘清单

- [ ] 我已理解：基于Spring Framework6
- [ ] 我已理解：要求Java17 baseline
- [ ] 我已理解：jakarta替代javax
- [ ] 我已理解：支持GraalVM原生镜像
- [ ] 我已理解：AutoConfiguration.imports
- [ ] 我已理解：可观测性改进Micrometer Tracing

完成以上自测，说明你已经掌握 Spring Boot 3 新特性 的「横向对比与选型」层次。

---

## 12. 分层讲解补充

### 补充 1：基于Spring Framework6 的理解路径

1. **初识**：基于Spring Framework6。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「基于Spring Framework6」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 十、Spring Boot 核心 的其他知识关联记忆。

### 补充 2：要求Java17 baseline 的理解路径

1. **初识**：要求Java17 baseline。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「要求Java17 baseline」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 十、Spring Boot 核心 的其他知识关联记忆。

### 补充 3：jakarta替代javax 的理解路径

1. **初识**：jakarta替代javax。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「jakarta替代javax」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 十、Spring Boot 核心 的其他知识关联记忆。

### 补充 4：支持GraalVM原生镜像 的理解路径

1. **初识**：支持GraalVM原生镜像。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「支持GraalVM原生镜像」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 十、Spring Boot 核心 的其他知识关联记忆。

### 补充 5：AutoConfiguration.imports 的理解路径

1. **初识**：AutoConfiguration.imports。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「AutoConfiguration.imports」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 十、Spring Boot 核心 的其他知识关联记忆。

### 补充 6：可观测性改进Micrometer Tracing 的理解路径

1. **初识**：可观测性改进Micrometer Tracing。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「可观测性改进Micrometer Tracing」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 十、Spring Boot 核心 的其他知识关联记忆。

---

## 13. 巩固强化（第 1 轮）

围绕 **Spring Boot 3 新特性** 的「横向对比与选型」层次，再做一轮强化记忆：

### 13.1 再看「基于Spring Framework6」

- 结论：基于Spring Framework6。
- 本层次（横向对比与选型）关注：选型依据。
- 自问：我能举出一个体现「基于Spring Framework6」的例子吗？
- 提示：结合 十、Spring Boot 核心 的知识背景理解。

### 13.2 再看「要求Java17 baseline」

- 结论：要求Java17 baseline。
- 本层次（横向对比与选型）关注：方案A的特点。
- 自问：我能举出一个体现「要求Java17 baseline」的例子吗？
- 提示：结合 十、Spring Boot 核心 的知识背景理解。

### 13.3 再看「jakarta替代javax」

- 结论：jakarta替代javax。
- 本层次（横向对比与选型）关注：方案B的特点。
- 自问：我能举出一个体现「jakarta替代javax」的例子吗？
- 提示：结合 十、Spring Boot 核心 的知识背景理解。

### 13.4 再看「支持GraalVM原生镜像」

- 结论：支持GraalVM原生镜像。
- 本层次（横向对比与选型）关注：选型依据。
- 自问：我能举出一个体现「支持GraalVM原生镜像」的例子吗？
- 提示：结合 十、Spring Boot 核心 的知识背景理解。

### 13.5 再看「AutoConfiguration.imports」

- 结论：AutoConfiguration.imports。
- 本层次（横向对比与选型）关注：方案A的特点。
- 自问：我能举出一个体现「AutoConfiguration.imports」的例子吗？
- 提示：结合 十、Spring Boot 核心 的知识背景理解。

### 13.6 再看「可观测性改进Micrometer Tracing」

- 结论：可观测性改进Micrometer Tracing。
- 本层次（横向对比与选型）关注：方案B的特点。
- 自问：我能举出一个体现「可观测性改进Micrometer Tracing」的例子吗？
- 提示：结合 十、Spring Boot 核心 的知识背景理解。
