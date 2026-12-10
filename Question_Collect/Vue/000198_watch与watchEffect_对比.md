# watch 与 watchEffect · 横向对比与选型

> **难度定位**：进阶 ｜ **所属主题**：watch 与 watchEffect ｜ **层次 3/5**：横向对比与选型
> **前置知识**：四、计算属性与侦听器 相关内容 ｜ **对应地图**：`README.md` 编号 000198

---

## 0. 一句话总结

> watch 与 watchEffect的核心在于：**watch明确监听源watchEffect自动收集**。掌握它需要从「横向对比与选型」这一角度深入理解，
> 并能够结合代码示例说明其方案A的特点、方案B的特点与选型依据。

---

## 1. 本篇学习目标

学完本篇，你应当能够：

1. 用自己的话说明 **watch 与 watchEffect** 在「横向对比与选型」维度的核心结论；
2. 理解并复述以下 5 个关键要点；
3. 结合代码示例，说清楚它的方案A的特点和方案B的特点；
4. 在面试中遇到相关问题，能按结构化思路作答。

**关键要点一览**：

1. watch明确监听源watchEffect自动收集
2. watch能拿新旧值watchEffect不能
3. watch默认懒执行watchEffect立即执行
4. watch更精确watchEffect更简洁
5. 需要旧值用watch依赖多用watchEffect

---

## 2. 核心要点详解

### 2.1 watch明确监听源watchEffect自动收集

**核心结论**：watch明确监听源watchEffect自动收集。

在「横向对比与选型」这个层次上，我们重点看它的 **方案A的特点**。理解 watch 与 watchEffect 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，watch明确监听源watchEffect自动收集，这是认识 watch 与 watchEffect 的出发点。
- 从方案A的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，watch 与 watchEffect 通常与相邻主题配合使用，共同解决四、计算属性与侦听器中的一类问题。
- 容易忽略的一点是：watch明确监听源watchEffect自动收集 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「watch明确监听源watchEffect自动收集」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「watch明确监听源watchEffect自动收集」重要？
- 答：因为它直接决定了 watch 与 watchEffect 在方案A的特点上的表现，是理解该知识点的核心。
- 问：「watch明确监听源watchEffect自动收集」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「watch明确监听源watchEffect自动收集」与 方案B的特点 联系起来思考，能帮助你从多个角度掌握 watch 与 watchEffect。


### 2.2 watch能拿新旧值watchEffect不能

**核心结论**：watch能拿新旧值watchEffect不能。

在「横向对比与选型」这个层次上，我们重点看它的 **方案B的特点**。理解 watch 与 watchEffect 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，watch能拿新旧值watchEffect不能，这是认识 watch 与 watchEffect 的出发点。
- 从方案B的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，watch 与 watchEffect 通常与相邻主题配合使用，共同解决四、计算属性与侦听器中的一类问题。
- 容易忽略的一点是：watch能拿新旧值watchEffect不能 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「watch能拿新旧值watchEffect不能」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「watch能拿新旧值watchEffect不能」重要？
- 答：因为它直接决定了 watch 与 watchEffect 在方案B的特点上的表现，是理解该知识点的核心。
- 问：「watch能拿新旧值watchEffect不能」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「watch能拿新旧值watchEffect不能」与 选型依据 联系起来思考，能帮助你从多个角度掌握 watch 与 watchEffect。


### 2.3 watch默认懒执行watchEffect立即执行

**核心结论**：watch默认懒执行watchEffect立即执行。

在「横向对比与选型」这个层次上，我们重点看它的 **选型依据**。理解 watch 与 watchEffect 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，watch默认懒执行watchEffect立即执行，这是认识 watch 与 watchEffect 的出发点。
- 从选型依据看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，watch 与 watchEffect 通常与相邻主题配合使用，共同解决四、计算属性与侦听器中的一类问题。
- 容易忽略的一点是：watch默认懒执行watchEffect立即执行 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「watch默认懒执行watchEffect立即执行」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「watch默认懒执行watchEffect立即执行」重要？
- 答：因为它直接决定了 watch 与 watchEffect 在选型依据上的表现，是理解该知识点的核心。
- 问：「watch默认懒执行watchEffect立即执行」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「watch默认懒执行watchEffect立即执行」与 方案A的特点 联系起来思考，能帮助你从多个角度掌握 watch 与 watchEffect。


### 2.4 watch更精确watchEffect更简洁

**核心结论**：watch更精确watchEffect更简洁。

