# 获取类的 class 属性（Class 对象）的方式集合

本目录收录 Java 中获取 `Class` 对象的各种方式，每种方式一个独立示例类，均带详细注释。

## 文件清单

| 文件 | 方式 | 是否触发初始化 | 编译期/运行时 |
|------|------|----------------|---------------|
| `Way1_ClassLiteral.java` | `类名.class` 类字面常量 | 否 | 编译期 |
| `Way2_ObjectGetClass.java` | `对象.getClass()` | 是（对象已创建） | 运行时 |
| `Way3_ClassForName.java` | `Class.forName("全限定名")` | 是（默认） | 运行时 |
| `Way4_ClassForNameWithParams.java` | `Class.forName(name, initialize, loader)` | 可控 | 运行时 |
| `Way5_ClassLoaderLoadClass.java` | `ClassLoader.loadClass("全限定名")` | 否 | 运行时 |
| `Way6_PrimitiveAndVoidClass.java` | 基本类型与 `void` 的 `.class` | 否 | 编译期 |
| `Way7_WrapperTypeField.java` | 包装类 `.TYPE` 常量 | 否 | 编译期 |
| `Way8_ArrayClass.java` | 数组的 `.class`（含 forName 反向获取） | 否 | 编译期 |
| `Way9_IndirectFromReflection.java` | 反射 API 间接获取（`getType()` 等） | 否 | 运行时 |
| `GetClassSummary.java` | 9 种方式汇总对比 + 初始化行为验证 | — | — |

## 核心结论

1. **唯一性**：同一类型在同一个类加载器下只有一个 `Class` 对象，与获取方式无关。
   - `"abc".getClass() == String.class` → `true`
   - `Integer.TYPE == int.class` → `true`
2. **初始化差异**：
   - 不触发初始化（被动引用）：`类名.class`、`ClassLoader.loadClass()`、`Class.forName(name, false, loader)`、基本类型/数组 `.class`。
   - 触发初始化（主动引用）：`Class.forName(name)` 默认、`new`、访问非常量静态字段、调用静态方法。
   - `对象.getClass()`：对象已存在，说明类早已初始化。
3. **基本类型 vs 包装类**：`int.class != Integer.class`，但 `Integer.TYPE == int.class`。
4. **数组 Class 名**：`int[].class.getName()` 为 `[I`，`String[].class.getName()` 为 `[Ljava.lang.String;`。

## 包与目录说明

目录名与包名现已统一为合法的 Java 标识符（连字符已改为下划线），
源文件 `package` 声明与物理路径完全一致：
`org.rc.otherKnowledge.class_usage.class_attribute_usage.get_class_collect`。
因此可以直接在 IntelliJ IDEA 中对任意示例类右键 Run main 方法。
