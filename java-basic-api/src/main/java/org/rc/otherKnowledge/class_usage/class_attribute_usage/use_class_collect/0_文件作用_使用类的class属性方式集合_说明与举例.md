# 类的 class 属性（java.lang.Class）API 使用示例集合

本目录中的每个 Java 文件对应 `java.lang.Class`（JDK 17）的一个公开 API，
类名格式：`Api序号_方法名.java`。每个文件都有详细的中文注释与可直接运行的 `main` 方法。

> 目录名与包名已统一为合法 Java 标识符：`use_class_collect`，package 声明与物理路径一致，可直接在 IDE 中运行。
> 继承自 `java.lang.Object` 的通用方法（equals/hashCode/getClass/wait/notify 等）不属于 Class 特有 API，不在本集合内；
> `toString()` 因被 Class 重写，故单独列出。

## 一、API 分类总览

| 分类 | 说明 |
| --- | --- |
| A | 名称与字符串表示 |
| B | 类加载器 / 模块 / 包 |
| C | 继承 / 泛型 / 数组类型 |
| D | 类型判定 |
| E | 反射：字段 / 方法 / 构造器 |
| F | 注解相关 |
| G | 声明边界 / 嵌套 / 封闭 |
| H | 实例化与类型转换 |
| I | 资源 / 安全 / 常量描述 |

## 二、逐 API 索引

