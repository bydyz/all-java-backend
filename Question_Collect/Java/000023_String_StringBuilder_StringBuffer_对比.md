# String/StringBuilder/StringBuffer · 横向对比与选型

> **难度定位**：进阶 ｜ **所属主题**：String/StringBuilder/StringBuffer ｜ **层次 3/5**：横向对比与选型
> **前置知识**：一、Java 基础与语法 相关内容 ｜ **对应地图**：`README.md` 编号 000023

---

## 0. 一句话总结

> String/StringBuilder/StringBuffer的核心在于：**String不可变底层char数组final**。掌握它需要从「横向对比与选型」这一角度深入理解，
> 并能够结合代码示例说明其方案A的特点、方案B的特点与选型依据。

---

## 1. 本篇学习目标

学完本篇，你应当能够：

1. 用自己的话说明 **String/StringBuilder/StringBuffer** 在「横向对比与选型」维度的核心结论；
2. 理解并复述以下 6 个关键要点；
3. 结合代码示例，说清楚它的方案A的特点和方案B的特点；
4. 在面试中遇到相关问题，能按结构化思路作答。

**关键要点一览**：

1. String不可变底层char数组final
2. StringBuilder可变非线程安全效率高
3. StringBuffer可变线程安全效率低
4. String常量池共享字面量
5. 大量拼接用StringBuilder
6. String的hashCode有缓存

---

## 2. 核心要点详解

### 2.1 String不可变底层char数组final

**核心结论**：String不可变底层char数组final。

在「横向对比与选型」这个层次上，我们重点看它的 **方案A的特点**。理解 String/StringBuilder/StringBuffer 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，String不可变底层char数组final，这是认识 String/StringBuilder/StringBuffer 的出发点。
- 从方案A的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，String/StringBuilder/StringBuffer 通常与相邻主题配合使用，共同解决一、Java 基础与语法中的一类问题。
- 容易忽略的一点是：String不可变底层char数组final 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「String不可变底层char数组final」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「String不可变底层char数组final」重要？
- 答：因为它直接决定了 String/StringBuilder/StringBuffer 在方案A的特点上的表现，是理解该知识点的核心。
- 问：「String不可变底层char数组final」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「String不可变底层char数组final」与 方案B的特点 联系起来思考，能帮助你从多个角度掌握 String/StringBuilder/StringBuffer。


### 2.2 StringBuilder可变非线程安全效率高

**核心结论**：StringBuilder可变非线程安全效率高。

在「横向对比与选型」这个层次上，我们重点看它的 **方案B的特点**。理解 String/StringBuilder/StringBuffer 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，StringBuilder可变非线程安全效率高，这是认识 String/StringBuilder/StringBuffer 的出发点。
- 从方案B的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，String/StringBuilder/StringBuffer 通常与相邻主题配合使用，共同解决一、Java 基础与语法中的一类问题。
- 容易忽略的一点是：StringBuilder可变非线程安全效率高 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「StringBuilder可变非线程安全效率高」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「StringBuilder可变非线程安全效率高」重要？
- 答：因为它直接决定了 String/StringBuilder/StringBuffer 在方案B的特点上的表现，是理解该知识点的核心。
- 问：「StringBuilder可变非线程安全效率高」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「StringBuilder可变非线程安全效率高」与 选型依据 联系起来思考，能帮助你从多个角度掌握 String/StringBuilder/StringBuffer。


### 2.3 StringBuffer可变线程安全效率低

**核心结论**：StringBuffer可变线程安全效率低。

在「横向对比与选型」这个层次上，我们重点看它的 **选型依据**。理解 String/StringBuilder/StringBuffer 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，StringBuffer可变线程安全效率低，这是认识 String/StringBuilder/StringBuffer 的出发点。
- 从选型依据看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，String/StringBuilder/StringBuffer 通常与相邻主题配合使用，共同解决一、Java 基础与语法中的一类问题。
- 容易忽略的一点是：StringBuffer可变线程安全效率低 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「StringBuffer可变线程安全效率低」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「StringBuffer可变线程安全效率低」重要？
- 答：因为它直接决定了 String/StringBuilder/StringBuffer 在选型依据上的表现，是理解该知识点的核心。
- 问：「StringBuffer可变线程安全效率低」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「StringBuffer可变线程安全效率低」与 方案A的特点 联系起来思考，能帮助你从多个角度掌握 String/StringBuilder/StringBuffer。


### 2.4 String常量池共享字面量