在「横向对比与选型」这个层次上，我们重点看它的 **方案A的特点**。理解 watch 与 watchEffect 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，watch更精确watchEffect更简洁，这是认识 watch 与 watchEffect 的出发点。
- 从方案A的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，watch 与 watchEffect 通常与相邻主题配合使用，共同解决四、计算属性与侦听器中的一类问题。
- 容易忽略的一点是：watch更精确watchEffect更简洁 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「watch更精确watchEffect更简洁」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「watch更精确watchEffect更简洁」重要？
- 答：因为它直接决定了 watch 与 watchEffect 在方案A的特点上的表现，是理解该知识点的核心。
- 问：「watch更精确watchEffect更简洁」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「watch更精确watchEffect更简洁」与 方案B的特点 联系起来思考，能帮助你从多个角度掌握 watch 与 watchEffect。


### 2.5 需要旧值用watch依赖多用watchEffect

**核心结论**：需要旧值用watch依赖多用watchEffect。

在「横向对比与选型」这个层次上，我们重点看它的 **方案B的特点**。理解 watch 与 watchEffect 时，这一点往往是区分「会用」和「懂原理」的分水岭。

**展开说明**：

- 从定义上看，需要旧值用watch依赖多用watchEffect，这是认识 watch 与 watchEffect 的出发点。
- 从方案B的特点看，它会影响到我们如何正确地使用和设计相关功能。
- 与其他知识点关联时，watch 与 watchEffect 通常与相邻主题配合使用，共同解决四、计算属性与侦听器中的一类问题。
- 容易忽略的一点是：需要旧值用watch依赖多用watchEffect 的前提条件与适用边界，脱离场景谈论优劣没有意义。

**要点小结**：记住「需要旧值用watch依赖多用watchEffect」这一句，就抓住了这个知识点的关键。

**常见追问**：

- 问：为什么说「需要旧值用watch依赖多用watchEffect」重要？
- 答：因为它直接决定了 watch 与 watchEffect 在方案B的特点上的表现，是理解该知识点的核心。
- 问：「需要旧值用watch依赖多用watchEffect」有没有例外情况？
- 答：有。具体要结合业务场景判断，尤其要注意前面提到的适用边界。

**关联记忆**：把「需要旧值用watch依赖多用watchEffect」与 选型依据 联系起来思考，能帮助你从多个角度掌握 watch 与 watchEffect。


---

## 3. 深度剖析：三个关键角度

### 3.1 方案A的特点

围绕 **watch 与 watchEffect** 的方案A的特点，可以从以下几个层面理解：

1. **是什么**：watch明确监听源watchEffect自动收集。
2. **为什么**：watch能拿新旧值watchEffect不能 —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 watch 与 watchEffect 在实际场景中如何体现。
4. **注意什么**：watch默认懒执行watchEffect立即执行。

> 提示：把「方案A的特点」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 四、计算属性与侦听器 的知识体系中，watch 与 watchEffect 的方案A的特点不是孤立的。它既依赖于 watch明确监听源watchEffect自动收集 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「watch能拿新旧值watchEffect不能」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 watch 与 watchEffect 的方案A的特点与相邻概念混淆。关键区别在于：watch默认懒执行watchEffect立即执行。抓住这一区别，就能在面试和实践中准确表达。


### 3.2 方案B的特点

围绕 **watch 与 watchEffect** 的方案B的特点，可以从以下几个层面理解：

1. **是什么**：watch明确监听源watchEffect自动收集。
2. **为什么**：watch能拿新旧值watchEffect不能 —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 watch 与 watchEffect 在实际场景中如何体现。
4. **注意什么**：watch默认懒执行watchEffect立即执行。

> 提示：把「方案B的特点」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 四、计算属性与侦听器 的知识体系中，watch 与 watchEffect 的方案B的特点不是孤立的。它既依赖于 watch明确监听源watchEffect自动收集 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「watch能拿新旧值watchEffect不能」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 watch 与 watchEffect 的方案B的特点与相邻概念混淆。关键区别在于：watch默认懒执行watchEffect立即执行。抓住这一区别，就能在面试和实践中准确表达。


### 3.3 选型依据

围绕 **watch 与 watchEffect** 的选型依据，可以从以下几个层面理解：

1. **是什么**：watch明确监听源watchEffect自动收集。
2. **为什么**：watch能拿新旧值watchEffect不能 —— 这是它存在的价值。
3. **怎么做**：结合下面的代码示例，观察 watch 与 watchEffect 在实际场景中如何体现。
4. **注意什么**：watch默认懒执行watchEffect立即执行。

> 提示：把「选型依据」和前面的要点对照记忆，能形成更完整的知识网络。

