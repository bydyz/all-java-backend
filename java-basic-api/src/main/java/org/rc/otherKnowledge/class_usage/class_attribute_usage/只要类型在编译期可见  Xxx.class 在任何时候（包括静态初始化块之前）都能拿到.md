# 详解"类型在编译期可见，`Xxx.class` 在任何时候都能拿到"

## 一、这句话到底在说什么？

先拆成两个关键词：

| 关键词 | 含义 |
|--------|------|
| **编译期可见** | 编译器**能找到这个类型的定义**（源码或 class 文件在 classpath 上）。也就是你能写出 `Foo` 这个标识符，IDE 不报错。 |
| **任何时候都能拿到** | 不需要 `new` 对象、不需要类被初始化（static 块没执行）、不需要方法被调用——**只要 JVM 已经把类加载进来（加载阶段），Class 对象就存在了**。 |

核心原理：JVM 加载一个类要经过 **加载 → 验证 → 准备 → 解析 → 初始化** 五步。`Class` 对象是在**第一步"加载"**就创建好的，而 `static {}` 块是在**最后一步"初始化"**才执行。所以：

> **`Class` 对象的诞生，远早于 static 块。**

---

## 二、代码证明："任何时候"都能拿到

### 证明 1：程序启动第一行就能拿到

```java
public class FirstLineDemo {
    public static void main(String[] args) {
        // 程序刚启动，什么都没做，第一行就能拿到
        Class<?> c1 = String.class;
        Class<?> c2 = java.util.ArrayList.class;
        Class<?> c3 = int.class;
        System.out.println(c1);  // class java.lang.String
        System.out.println(c2);  // class java.util.ArrayList
        System.out.println(c3);  // int
    }
}
```

不需要 `new String()`，不需要任何对象存在，`String.class` 直接可用。

---

### 证明 2：在**静态初始化块里**，拿到另一个**尚未初始化**的类的 Class 对象 ⭐

这是最能说明"包括静态初始化块之前"的例子：

```java
class Target {
    static {
        System.out.println("[Target] 静态块执行 —— Target 被初始化了");
    }
}

class Host {
    static {
        System.out.println("[Host] 静态块开始");

        // 此刻 Host 正在初始化，而 Target 完全没被初始化
        // 但 Target.class 依然能拿到！
        Class<?> c = Target.class;
        System.out.println("[Host] 拿到 Target 的 Class 对象: " + c);
        System.out.println("[Host] 但注意：Target 的静态块还没执行");

        System.out.println("[Host] 静态块结束");
    }
}

public class BeforeInitDemo {
    public static void main(String[] args) {
        System.out.println("main 开始");
        new Host();                 // 触发 Host 的初始化
        System.out.println("main 结束");
    }
}
```

**输出：**
```
main 开始
[Host] 静态块开始
[Host] 拿到 Target 的 Class 对象: class Target
[Host] 但注意：Target 的静态块还没执行
[Host] 静态块结束
main 结束
```

**关键结论**：`Target` 的静态块**从头到尾都没执行**（它从未被初始化），但 `Target.class` 在 `Host` 的静态块里已经能拿到了。这就是"包括静态初始化块之前"的真正含义。

---

### 证明 3：`.class` 不触发初始化，而 `Class.forName` 默认触发

```java
class LazyInit {
    static {
        System.out.println("[LazyInit] 静态块执行 —— 被初始化");
    }
    public static int value = 42;
}

public class TriggerCompareDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("===== 使用 LazyInit.class =====");
        Class<?> c1 = LazyInit.class;
        System.out.println("拿到: " + c1);
        System.out.println("（注意上面没有打印静态块，说明没初始化）");

        System.out.println("\n===== 使用 Class.forName(全名) =====");
        Class<?> c2 = Class.forName("LazyInit");
        System.out.println("拿到: " + c2);
        System.out.println("（静态块执行了，说明初始化了）");
    }
}
```