**核心结论**：String常量池共享字面量。

在「横向对比与选型」这个层次上，我们重点看它的 **方案A的特点**。理解 String/StringBuilder/StringBuffer 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，String常量池共享字面量，这是认识 String/StringBuilder/StringBuffer 的出发点。
- 从方案A的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，String/StringBuilder/StringBuffer 通常与相邻主题配合使用，共同解决一、Java 基础与语法中的一类问题。
- 容易忽略的一点是：String常量池共享字面量 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「String常量池共享字面量」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「String常量池共享字面量」重要？
- 答：因为它直接决定了 String/StringBuilder/StringBuffer 在方案A的特点上的表现，是理解该知识点的核心。
- 问：「String常量池共享字面量」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「String常量池共享字面量」与 方案B的特点 联系起来思考，能帮助你从多个角度掌握 String/StringBuilder/StringBuffer。


### 2.5 大量拼接用StringBuilder

**核心结论**：大量拼接用StringBuilder。

在「横向对比与选型」这个层次上，我们重点看它的 **方案B的特点**。理解 String/StringBuilder/StringBuffer 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，大量拼接用StringBuilder，这是认识 String/StringBuilder/StringBuffer 的出发点。
- 从方案B的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，String/StringBuilder/StringBuffer 通常与相邻主题配合使用，共同解决一、Java 基础与语法中的一类问题。
- 容易忽略的一点是：大量拼接用StringBuilder 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「大量拼接用StringBuilder」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「大量拼接用StringBuilder」重要？
- 答：因为它直接决定了 String/StringBuilder/StringBuffer 在方案B的特点上的表现，是理解该知识点的核心。
- 问：「大量拼接用StringBuilder」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「大量拼接用StringBuilder」与 选型依据 联系起来思考，能帮助你从多个角度掌握 String/StringBuilder/StringBuffer。


### 2.6 String的hashCode有缓存

**核心结论**：String的hashCode有缓存。

在「横向对比与选型」这个层次上，我们重点看它的 **选型依据**。理解 String/StringBuilder/StringBuffer 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，String的hashCode有缓存，这是认识 String/StringBuilder/StringBuffer 的出发点。
- 从选型依据看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，String/StringBuilder/StringBuffer 通常与相邻主题配合使用，共同解决一、Java 基础与语法中的一类问题。
- 容易忽略的一点是：String的hashCode有缓存 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「String的hashCode有缓存」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「String的hashCode有缓存」重要？
- 答：因为它直接决定了 String/StringBuilder/StringBuffer 在选型依据上的表现，是理解该知识点的核心。
- 问：「String的hashCode有缓存」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「String的hashCode有缓存」与 方案A的特点 联系起来思考，能帮助你从多个角度掌握 String/StringBuilder/StringBuffer。


---

## 3. 深度剖析：三个关键角度

### 3.1 方案A的特点

围绕 **String/StringBuilder/StringBuffer** 的方案A的特点，可以从以下几个层面理解：

1. **是什么**：String不可变底层char数组final。
2. **为什么**：StringBuilder可变非线程安全效率高 —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 String/StringBuilder/StringBuffer 在实际场景中如何体现。
4. **注意什么**：StringBuffer可变线程安全效率低。

> 提示：把「方案A的特点」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 一、Java 基础与语法 的知识体系中，String/StringBuilder/StringBuffer 的方案A的特点不是孤立的。它既依赖于 String不可变底层char数组final 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「StringBuilder可变非线程安全效率高」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 String/StringBuilder/StringBuffer 的方案A的特点与相邻概念混淆。关键区别在于：StringBuffer可变线程安全效率低。抓住这一区别，就能在面试和实践中准确表达。


### 3.2 方案B的特点

围绕 **String/StringBuilder/StringBuffer** 的方案B的特点，可以从以下几个层面理解：

1. **是什么**：String不可变底层char数组final。
2. **为什么**：StringBuilder可变非线程安全效率高 —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 String/StringBuilder/StringBuffer 在实际场景中如何体现。
4. **注意什么**：StringBuffer可变线程安全效率低。

> 提示：把「方案B的特点」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 一、Java 基础与语法 的知识体系中，String/StringBuilder/StringBuffer 的方案B的特点不是孤立的。它既依赖于 String不可变底层char数组final 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「StringBuilder可变非线程安全效率高」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 String/StringBuilder/StringBuffer 的方案B的特点与相邻概念混淆。关键区别在于：StringBuffer可变线程安全效率低。抓住这一区别，就能在面试和实践中准确表达。