**展开论述**：在 四、计算属性与侦听器 的知识体系中，watch 与 watchEffect 的选型依据不是孤立的。它既依赖于 watch明确监听源watchEffect自动收集 这个基础，又会影响到后续更复杂的应用。例如在处理实际问题时，能否正确判断「watch能拿新旧值watchEffect不能」，往往决定了方案是否合理。

**易混淆点辨析**：很多人会把 watch 与 watchEffect 的选型依据与相邻概念混淆。关键区别在于：watch默认懒执行watchEffect立即执行。抓住这一区别，就能在面试和实践中准确表达。


---

## 3A. 典型应用场景

**watch 与 watchEffect** 在以下场景中经常被用到：

### 场景1：日常开发中的基础用法

- 背景：在四、计算属性与侦听器相关开发中，这类场景十分常见。
- 做法：运用「watch明确监听源watchEffect自动收集」这一要点来处理。
- 关键：注意 方案A的特点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景2：复杂业务场景下的进阶应用

- 背景：在四、计算属性与侦听器相关开发中，这类场景十分常见。
- 做法：运用「watch能拿新旧值watchEffect不能」这一要点来处理。
- 关键：注意 方案B的特点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景3：性能优化与问题排查

- 背景：在四、计算属性与侦听器相关开发中，这类场景十分常见。
- 做法：运用「watch默认懒执行watchEffect立即执行」这一要点来处理。
- 关键：注意 选型依据，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

### 场景4：面试中被重点考察的场景

- 背景：在四、计算属性与侦听器相关开发中，这类场景十分常见。
- 做法：运用「watch更精确watchEffect更简洁」这一要点来处理。
- 关键：注意 方案A的特点，避免常见误区。
- 结果：正确应用后，能让代码更清晰、行为更可预期。

---

## 4. 代码示例

下面通过代码直观展示 **watch 与 watchEffect**：

```js
import { ref, watch } from 'vue'
const count = ref(0)
watch(count, (nv, ov) => {
  console.log('从', ov, '变为', nv)
}, { immediate: true, deep: false })
```

**代码解读**：

- 上述示例围绕「watch 与 watchEffect」展开，体现了 watch明确监听源watchEffect自动收集。
- 关注 方案A的特点 相关的部分，这是本层次（横向对比与选型）的重点。
- 建议亲手运行并修改代码，观察行为变化，加深理解。

---

## 5. 正例与反例对照

### ✅ 推荐做法

- 遵循「watch明确监听源watchEffect自动收集」的原理来使用 watch 与 watchEffect。
- 结合 方案B的特点 选择合适的使用方式。
- 在理解 watch能拿新旧值watchEffect不能 的基础上做设计决策。

### ❌ 常见错误

- 只记住表面用法，不理解「watch默认懒执行watchEffect立即执行」背后的原因。
- 忽视 选型依据，导致在不合适的场景误用。
- 脱离 四、计算属性与侦听器 的整体语境孤立记忆，无法灵活运用。

---

## 6. 面试高频问答

### Q1：watch 与 watchEffect与同类方案相比有什么区别？

**答**：核心区别在于：watch明确监听源watchEffect自动收集。而watch能拿新旧值watchEffect不能则是它在另一维度的特点。选型时需要结合具体场景权衡。


### Q2：什么场景下应该选择watch 与 watchEffect？

**答**：当业务场景符合watch默认懒执行watchEffect立即执行的特征时，选择它是合适的。反之则应考虑替代方案。


### Q3：watch 与 watchEffect有哪些优缺点？

**答**：优点体现在watch明确监听源watchEffect自动收集；需要注意的是watch能拿新旧值watchEffect不能。综合来看，没有银弹，需按场景取舍。


---

## 7. 知识网络串联

**watch 与 watchEffect** 不是孤立的知识点，它与以下内容相关联：

- **上游**：四、计算属性与侦听器 的基础概念，是理解 watch 与 watchEffect 的前提。
- **本主题**：watch明确监听源watchEffect自动收集。
- **下游**：更进阶的应用与面试追问，对应本主题的后续层次（编号 000199）。
- **横向**：同模块中的其他主题，与 watch 与 watchEffect 共同构成完整知识体系。

把 watch 与 watchEffect 放进这张网络中记忆，比孤立背诵更有效。

---

## 8. 巩固思考题

1. 请用一句话概括 watch 与 watchEffect 的核心思想。
2. watch能拿新旧值watchEffect不能 —— 这句话在实际代码中如何体现？
3. 如果场景中不满足「watch默认懒执行watchEffect立即执行」的前提，会发生什么？
4. 尝试不看书，完整复述 watch 与 watchEffect 在「横向对比与选型」层次的全部要点。

---

## 9. 本篇章小结