**输出：**
```
===== 使用 LazyInit.class =====
拿到: class LazyInit
（注意上面没有打印静态块，说明没初始化）

===== 使用 Class.forName(全名) =====
[LazyInit] 静态块执行 —— 被初始化
拿到: class LazyInit
（静态块执行了，说明初始化了）
```

> 补充：`Class.forName(name, false, loader)` 第二个参数传 `false` 也可以不初始化；而 `.class` **永远不触发初始化**。

---

### 证明 4：`Xxx.class` 与"类是否已初始化"完全解耦

下面的例子说明：无论类处于哪个生命周期阶段，`.class` 都稳定可用。

```java
class Foo {
    static {
        System.out.println("[Foo] 初始化");
    }
    public static void hello() { System.out.println("hello"); }
}

public class LifecycleDemo {
    public static void main(String[] args) throws Exception {
        // 阶段 A：Foo 还没加载/初始化
        Class<?> a = Foo.class;
        System.out.println("A阶段: " + a);

        // 阶段 B：主动调用静态方法 —— 此时 Foo 才真正初始化
        Foo.hello();

        // 阶段 C：初始化完成后再拿
        Class<?> b = Foo.class;
        System.out.println("C阶段: " + b);

        System.out.println("两个 Class 对象是同一个吗? " + (a == b));  // true
    }
}
```

输出：
```
A阶段: class Foo
[Foo] 初始化
hello
C阶段: class Foo
两个 Class 对象是同一个吗? true
```

**同一个类在全 JVM 中只有一个 `Class` 对象**，无论你在初始化前还是初始化后拿，都是同一个引用。

---

## 三、什么算"编译期可见"？

| 情况 | 编译期是否可见 | 能否写 `Xxx.class` |
|------|--------------|-------------------|
| 自己项目里的类 | ✅ 可见 | ✅ 能 |
| JDK 自带类（`String`、`ArrayList`） | ✅ 可见 | ✅ 能 |
| 第三方 jar（已加入依赖） | ✅ 可见 | ✅ 能 |
| 基本类型、数组、`void` | ✅ 可见 | ✅ 能 |
| 只在**运行时才知道名字**的类 | ❌ 不可见 | ❌ 写不出标识符 |
| 运行时**动态生成**的类 | ❌ 不可见 | ❌ 编译时不存在 |

---

## 四、"类型在编译期不可见"的例子

下面这些场景，**你根本无法写出 `Xxx.class`**，只能通过反射 / `getClass()` / `Class.forName()` 等方式在运行时拿到 `Class` 对象。

---

### 例 1：类名是字符串（`Class.forName`）

编译器只看到一个 `String`，根本不知道字符串里装的是哪个类。

```java
public class Invisible1 {
    public static void main(String[] args) throws Exception {
        // 编译期只知道 className 是 String，不知道具体是哪个类
        String className = "java.util.LinkedHashMap";

        // 编译期完全"看不见" LinkedHashMap，只能运行时解析
        Class<?> c = Class.forName(className);
        System.out.println(c);                        // class java.util.LinkedHashMap
        System.out.println(c.getSuperclass());        // class java.util.HashMap
    }
}
```

> 典型应用：Spring 读 `application.properties` 里的 `xxx.class=com.foo.Bar`，用 `Class.forName` 加载。

---

### 例 2：反射链式拿到的 `Class`（父类/接口/返回类型）

```java
public class Invisible2 {
    public static void main(String[] args) throws Exception {
        Class<?> arrayList = Class.forName("java.util.ArrayList");

        // 编译期完全不知道父类是谁，运行时才知道
        Class<?> superClass = arrayList.getSuperclass();
        System.out.println("父类: " + superClass);   // class java.util.AbstractList

        // 接口同理
        for (Class<?> itf : arrayList.getInterfaces()) {
            System.out.println("接口: " + itf);
        }

        // 方法返回类型也是运行时才知道
        Class<?> returnType = arrayList.getMethod("get", int.class).getReturnType();
        System.out.println("get 返回类型: " + returnType);  // class java.lang.Object
    }
}
```