### 3.3 选型依据

围绕 **String/StringBuilder/StringBuffer** 的选型依据，可以从以下几个层面理解：

1. **是什么**：String不可变底层char数组final。
2. **为什么**：StringBuilder可变非线程安全效率高 —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 String/StringBuilder/StringBuffer 在实际场景中如何体现。
4. **注意什么**：StringBuffer可变线程安全效率低。

> 提示：把「选型依据」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 一、Java 基础与语法 的知识体系中，String/StringBuilder/StringBuffer 的选型依据不是孤立的。它既依赖于 String不可变底层char数组final 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「StringBuilder可变非线程安全效率高」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 String/StringBuilder/StringBuffer 的选型依据与相邻概念混淆。关键区别在于：StringBuffer可变线程安全效率低。抓住这一区别，就能在面试和实践中准确表达。


---

## 3A. 典型应用场景

**String/StringBuilder/StringBuffer** 在以下场景中经常被用到：

### 场景1：日常开发中的基础用法

- 背景：在一、Java 基础与语法相关开发中，这类场景十分常见。
- 做法：运用「String不可变底层char数组final」这一要点来处理。
- 关键：注意 方案A的特点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景2：复杂业务场景下的进阶应用

- 背景：在一、Java 基础与语法相关开发中，这类场景十分常见。
- 做法：运用「StringBuilder可变非线程安全效率高」这一要点来处理。
- 关键：注意 方案B的特点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景3：性能优化与问题排查

- 背景：在一、Java 基础与语法相关开发中，这类场景十分常见。
- 做法：运用「StringBuffer可变线程安全效率低」这一要点来处理。
- 关键：注意 选型依据，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景4：面试中被重点考察的场景

- 背景：在一、Java 基础与语法相关开发中，这类场景十分常见。
- 做法：运用「String常量池共享字面量」这一要点来处理。
- 关键：注意 方案A的特点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

---

## 4. 代码示例

下面通过代码直观展示 **String/StringBuilder/StringBuffer**：

```java
String s1 = "hello";            // 常量池
String s2 = new String("hello"); // 堆
System.out.println(s1 == s2);        // false
System.out.println(s1.equals(s2));   // true
// 大量拼接用 StringBuilder
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) sb.append(i);
```

**代码解读**：

- 上述示例围绕「String/StringBuilder/StringBuffer」展开，体现了 String不可变底层char数组final。
- 关注 方案A的特点 相关的部分，这是本层次（横向对比与选型）的重点。
- 建议亲手运行并修改代码，观察行为变化，加深理解。

---

## 5. 正例与反例对照

### ✅ 推荐做法

- 遵循「String不可变底层char数组final」的原理来使用 String/StringBuilder/StringBuffer。
- 结合 方案B的特点 选择合适的使用方式。
- 在理解 StringBuilder可变非线程安全效率高 的基础上做设计决策。

### ❌ 常见错误

- 只记住表面用法，不理解「StringBuffer可变线程安全效率低」背后的原因。
- 忽视 选型依据，导致在不合适的场景误用。
- 脱离 一、Java 基础与语法 的整体语境孤立记忆，无法灵活运用。

---

## 6. 面试高频问答

### Q1：String/StringBuilder/StringBuffer与同类方案相比有什么区别？

**答**：核心区别在于：String不可变底层char数组final。而StringBuilder可变非线程安全效率高则是它在另一维度的特点。选型时需要结合具体场景权衡。


### Q2：什么场景下应该选择String/StringBuilder/StringBuffer？

**答**：当业务场景符合StringBuffer可变线程安全效率低的特征时，选择它是合适的。反之则应考虑替代方案。


### Q3：String/StringBuilder/StringBuffer有哪些优缺点？

**答**：优点体现在String不可变底层char数组final；需要注意的是StringBuilder可变非线程安全效率高。综合来看，没有银弹，需按场景取舍。


---

## 7. 知识网络串联

**String/StringBuilder/StringBuffer** 不是孤立的知识点，它与以下内容相关联：

- **上游**：一、Java 基础与语法 的基础概念，是理解 String/StringBuilder/StringBuffer 的前提。
- **本主题**：String不可变底层char数组final。
- **下游**：更进阶的应用与面试追问，对应本主题的后续层次（编号 000024）。
- **横向**：同模块中的其他主题，与 String/StringBuilder/StringBuffer 共同构成完整知识体系。