- watch 与 watchEffect的核心结论：watch明确监听源watchEffect自动收集。
- 本篇从「横向对比与选型」层次展开，重点讲了方案A的特点、方案B的特点和选型依据。
- 已掌握的标志：能结合代码说明 watch 与 watchEffect 的行为，并能回答上述面试题。

- **下一步**：编号 000199，或回到 `README.md` 按顺序推进。

> 本文档基于主题知识库结构化整理，核心要点经过归纳；建议结合实战与官方文档持续深化。

---

## 10. 核心要点速记卡

下面把 **watch 与 watchEffect** 的要点整理成速记卡，便于复习时快速回顾（对应层次：横向对比与选型）。

### 卡片 1：watch明确监听源watchEffect自动收集

- **关键词**：watch明确监听源watchEffect自动收
- **一句话**：watch 与 watchEffect —— watch明确监听源watchEffect自动收集。
- **本层次视角**：从「横向对比与选型」看，重点是 方案A的特点。
- **记忆锚点**：记住「watch明确监听源watchEffect自动收集」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案B的特点。
- **自测**：能否用 30 秒讲清楚「watch明确监听源watchEffect自动收集」？

### 卡片 2：watch能拿新旧值watchEffect不能

- **关键词**：watch能拿新旧值watchEffect不能
- **一句话**：watch 与 watchEffect —— watch能拿新旧值watchEffect不能。
- **本层次视角**：从「横向对比与选型」看，重点是 方案B的特点。
- **记忆锚点**：记住「watch能拿新旧值watchEffect不能」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 选型依据。
- **自测**：能否用 30 秒讲清楚「watch能拿新旧值watchEffect不能」？

### 卡片 3：watch默认懒执行watchEffect立即执行

- **关键词**：watch默认懒执行watchEffect立即执
- **一句话**：watch 与 watchEffect —— watch默认懒执行watchEffect立即执行。
- **本层次视角**：从「横向对比与选型」看，重点是 选型依据。
- **记忆锚点**：记住「watch默认懒执行watchEffect立即执行」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案A的特点。
- **自测**：能否用 30 秒讲清楚「watch默认懒执行watchEffect立即执行」？

### 卡片 4：watch更精确watchEffect更简洁

- **关键词**：watch更精确watchEffect更简洁
- **一句话**：watch 与 watchEffect —— watch更精确watchEffect更简洁。
- **本层次视角**：从「横向对比与选型」看，重点是 方案A的特点。
- **记忆锚点**：记住「watch更精确watchEffect更简洁」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 方案B的特点。
- **自测**：能否用 30 秒讲清楚「watch更精确watchEffect更简洁」？

### 卡片 5：需要旧值用watch依赖多用watchEffect

- **关键词**：需要旧值用watch依赖多用watchEffec
- **一句话**：watch 与 watchEffect —— 需要旧值用watch依赖多用watchEffect。
- **本层次视角**：从「横向对比与选型」看，重点是 方案B的特点。
- **记忆锚点**：记住「需要旧值用watch依赖多用watchEffect」，答题时先说结论，再展开。
- **易错提醒**：不要忽略 选型依据。
- **自测**：能否用 30 秒讲清楚「需要旧值用watch依赖多用watchEffect」？

---

## 11. 综合自测与复盘

### 自测一：核心概念复述

> 题目：请完整复述 watch 与 watchEffect 在「横向对比与选型」层次的核心内容。

**参考答案要点**：

- watch明确监听源watchEffect自动收集
- watch能拿新旧值watchEffect不能
- watch默认懒执行watchEffect立即执行
- watch更精确watchEffect更简洁
- 需要旧值用watch依赖多用watchEffect

### 自测二：要点应用

> 题目：结合 方案A的特点 说明 watch明确监听源watchEffect自动收集 在实际中的体现。

**答题思路**：先给出结论「watch明确监听源watchEffect自动收集」，
再从 方案B的特点 角度展开，最后用代码示例佐证。

### 自测三：避坑分析

> 题目：使用 watch 与 watchEffect 时有哪些常见误区？

**答题思路**：重点指出「watch默认懒执行watchEffect立即执行」相关的误区，
并说明在 选型依据 上应如何规避。

### 复盘清单

- [ ] 我已理解：watch明确监听源watchEffect自动收集
- [ ] 我已理解：watch能拿新旧值watchEffect不能
- [ ] 我已理解：watch默认懒执行watchEffect立即执行
- [ ] 我已理解：watch更精确watchEffect更简洁
- [ ] 我已理解：需要旧值用watch依赖多用watchEffect

完成以上自测，说明你已经掌握 watch 与 watchEffect 的「横向对比与选型」层次。