---

### 例 3：泛型擦除——拿不到泛型参数的具体 Class

**这是 Java 程序员最常踩的"编译期不可见"**：泛型类型在运行时被擦除，你无法写出 `String.class` 的"泛型版"。

```java
import java.util.*;
import java.lang.reflect.Type;

public class Invisible3 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        // 编译期你以为知道是 String
        // 但运行时 list.getClass() 只能拿到 ArrayList，拿不到 String
        Class<?> c = list.getClass();
        System.out.println(c);                       // class java.util.ArrayList
        System.out.println(c.getTypeParameters().length);  // 0 —— 泛型信息没了

        // 下面这行编译不过（语法都不允许）
        // Class<String> sc = list.someMethod();  // 拿不到

        // 想"绕过擦除"只能靠额外手段：
        // 1) 显式传入 Class<T> 参数
        // 2) 通过 TypeToken / 匿名子类 + getGenericSuperclass 拿
        Type type = new TypeReference<String>() {}.getType();
        System.out.println("借助 TypeReference 拿到: " + type);  // class java.lang.String
    }
}

// 简易 TypeToken 模式
abstract class TypeReference<T> {
    private final Type type;
    protected TypeReference() {
        Type superClass = getClass().getGenericSuperclass();
        this.type = ((java.lang.reflect.ParameterizedType) superClass).getActualTypeArguments()[0];
    }
    public Type getType() { return type; }
}
```

**结论**：`List<String>` 在编译期"看见" `String`，但运行时 `String.class` 拿不到——必须显式传入 `String.class` 或用 TypeToken 技巧。

---

### 例 4：动态代理生成的类

`Proxy.newProxyInstance` 在运行时**动态生成**一个类（`$Proxy0` 之类），编译期根本不存在。

```java
import java.lang.reflect.Proxy;

interface Greeting {
    void sayHello();
}

public class Invisible4 {
    public static void main(String[] args) {
        Greeting proxy = (Greeting) Proxy.newProxyInstance(
                Greeting.class.getClassLoader(),
                new Class<?>[]{Greeting.class},
                (p, method, a) -> { System.out.println("Hello!"); return null; }
        );

        // 编译期完全不知道 proxy 的实际类型
        Class<?> c = proxy.getClass();
        System.out.println("运行时类名: " + c.getName());  // com.sun.proxy.$Proxy0（JDK版本相关）
        System.out.println("是接口吗? " + c.isInterface()); // false

        // 你写不出 $Proxy0.class —— 因为它在编译期不存在
        // Class<?> x = $Proxy0.class;  // 编译错误
    }
}
```

---

### 例 5：匿名类 / 局部类 / Lambda

匿名类的名字（`Outer$1`、`Outer$2`）由编译器生成，**编译期你写不出来**。

```java
public class Invisible5 {
    public static void main(String[] args) {
        Runnable r1 = new Runnable() {
            @Override public void run() { }
        };
        Runnable r2 = new Runnable() {
            @Override public void run() { }
        };

        System.out.println(r1.getClass().getName());  // Invisible5$1
        System.out.println(r2.getClass().getName());  // Invisible5$2

        // 你根本没法写 Invisible5$1.class —— 名字是编译器私有的
    }
}
```

Lambda 类似，实际类型是 `Invisible5$$Lambda$1/0x...`。

---

### 例 6：ServiceLoader（SPI 机制）

JDBC 驱动、`java.util.spi` 等 SPI 加载的实现类，**编译期你只知道接口，不知道实现**。

```java
import java.sql.Driver;
import java.util.ServiceLoader;

public class Invisible6 {
    public static void main(String[] args) {
        ServiceLoader<Driver> loader = ServiceLoader.load(Driver.class);

        for (Driver d : loader) {
            // 编译期只知道 d 是 Driver，不知道具体是 MySQL 还是 H2
            Class<?> c = d.getClass();
            System.out.println("运行时驱动: " + c.getName());  // com.mysql.cj.jdbc.Driver 等
        }

        // 你写不出 com.mysql.cj.jdbc.Driver.class（没引入依赖时）
    }
}
```