把 String/StringBuilder/StringBuffer 放进这张网络中记忆，比孤立背诵更有效。

---

## 8. 巩固思考题

1. 请用一句话概括 String/StringBuilder/StringBuffer 的核心思想。
2. StringBuilder可变非线程安全效率高 —— 这句话在实际代码中如何体现？
3. 如果场景中不满足「StringBuffer可变线程安全效率低」的前提，会发生什么？
4. 尝试不看书，完整复述 String/StringBuilder/StringBuffer 在「横向对比与选型」层次的全部要点。

---

## 9. 本篇章小结

- String/StringBuilder/StringBuffer的核心结论：String不可变底层char数组final。
- 本篇从「横向对比与选型」层次展开，重点讲了方案A的特点、方案B的特点和选型依据。
- 已掌握的标志：能结合代码说明 String/StringBuilder/StringBuffer 的行为，并能回答上述面试题。

- **下一步**：编号 000024，或回到 `README.md` 按顺序推进。

> 本文档基于主题知识库结构化整理，核心要点经过归纳；建议结合实战与官方文档持续深化。

---

## 10. 核心要点速记卡

下面把 **String/StringBuilder/StringBuffer** 的要点整理成速记卡，便于复习时快速回顾（对应层次：横向对比与选型）。

### 卡片 1：String不可变底层char数组final

- **关键词**：String不可变底层char数组final
- **一句话**：String/StringBuilder/StringBuffer —— String不可变底层char数组final。
- **本层次视角**：从「横向对比与选型」看，重点是 方案A的特点。
- **记忆锚点**：记住「String不可变底层char数组final」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案B的特点。
- **自测**：能否用 30 秒讲清楚「String不可变底层char数组final」？

### 卡片 2：StringBuilder可变非线程安全效率高

- **关键词**：StringBuilder可变非线程安全效率高
- **一句话**：String/StringBuilder/StringBuffer —— StringBuilder可变非线程安全效率高。
- **本层次视角**：从「横向对比与选型」看，重点是 方案B的特点。
- **记忆锚点**：记住「StringBuilder可变非线程安全效率高」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 选型依据。
- **自测**：能否用 30 秒讲清楚「StringBuilder可变非线程安全效率高」？

### 卡片 3：StringBuffer可变线程安全效率低

- **关键词**：StringBuffer可变线程安全效率低
- **一句话**：String/StringBuilder/StringBuffer —— StringBuffer可变线程安全效率低。
- **本层次视角**：从「横向对比与选型」看，重点是 选型依据。
- **记忆锚点**：记住「StringBuffer可变线程安全效率低」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案A的特点。
- **自测**：能否用 30 秒讲清楚「StringBuffer可变线程安全效率低」？

### 卡片 4：String常量池共享字面量

- **关键词**：String常量池共享字面量
- **一句话**：String/StringBuilder/StringBuffer —— String常量池共享字面量。
- **本层次视角**：从「横向对比与选型」看，重点是 方案A的特点。
- **记忆锚点**：记住「String常量池共享字面量」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案B的特点。
- **自测**：能否用 30 秒讲清楚「String常量池共享字面量」？

### 卡片 5：大量拼接用StringBuilder

- **关键词**：大量拼接用StringBuilder
- **一句话**：String/StringBuilder/StringBuffer —— 大量拼接用StringBuilder。
- **本层次视角**：从「横向对比与选型」看，重点是 方案B的特点。
- **记忆锚点**：记住「大量拼接用StringBuilder」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 选型依据。
- **自测**：能否用 30 秒讲清楚「大量拼接用StringBuilder」？

### 卡片 6：String的hashCode有缓存

- **关键词**：String的hashCode有缓存
- **一句话**：String/StringBuilder/StringBuffer —— String的hashCode有缓存。
- **本层次视角**：从「横向对比与选型」看，重点是 选型依据。
- **记忆锚点**：记住「String的hashCode有缓存」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案A的特点。
- **自测**：能否用 30 秒讲清楚「String的hashCode有缓存」？

---

## 11. 综合自测与复盘

### 自测一：核心概念复述

> 题目：请完整复述 String/StringBuilder/StringBuffer 在「横向对比与选型」层次的核心内容。

**参考答案要点**：

- String不可变底层char数组final
- StringBuilder可变非线程安全效率高
- StringBuffer可变线程安全效率低
- String常量池共享字面量
- 大量拼接用StringBuilder
- String的hashCode有缓存

