# simplest-template-1 —— 最简 Maven Archetype 模板代码整理

> 一个零依赖、无测试代码的最小化 Maven 原型（archetype），基于老式 1.x 描述符，生成的项目只包含一个 `App.java`。

## 目录结构

```
simplest-template-1/
├── pom.xml                                              # 原型工程自身的 POM
└── src/main/resources/
    ├── META-INF/maven/archetype.xml                     # 原型描述符（1.x）
    └── archetype-resources/
        ├── pom.xml                                      # 生成项目的 POM 模板
        └── src/main/java/App.java                       # 生成项目的 Java 模板
```

---

## 1. `pom.xml`（原型工程自身）

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
  xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/maven-v4_0_0.xsd">
  <modelVersion>4.0.0</modelVersion>
  <groupId>org.rc</groupId>
  <artifactId>simplest-template-1</artifactId>
  <version>1.0</version>
</project>
```

## 2. `src/main/resources/META-INF/maven/archetype.xml`（原型描述符）

```xml
<archetype>
  <id>simplest-template-1</id>
  <sources>
    <source>src/main/java/App.java</source>
  </sources>
</archetype>
```

## 3. `src/main/resources/archetype-resources/pom.xml`（生成项目的 POM 模板）

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
  xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/maven-v4_0_0.xsd">
  <modelVersion>4.0.0</modelVersion>
  <groupId>${groupId}</groupId>
  <artifactId>${artifactId}</artifactId>
  <version>${version}</version>
</project>
```

## 4. `src/main/resources/archetype-resources/src/main/java/App.java`（生成项目的 Java 模板）

```java
package ${package};

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
    }
}
```

---

## 关键说明

### 占位符写法（必须正确）

模板文件使用 Velocity 语法，占位符必须用完整的 `${...}` 形式：

| 占位符 | 含义 |
|---|---|
| `${groupId}` | 生成项目时用户输入的 groupId |
| `${artifactId}` | 生成项目时用户输入的 artifactId |
| `${version}` | 生成项目时用户输入的 version |
| `${package}` | 生成项目时用户输入的 package，同时决定 Java 文件所在的目录路径 |

> 常见错误：写成 `$org.rc`、`$1.0` 这类形式不会被替换，会原样写进生成文件，导致 `mvn compile` 报错 `'groupId' with value '$org.rc' does not match a valid id pattern`。

### 使用方式

```bash
# 1. 安装原型到本地仓库
mvn -f pom.xml install

# 2. 由原型生成项目
mvn archetype:generate \
  -DarchetypeGroupId=org.rc \
  -DarchetypeArtifactId=simplest-template-1 \
  -DarchetypeVersion=1.0 \
  -DgroupId=com.example \
  -DartifactId=demo \
  -Dversion=1.0-SNAPSHOT \
  -Dpackage=com.example.demo \
  -DarchetypeCatalog=local
```

生成结果：

```
demo/
├── pom.xml
└── src/main/java/com/example/demo/App.java
```

### 已验证

- 环境：Maven 3.8.8、JDK 17、本地仓库 `G:\Maven\maven-repository`
- 结果：`mvn archetype:generate` 生成内容正确，`mvn compile` 编译通过（BUILD SUCCESS）

### 取舍说明

- 使用老式 1.x `archetype.xml` 描述符，Maven 3.x 仍兼容，配置最少。若需现代 2.x 规范可升级为 `archetype-metadata.xml` 并加 `<packaging>archetype</packaging>`。
- 未配置 `project.build.sourceEncoding`，编译时可能出现平台编码（GBK）警告，不影响编译。