---

### 例 7：自定义 ClassLoader 加载外部 jar / 热部署

```java
import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;

public class Invisible7 {
    public static void main(String[] args) throws Exception {
        File jar = new File("/plugins/my-plugin.jar");   // 运行时才存在
        URLClassLoader cl = new URLClassLoader(new URL[]{jar.toURI().toURL()});

        // 编译期不知道 my-plugin.jar 里有什么类
        Class<?> pluginClass = cl.loadClass("com.example.MyPlugin");
        System.out.println(pluginClass);
        // 甚至这个类不存在于你的项目源码里
    }
}
```

---

### 例 8：字节码生成库（ASM / CGLIB / Javassist / Byte Buddy）

```java
// 伪代码示例（需引入 Byte Buddy）
public class Invisible8 {
    public static void main(String[] args) {
        Class<?> dynamicClass = new ByteBuddy()
                .subclass(Object.class)
                .name("com.example.Generated")
                .make()
                .load(Invisible8.class.getClassLoader())
                .getLoaded();

        System.out.println(dynamicClass.getName());  // com.example.Generated
        // 这个类从来没有任何 .java 源码，编译期完全不存在
    }
}
```

> Spring AOP 的 CGLIB 代理、MyBatis 的 Mapper 代理，都用这类技术生成"编译期不存在"的类。

---

## 五、补充对称情况：编译期可见，但**运行时可能不可见**

这是另一面的坑——**编译期能写 `Xxx.class`，运行起来却找不到类**。

### 场景 A：`provided` / `optional` 依赖

```xml
<!-- pom.xml -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <scope>provided</scope>
</dependency>
```

```java
// 编译通过：Lombok 的类在 classpath 上
Class<?> c = lombok.extern.slf4j.Slf4j.class;

// 但运行时如果没把 jar 放进 classpath：
// → NoClassDefFoundError
```

### 场景 B：模块化 / JPMS

```java
// Java 9+ 模块化下，模块未 exports / requires 时
// 编译期可见（如果用 --add-reads 等手段）
// 运行时可能抛 InaccessibleObjectException
```

### 场景 C：热部署 / OSGi

```java
// 类刚被卸载后，再引用旧 Class 对象会失效
```

**这告诉我们**："编译期可见"是**编译期的承诺**，不代表**运行时的可用性**。这也是 `.class` 与 `Class.forName` 的一个重要区别：前者是编译期常量引用，加载不到会直接抛 `NoClassDefFoundError`（Error，不是 Exception，无法 catch 后恢复）。

---

## 六、一张表总结

| 写法 | 编译期知道类型？ | 触发初始化？ | 加载失败时 |
|------|-----------------|-------------|-----------|
| `String.class` | ✅ | ❌ 不触发 | `NoClassDefFoundError`（Error） |
| `obj.getClass()` | ✅（返回 `Class<? extends T>`） | ❌ 对象已存在，无影响 | — |
| `Class.forName("全名")` | ❌（字符串） | ✅ 默认触发 | `ClassNotFoundException`（Exception，可捕获） |
| `Class.forName("全名", false, loader)` | ❌ | ❌ 不触发 | `ClassNotFoundException` |
| `c.getSuperclass()` / `getInterfaces()` | ❌ 运行时才知道 | ❌ | — |
| 泛型擦除后的 `List<String>` | ✅（仅编译期） | — | 运行时看不到 `String.class` |

---

## 七、一句话记法

> **`.class` 是"编译期常量引用"，它在类被 JVM 加载时就存在了——比 static 块早得多，也不需要任何对象存在。但正因为它写死在字节码里，编译器必须"看得见"这个类型；看不见的类，只能用 `Class.forName` / `getClass()` / SPI / 动态生成等方式运行时获取。**
