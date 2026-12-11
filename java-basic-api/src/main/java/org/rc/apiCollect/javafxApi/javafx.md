# javafxApi —— JavaFX API 收集

本目录模仿同级 `javaApi` 的组织方式，专门收集 JavaFX 的核心 API。二者结构完全一致：

```
javafxApi/                         ← 对应 javafx 包（根）
├── javafx.md                      ← 本文件（顶层结构说明）
├── application/                   ← 子包：对应 javafx.application
│   └── Application/               ← API 名称包：对应 javafx.application.Application 类
│       ├── 总述.md                ← 该 API 的深度总述
│       └── api_collect/           ← API 收集包：按方法/知识点拆分的独立可运行示例
├── stage/                         ← 子包：对应 javafx.stage
│   └── Stage/ ...
└── scene/                         ← 子包：对应 javafx.scene
    ├── Scene/ ...
    └── control/                   ← 子子包：对应 javafx.scene.control
        ├── Button/ ...
        └── Label/ ...
```

## 四级结构约定

| 层级 | 含义 | 示例 |
|---|---|---|
| 第 1 层 | 子包（对应 JavaFX 官方包） | `application`、`stage`、`scene`、`scene/control` |
| 第 2 层 | API 名称包（对应具体的类） | `Application`、`Stage`、`Scene`、`Button`、`Label` |
| 第 3 层 | 该 API 的 `总述.md` + `api_collect/` 包 | 总述文档 + 示例代码容器 |
| 第 4 层 | `api_collect/` 下按方法拆分的 `.java` 文件 | `Show.java`、`SetTitle.java`、`Launch.java` |

## 文件写法约定

- **总述.md**：解决问题 → 构造方式 → 核心 API（含代码）→ 机制原理 → 要点速查表，深度手写教程。
- **api_collect/*.java**：每个文件一个知识点，可独立运行；类头注释写明「知识点：xxx」，代码后附运行结果/观察要点。
- **Launcher 类**：因 JavaFX 11+ 不能用普通 `main` 直接启动 `Application` 子类，每个 API 名称包额外提供一个 `XxxLauncher.java` 作为统一启动入口。

## 环境说明

- JavaFX 17.0.21（OpenJFX），Java 17。
- JavaFX 11+ 已从 JDK 中剥离，依赖通过 `pom.xml` 中的 `org.openjfx:javafx-controls` 引入。
- 本目录下所有示例均为 GUI 程序，运行时需要图形环境（Windows 桌面可直接运行）。