### 自测二：要点应用

> 题目：结合 方案A的特点 说明 String不可变底层char数组final 在实际中的体现。

**答题思路**：先给出结论「String不可变底层char数组final」，
再从 方案B的特点 角度展开，最后用代码示例佐证。

### 自测三：避坑分析

> 题目：使用 String/StringBuilder/StringBuffer 时有哪些常见误区？

**答题思路**：重点指出「StringBuffer可变线程安全效率低」相关的误区，
并说明在 选型依据 上应如何规避。

### 复盘清单

- [ ] 我已理解：String不可变底层char数组final
- [ ] 我已理解：StringBuilder可变非线程安全效率高
- [ ] 我已理解：StringBuffer可变线程安全效率低
- [ ] 我已理解：String常量池共享字面量
- [ ] 我已理解：大量拼接用StringBuilder
- [ ] 我已理解：String的hashCode有缓存

完成以上自测，说明你已经掌握 String/StringBuilder/StringBuffer 的「横向对比与选型」层次。

---

## 12. 分层讲解补充

### 补充 1：String不可变底层char数组final 的理解路径

1. **初识**：String不可变底层char数组final。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「String不可变底层char数组final」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 一、Java 基础与语法 的其他知识关联记忆。

### 补充 2：StringBuilder可变非线程安全效率高 的理解路径

1. **初识**：StringBuilder可变非线程安全效率高。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「StringBuilder可变非线程安全效率高」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 一、Java 基础与语法 的其他知识关联记忆。

### 补充 3：StringBuffer可变线程安全效率低 的理解路径

1. **初识**：StringBuffer可变线程安全效率低。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「StringBuffer可变线程安全效率低」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 一、Java 基础与语法 的其他知识关联记忆。

### 补充 4：String常量池共享字面量 的理解路径

1. **初识**：String常量池共享字面量。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「String常量池共享字面量」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 一、Java 基础与语法 的其他知识关联记忆。

### 补充 5：大量拼接用StringBuilder 的理解路径

1. **初识**：大量拼接用StringBuilder。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「大量拼接用StringBuilder」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 一、Java 基础与语法 的其他知识关联记忆。

### 补充 6：String的hashCode有缓存 的理解路径

1. **初识**：String的hashCode有缓存。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「String的hashCode有缓存」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 一、Java 基础与语法 的其他知识关联记忆。

---

## 13. 巩固强化（第 1 轮）

围绕 **String/StringBuilder/StringBuffer** 的「横向对比与选型」层次，再做一轮强化记忆：

### 13.1 再看「String不可变底层char数组final」

- 结论：String不可变底层char数组final。
- 本层次（横向对比与选型）关注：选型依据。
- 自问：我能举出一个体现「String不可变底层char数组final」的例子吗？
- 提示：结合 一、Java 基础与语法 的知识背景理解。

### 13.2 再看「StringBuilder可变非线程安全效率高」

- 结论：StringBuilder可变非线程安全效率高。
- 本层次（横向对比与选型）关注：方案A的特点。
- 自问：我能举出一个体现「StringBuilder可变非线程安全效率高」的例子吗？
- 提示：结合 一、Java 基础与语法 的知识背景理解。

### 13.3 再看「StringBuffer可变线程安全效率低」

- 结论：StringBuffer可变线程安全效率低。
- 本层次（横向对比与选型）关注：方案B的特点。
- 自问：我能举出一个体现「StringBuffer可变线程安全效率低」的例子吗？
- 提示：结合 一、Java 基础与语法 的知识背景理解。

### 13.4 再看「String常量池共享字面量」

- 结论：String常量池共享字面量。
- 本层次（横向对比与选型）关注：选型依据。
- 自问：我能举出一个体现「String常量池共享字面量」的例子吗？
- 提示：结合 一、Java 基础与语法 的知识背景理解。

### 13.5 再看「大量拼接用StringBuilder」

- 结论：大量拼接用StringBuilder。
- 本层次（横向对比与选型）关注：方案A的特点。
- 自问：我能举出一个体现「大量拼接用StringBuilder」的例子吗？
- 提示：结合 一、Java 基础与语法 的知识背景理解。

### 13.6 再看「String的hashCode有缓存」

- 结论：String的hashCode有缓存。
- 本层次（横向对比与选型）关注：方案B的特点。
- 自问：我能举出一个体现「String的hashCode有缓存」的例子吗？
- 提示：结合 一、Java 基础与语法 的知识背景理解。