| 序号 | API | 分类 | 一句话作用 | 文件 |
| --- | --- | --- | --- | --- |
| 1 | `getName` | A. 名称与字符串表示 | 返回 Class 对象所表示实体的“二进制名” | `Api01_getName.java` |
| 2 | `getSimpleName` | A. 名称与字符串表示 | 返回源码中的“简单名”：不带包名，嵌套类只取最后一段，数组保留 []，基本类型直接返回关键字 | `Api02_getSimpleName.java` |
| 3 | `getCanonicalName` | A. 名称与字符串表示 | 返回“规范名”：Java 源码中可书写的全限定名，嵌套类用点号分隔，数组用 [] 写法 | `Api03_getCanonicalName.java` |
| 4 | `getTypeName` | A. 名称与字符串表示 | Class 实现的 java.lang.reflect.Type 接口中的方法，返回“类型名” | `Api04_getTypeName.java` |
| 5 | `toString` | A. 名称与字符串表示 | Class 重写了 Object.toString()，用 "class " 或 "interface " 加二进制名描述自身；数组和基本类型则用特殊写法 | `Api05_toString.java` |
| 6 | `toGenericString` | A. 名称与字符串表示 | 返回包含修饰符、类型参数和泛型信息的完整声明式字符串，比 toString() 信息更全 | `Api06_toGenericString.java` |
| 7 | `getClassLoader` | B. 类加载器 / 模块 / 包 | 返回加载该类的类加载器 | `Api07_getClassLoader.java` |
| 8 | `getModule` | B. 类加载器 / 模块 / 包 | 返回该类所属的模块（JDK 9 引入模块化后的概念） | `Api08_getModule.java` |
| 9 | `getPackage` | B. 类加载器 / 模块 / 包 | 返回该类所属的 Package 对象（含包名、规范标题、版本等元数据） | `Api09_getPackage.java` |
| 10 | `getPackageName` | B. 类加载器 / 模块 / 包 | 返回包名的字符串形式（JDK 9 加入），不依赖 Package 对象 | `Api10_getPackageName.java` |
| 11 | `getSuperclass` | C. 继承 / 泛型 / 数组类型 | 返回直接父类的 Class 对象；接口、Object、基本类型返回 null | `Api11_getSuperclass.java` |
| 12 | `getGenericSuperclass` | C. 继承 / 泛型 / 数组类型 | 返回带泛型信息的直接父类 Type；若父类没有泛型，结果与 getSuperclass() 等价 | `Api12_getGenericSuperclass.java` |
| 13 | `getInterfaces` | C. 继承 / 泛型 / 数组类型 | 返回该类“直接实现/继承”的接口数组，不含父接口的上层接口 | `Api13_getInterfaces.java` |
| 14 | `getGenericInterfaces` | C. 继承 / 泛型 / 数组类型 | 返回带泛型信息的直接接口 Type 数组 | `Api14_getGenericInterfaces.java` |
| 15 | `getTypeParameters` | C. 继承 / 泛型 / 数组类型 | 返回类声明上的泛型类型变量（如 Map<K,V> 中的 K 和 V），来自 GenericDeclaration 接口 | `Api15_getTypeParameters.java` |
| 16 | `getComponentType` | C. 继承 / 泛型 / 数组类型 | 若 Class 表示数组，返回数组元素类型；否则返回 null | `Api16_getComponentType.java` |
| 17 | `arrayType` | C. 继承 / 泛型 / 数组类型 | 返回“以当前类型为元素”的数组类型 Class，是 getComponentType() 的逆操作（JDK 12 加入） | `Api17_arrayType.java` |
| 18 | `componentType` | C. 继承 / 泛型 / 数组类型 | Constable/TypeDescriptor 体系中的方法（JDK 12 加入），功能与 getComponentType() 相同：取数组的元素类型 | `Api18_componentType.java` |
| 19 | `isInstance` | D. 类型判定 | 判断 obj 是否是当前 Class 所表示类型的实例，等价于运行时的 instanceof 运算符 | `Api19_isInstance.java` |
| 20 | `isAssignableFrom` | D. 类型判定 | 判断当前类型是否可以接收 cls 类型的实例，即“当前类型 ← cls”的赋值是否合法 | `Api20_isAssignableFrom.java` |
| 21 | `isInterface` | D. 类型判定 | 判断当前 Class 是否表示接口 | `Api21_isInterface.java` |
| 22 | `isArray` | D. 类型判定 | 判断当前 Class 是否表示数组类型 | `Api22_isArray.java` |
| 23 | `isPrimitive` | D. 类型判定 | 判断当前 Class 是否表示基本类型（8 种基本类型 + void） | `Api23_isPrimitive.java` |
| 24 | `isAnnotation` | D. 类型判定 | 判断当前 Class 是否表示注解类型（@interface） | `Api24_isAnnotation.java` |
| 25 | `isSynthetic` | D. 类型判定 | 判断该类是否为编译器生成的“合成类”：源码中没有直接对应的声明，典型例子是 Lambda 表达式运行时生成的类 | `Api25_isSynthetic.java` |
| 26 | `isEnum` | D. 类型判定 | 判断当前 Class 是否表示枚举类型 | `Api26_isEnum.java` |
| 27 | `isRecord` | D. 类型判定 | 判断当前 Class 是否是 record 记录类（JDK 16 正式加入） | `Api27_isRecord.java` |
| 28 | `isSealed` | D. 类型判定 | 判断当前类/接口是否是密封类型（JDK 17 正式加入），即用 sealed + permits 限制了子类型 | `Api28_isSealed.java` |
| 29 | `isAnonymousClass` | D. 类型判定 | 判断当前 Class 是否是匿名类（new 接口/类() {} 创建的无名字类） | `Api29_isAnonymousClass.java` |
| 30 | `isLocalClass` | D. 类型判定 | 判断当前 Class 是否是局部类：在方法或构造器内部声明的类 | `Api30_isLocalClass.java` |
| 31 | `isMemberClass` | D. 类型判定 | 判断当前 Class 是否是成员类：直接声明在另一个类内部的类（静态或非静态） | `Api31_isMemberClass.java` |
| 32 | `isHidden` | D. 类型判定 | 判断当前 Class 是否是“隐藏类”：由 Lookup.defineHiddenClass 或 Lambda 表达式运行时生成、不能被其他类按名字引用的类（JDK 15+） | `Api32_isHidden.java` |
| 33 | `getFields` | E. 反射：字段 / 方法 / 构造器 | 返回所有 public 字段，包括从父类和接口继承来的 public 字段 | `Api33_getFields.java` |
| 34 | `getField` | E. 反射：字段 / 方法 / 构造器 | 按名字返回 public 字段（含继承字段），找不到抛 NoSuchFieldException | `Api34_getField.java` |
| 35 | `getDeclaredFields` | E. 反射：字段 / 方法 / 构造器 | 返回本类声明的全部字段（public/protected/默认/private），但不包含父类字段 | `Api35_getDeclaredFields.java` |
| 36 | `getDeclaredField` | E. 反射：字段 / 方法 / 构造器 | 按名字返回本类声明的字段（不限访问权限），找不到抛 NoSuchFieldException | `Api36_getDeclaredField.java` |
| 37 | `getMethods` | E. 反射：字段 / 方法 / 构造器 | 返回所有 public 方法，包括从父类/接口继承的 public 方法 | `Api37_getMethods.java` |
| 38 | `getMethod` | E. 反射：字段 / 方法 / 构造器 | 按方法名 + 参数类型查找 public 方法（含继承方法），找不到抛 NoSuchMethodException | `Api38_getMethod.java` |
| 39 | `getDeclaredMethods` | E. 反射：字段 / 方法 / 构造器 | 返回本类声明的全部方法（含 private/protected/默认权限），不含父类方法 | `Api39_getDeclaredMethods.java` |
| 40 | `getDeclaredMethod` | E. 反射：字段 / 方法 / 构造器 | 按名字和参数类型返回本类声明的方法（不限访问权限） | `Api40_getDeclaredMethod.java` |
| 41 | `getConstructors` | E. 反射：字段 / 方法 / 构造器 | 返回本类所有 public 构造器 | `Api41_getConstructors.java` |
| 42 | `getConstructor` | E. 反射：字段 / 方法 / 构造器 | 按参数类型返回本类的 public 构造器，找不到抛 NoSuchMethodException | `Api42_getConstructor.java` |
| 43 | `getDeclaredConstructors` | E. 反射：字段 / 方法 / 构造器 | 返回本类声明的全部构造器，包括 private/protected/默认权限 | `Api43_getDeclaredConstructors.java` |
| 44 | `getDeclaredConstructor` | E. 反射：字段 / 方法 / 构造器 | 按参数类型返回本类声明的构造器（含 private） | `Api44_getDeclaredConstructor.java` |
| 45 | `getClasses` | E. 反射：字段 / 方法 / 构造器 | 返回本类及其父类中所有 public 成员类/接口（含继承的 public 嵌套类型） | `Api45_getClasses.java` |
| 46 | `getDeclaredClasses` | E. 反射：字段 / 方法 / 构造器 | 返回本类声明的全部成员类/接口（含 private），不含从父类继承的成员类型 | `Api46_getDeclaredClasses.java` |
| 47 | `getRecordComponents` | E. 反射：字段 / 方法 / 构造器 | 返回 record 记录类的组件列表（JDK 16+），每个组件含名字、类型、getter、注解信息 | `Api47_getRecordComponents.java` |
| 48 | `getEnumConstants` | E. 反射：字段 / 方法 / 构造器 | 返回枚举类的全部常量数组，顺序按声明顺序；非枚举类返回 null | `Api48_getEnumConstants.java` |
| 49 | `getModifiers` | E. 反射：字段 / 方法 / 构造器 | 返回类声明的修饰符编码（int 位掩码），用 java.lang.reflect.Modifier 解码 | `Api49_getModifiers.java` |
| 50 | `getAnnotation` | F. 注解相关 | 返回本类上指定类型的注解对象；若该注解具有 @Inherited 且父类上有，也会被返回 | `Api50_getAnnotation.java` |
| 51 | `getDeclaredAnnotation` | F. 注解相关 | 只返回本类上直接声明的指定注解，不查找父类（即使注解带 @Inherited） | `Api51_getDeclaredAnnotation.java` |
| 52 | `getAnnotations` | F. 注解相关 | 返回本类上的全部注解，包括从父类继承来的 @Inherited 注解 | `Api52_getAnnotations.java` |
| 53 | `getDeclaredAnnotations` | F. 注解相关 | 返回本类上直接声明的全部注解，不含继承注解 | `Api53_getDeclaredAnnotations.java` |
| 54 | `getAnnotationsByType` | F. 注解相关 | 按类型取注解数组，专门用于处理“可重复注解”：会把容器注解展开成多个实例 | `Api54_getAnnotationsByType.java` |
| 55 | `getDeclaredAnnotationsByType` | F. 注解相关 | 与 getAnnotationsByType() 类似，但只考虑本类直接声明的注解（含可重复注解展开），不查父类 | `Api55_getDeclaredAnnotationsByType.java` |
| 56 | `isAnnotationPresent` | F. 注解相关 | 判断本类上是否存在指定类型的注解（等价于 getAnnotation(...) != null） | `Api56_isAnnotationPresent.java` |
| 57 | `getDeclaringClass` | G. 声明边界 / 嵌套 / 封闭 | 返回声明当前类的外部类；只有“成员类/接口/enum/record”才有 declaring class | `Api57_getDeclaringClass.java` |
| 58 | `getEnclosingClass` | G. 声明边界 / 嵌套 / 封闭 | 返回“包围当前类声明”的类：成员类、局部类、匿名类都有值 | `Api58_getEnclosingClass.java` |
| 59 | `getEnclosingMethod` | G. 声明边界 / 嵌套 / 封闭 | 若当前类是局部类或匿名类且定义在方法中，返回包围它的方法 Method；否则返回 null | `Api59_getEnclosingMethod.java` |
| 60 | `getEnclosingConstructor` | G. 声明边界 / 嵌套 / 封闭 | 若当前类是定义在构造器内部的局部类/匿名类，返回该构造器；否则返回 null | `Api60_getEnclosingConstructor.java` |
| 61 | `getNestHost` | G. 声明边界 / 嵌套 / 封闭 | 返回“嵌套宿主”：同一 nest 中的内外类共享私有访问权限（JDK 11 引入 nestmates） | `Api61_getNestHost.java` |
| 62 | `getNestMembers` | G. 声明边界 / 嵌套 / 封闭 | 返回同一 nest 中的全部类：第一个元素固定是 nest host（宿主类本身） | `Api62_getNestMembers.java` |
| 63 | `isNestmateOf` | G. 声明边界 / 嵌套 / 封闭 | 判断两个类是否属于同一个 nest（可互相访问彼此 private 成员） | `Api63_isNestmateOf.java` |
| 64 | `getPermittedSubclasses` | G. 声明边界 / 嵌套 / 封闭 | 返回 sealed 类/接口显式允许的直接子类数组；非 sealed 类型返回 null | `Api64_getPermittedSubclasses.java` |
| 65 | `getAnnotatedSuperclass` | G. 声明边界 / 嵌套 / 封闭 | 返回带类型注解的父类信息；JDK 8 类型注解体系的一部分，可读取 extends 子句上的注解 | `Api65_getAnnotatedSuperclass.java` |
| 66 | `getAnnotatedInterfaces` | G. 声明边界 / 嵌套 / 封闭 | 返回带类型注解的直接接口数组，对应 implements/extends 接口子句上的类型注解 | `Api66_getAnnotatedInterfaces.java` |
| 67 | `newInstance` | H. 实例化与类型转换 | 调用无参构造器创建该类的实例，等价于 clazz.getDeclaredConstructor().newInstance() | `Api67_newInstance.java` |
| 68 | `cast` | H. 实例化与类型转换 | 把 obj 强制转换为当前 Class 表示的类型，等价于 (T) obj，但可以在运行时动态指定目标类型 | `Api68_cast.java` |
| 69 | `asSubclass` | H. 实例化与类型转换 | 把当前 Class 对象“收窄”为指定父类的子类 Class，用于泛型工程中保留类型信息 | `Api69_asSubclass.java` |
| 70 | `getResource` | I. 资源 / 安全 / 常量描述 | 按相对于当前类包路径的名字查找资源，返回 URL；名字以 / 开头表示从 classpath 根开始 | `Api70_getResource.java` |
| 71 | `getResourceAsStream` | I. 资源 / 安全 / 常量描述 | 与 getResource() 查找规则相同，但直接返回输入流，省去调用方自己 openStream() | `Api71_getResourceAsStream.java` |
| 72 | `getProtectionDomain` | I. 资源 / 安全 / 常量描述 | 返回该类的保护域，包含 CodeSource（来自哪个 jar/目录）、权限集合、类加载器等安全信息 | `Api72_getProtectionDomain.java` |
| 73 | `getSigners` | I. 资源 / 安全 / 常量描述 | 返回加载该类时记录的签名者数组（jar 签名证书持有者）；未签名返回 null | `Api73_getSigners.java` |
| 74 | `desiredAssertionStatus` | I. 资源 / 安全 / 常量描述 | 返回“如果现在初始化该类，assert 语句是否会被启用”的期望状态 | `Api74_desiredAssertionStatus.java` |
| 75 | `forName` | I. 资源 / 安全 / 常量描述 | 按全限定名在运行时加载类，返回对应 Class 对象 | `Api75_forName.java` |
| 76 | `descriptorString` | I. 资源 / 安全 / 常量描述 | 返回 JVM 字段描述符字符串（JDK 12 加入，来自 TypeDescriptor 接口） | `Api76_descriptorString.java` |
| 77 | `describeConstable` | I. 资源 / 安全 / 常量描述 | 返回该 Class 的 ConstantDesc 描述（JDK 12 加入的 Constable 接口方法），用于 class-file API 常量池 | `Api77_describeConstable.java` |

## 三、阅读建议

1. 先按分类浏览，A～D 是元数据与类型判定，E～F 是反射与注解，G～I 是较高级的场景。
2. 每个文件的类级 Javadoc 给出：方法签名、作用、返回值语义、典型场景、注意事项。
3. `main` 方法按步骤演示，注释解释每一步为什么这么写以及预期输出。
4. 直接用 JDK 17 编译运行：`javac -encoding UTF-8 Api01_getName.java`，`java Api01_getName`。