---

## 12. 分层讲解补充

### 补充 1：watch明确监听源watchEffect自动收集 的理解路径

1. **初识**：watch明确监听源watchEffect自动收集。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「watch明确监听源watchEffect自动收集」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 四、计算属性与侦听器 的其他知识关联记忆。

### 补充 2：watch能拿新旧值watchEffect不能 的理解路径

1. **初识**：watch能拿新旧值watchEffect不能。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「watch能拿新旧值watchEffect不能」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 四、计算属性与侦听器 的其他知识关联记忆。

### 补充 3：watch默认懒执行watchEffect立即执行 的理解路径

1. **初识**：watch默认懒执行watchEffect立即执行。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「watch默认懒执行watchEffect立即执行」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 四、计算属性与侦听器 的其他知识关联记忆。

### 补充 4：watch更精确watchEffect更简洁 的理解路径

1. **初识**：watch更精确watchEffect更简洁。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「watch更精确watchEffect更简洁」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 四、计算属性与侦听器 的其他知识关联记忆。

### 补充 5：需要旧值用watch依赖多用watchEffect 的理解路径

1. **初识**：需要旧值用watch依赖多用watchEffect。
2. **理解**：结合 方案A的特点 弄懂它为什么成立。
3. **应用**：在代码中验证「需要旧值用watch依赖多用watchEffect」。
4. **深化**：思考它在 选型依据 上的表现。
5. **串联**：与 四、计算属性与侦听器 的其他知识关联记忆。

---

## 13. 巩固强化（第 1 轮）

围绕 **watch 与 watchEffect** 的「横向对比与选型」层次，再做一轮强化记忆：

### 13.1 再看「watch明确监听源watchEffect自动收集」

- 结论：watch明确监听源watchEffect自动收集。
- 本层次（横向对比与选型）关注：选型依据。
- 自问：我能举出一个体现「watch明确监听源watchEffect自动收集」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。

### 13.2 再看「watch能拿新旧值watchEffect不能」

- 结论：watch能拿新旧值watchEffect不能。
- 本层次（横向对比与选型）关注：方案A的特点。
- 自问：我能举出一个体现「watch能拿新旧值watchEffect不能」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。

### 13.3 再看「watch默认懒执行watchEffect立即执行」

- 结论：watch默认懒执行watchEffect立即执行。
- 本层次（横向对比与选型）关注：方案B的特点。
- 自问：我能举出一个体现「watch默认懒执行watchEffect立即执行」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。

### 13.4 再看「watch更精确watchEffect更简洁」

- 结论：watch更精确watchEffect更简洁。
- 本层次（横向对比与选型）关注：选型依据。
- 自问：我能举出一个体现「watch更精确watchEffect更简洁」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。

### 13.5 再看「需要旧值用watch依赖多用watchEffect」

- 结论：需要旧值用watch依赖多用watchEffect。
- 本层次（横向对比与选型）关注：方案A的特点。
- 自问：我能举出一个体现「需要旧值用watch依赖多用watchEffect」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。

---

## 14. 巩固强化（第 2 轮）

围绕 **watch 与 watchEffect** 的「横向对比与选型」层次，再做一轮强化记忆：

### 14.1 再看「watch明确监听源watchEffect自动收集」

- 结论：watch明确监听源watchEffect自动收集。
- 本层次（横向对比与选型）关注：方案A的特点。
- 自问：我能举出一个体现「watch明确监听源watchEffect自动收集」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。

### 14.2 再看「watch能拿新旧值watchEffect不能」

- 结论：watch能拿新旧值watchEffect不能。
- 本层次（横向对比与选型）关注：方案B的特点。
- 自问：我能举出一个体现「watch能拿新旧值watchEffect不能」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。

### 14.3 再看「watch默认懒执行watchEffect立即执行」

- 结论：watch默认懒执行watchEffect立即执行。
- 本层次（横向对比与选型）关注：选型依据。
- 自问：我能举出一个体现「watch默认懒执行watchEffect立即执行」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。

### 14.4 再看「watch更精确watchEffect更简洁」

- 结论：watch更精确watchEffect更简洁。
- 本层次（横向对比与选型）关注：方案A的特点。
- 自问：我能举出一个体现「watch更精确watchEffect更简洁」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。

### 14.5 再看「需要旧值用watch依赖多用watchEffect」

- 结论：需要旧值用watch依赖多用watchEffect。
- 本层次（横向对比与选型）关注：方案B的特点。
- 自问：我能举出一个体现「需要旧值用watch依赖多用watchEffect」的例子吗？
- 提示：结合 四、计算属性与侦听器 的知识背景理解。
