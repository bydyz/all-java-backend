# 排查与处理记录（2026-12-05）

## 一、`D:\!@#1sjxnrgth` 文件夹是什么

### 结论

这是一个**安全软件创建的“勒索诱捕 / 反勒索诱饵”文件夹**，不是正常文档，也不是病毒目录。从本机进程看（`QQPCRtp.exe`、`QQPCTray.exe`），很可能是**腾讯电脑管家**创建的；火绒等安全软件也有同样机制。

### 证据

- 文件夹带**隐藏属性**。
- `C:\!@#1sjxnrgth` 和 `D:\!@#1sjxnrgth` 各有一个，创建时间完全一致：`2024-12-24 12:02:30`。
- 里面 7 个文件都是随机 8 位文件名，后缀伪装成 `.docx / .doc / .xlsx / .jpg / .png / .ppt / .lex`，但内容并不是这些格式：
  - 4 个是完全相同的 20 KB 文件，实际是**被清零文件头的 SQLite 数据库碎片**（表里有 `historical_meetings` 等字段）；
  - 1 个只有 8 字节，内容是 `# dummy`；
  - 1 个是含头像缓存表的 SQLite 碎片；
  - 1 个是无可读文本的二进制块。
- 腾讯管家官方曾回复同类随机隐藏文件夹是“管家的备份防勒索功能创建的”；火绒官方 FAQ 也明确说明“勒索诱捕”会在磁盘根目录创建隐藏随机名目录和随机格式文件。

### 作用与建议

- **作用**：故意放一堆看起来像重要文档的假文件，让勒索病毒先加密它们；安全软件一旦发现诱饵被改动，就立刻判定有勒索行为并拦截、终止加密进程。文件名用 `!@#` 开头也是为了让勒索软件枚举文件时先碰到诱饵。
- **建议**：不用管，别打开、别删除、别修改。手动删掉会留下防护盲区，而且重启或安全软件升级后通常会自动重建。

> 本次只做了只读检查，没有删除或修改该目录中的任何文件。

---

## 二、Nacos 启动失败排查

### 环境

- Nacos 版本：`3.3.1`，路径：`D:\desktop\nacos`
- 启动方式：`startup.cmd -m standalone`
- JDK：Java 17.0.10
- 日志：`D:\desktop\nacos\logs\nacos.log`

### 问题 1：PATH 中的引号导致 `skill-spector` 路径非法

**报错：**

```text
Failed to initialize plugin config: ai-pipeline:skill-spector
Caused by: java.nio.file.InvalidPathException: Illegal char <"> at index 0: "C:\WINDOWS\system32\skill-spector
    at ...SkillSpectorCommandResolver.findExecutableInPath(...)
```

**根因：**

系统环境变量 `PATH` 中存在一项带引号的值：

```text
"C:\WINDOWS\system32;C:\WINDOWS"
```

Nacos 的 AI 流水线插件 `skill-spector` 按 `;` 拆分 `PATH` 后拼接可执行文件名，引号被当作路径的一部分，拼出非法路径。

另外，`PATH` 中还有几处被分号/引号弄坏的条目：

```text
D:\Ims
ll\tool\two\微信web开发者工具\dll
ll\Xshell\
C:\Pro
ram Files\MySQL\MySQL Server 8.4\bin
```

**修复：**

1. 修改系统/用户环境变量，删除带引号项和被截断的坏条目，补回 `C:\Program Files\MySQL\MySQL Server 8.4\bin`，清理重复与空项（保持 `ExpandString` 类型）。
2. 由于已打开的终端/IDE 仍持有旧 `PATH`，在 `D:\desktop\nacos\bin\startup.cmd` 中加入启动前清洗：

```bat
rem --- Sanitize PATH inherited from parent process (strip stray quotes) ---
set "PATH=%PATH:"=%"
```

这样即使父进程环境变量是旧的，启动脚本也会先去掉引号。

**注意：** 日志中出现的 `127.0.0.1:8848 Connection refused` 是 Copilot 模块在 Nacos 自身端口尚未监听时就去连接产生的无害报错，不是启动失败原因。

---

### 问题 2：`token.secret.key` 为空

PATH 问题解决后，出现新的致命错误：

```text
Failed to initialize plugin config: auth:nacos
Caused by: java.lang.IllegalArgumentException: Required config missing: token.secret.key
```

**根因：**

`conf/application.properties` 中这一行是空的：

```properties
nacos.plugin.auth.nacos.token.secret.key=
```

开启鉴权后，`auth:nacos` 插件强制要求该项用于签发/校验登录 token。

**修复：**

生成随机 Base64 密钥并填入：

```properties
nacos.plugin.auth.nacos.token.secret.key=AL7oNvvsPo6eBxpx5ximFt9e3zpX8aUocOSa+qZOAF0=
```

---

### 问题 3：Derby 数据库锁冲突

用户自行启动时报错：

```text
ERROR XSDB6: Another instance of Derby may have already booted the database
```

**根因：**

之前为验证而启动的 Nacos 实例（PID 5860）仍在运行，占用了 8848 端口和 `D:\desktop\nacos\data\derby-data` 数据库锁。Derby 不允许两个进程同时独占同一数据库目录。

**处理：**

停止了验证用的后台实例，释放 8848 端口与数据库锁。之后应从自己的控制台启动，避免重复实例。

---

### 修改清单与备份

| 修改对象 | 内容 | 备份 |
|---|---|---|
| 系统/用户 PATH | 删除引号项、坏条目，补回 MySQL bin，清理重复/空项 | `path-backup-2026-12-05.txt` |
| `bin\startup.cmd` | 加入 `set "PATH=%PATH:"=%"` 启动前清洗 | `startup.cmd.bak-pathfix-20261205` |
| `conf\application.properties` | 填入随机 `token.secret.key` | `application.properties.bak-auth-20261205` |

备份均位于对应目录：

- `C:\Users\Bydyz\WorkBuddy\2026-12-05-02-03-00\path-backup-2026-12-05.txt`
- `D:\desktop\nacos\bin\startup.cmd.bak-pathfix-20261205`
- `D:\desktop\nacos\conf\application.properties.bak-auth-20261205`

### 当前状态与启动方式

最终一次验证已成功：

```text
Tomcat started on port 8848 (http) with context path '/nacos'
Started NacosBootstrap in 4.193 seconds
```

`netstat` 确认 8848 已 LISTENING。验证实例随后已停止，以便用户从自己的控制台启动。

启动命令：

```bat
cd /d D:\desktop\nacos\bin
startup.cmd -m standalone
```

访问地址：`http://localhost:8848/nacos`

---

## 三、那对 `key / value` 的作用

用户设置的是：

```properties
nacos.core.auth.server.identity.key=nacos
nacos.core.auth.server.identity.value=nacos
```

### 作用

配置注释原文：

> The two properties is the white list for auth and used by identity the request from other server.

即**服务端身份白名单**，用于识别“请求是不是来自另一个 Nacos 服务端/控制台后端”，不是用户登录密码。

- Nacos 3.3 的控制台通过内部客户端走 gRPC（日志中的 `Creating new channel to: 192.168.1.8:7848`）连接 Nacos Server，请求需带上这对 key/value，服务端核对一致才认为是自己人。
- 集群模式下各节点之间通信也靠它互认，因此**所有节点必须配置完全相同的一对值**。
- 仅在 `nacos.core.auth.enabled=true` 时生效。

### 与另外两个配置的区别

| 配置 | 作用 |
|---|---|
| `server.identity.key / value` | 服务端/节点之间的身份识别 |
| 登录用户名密码 `nacos/nacos` | 页面上登录用的凭证 |
| `token.secret.key` | 给登录 token 做签名/验签，防止伪造 |

**为什么只设它还不够：** 开启鉴权后，`auth:nacos` 插件还强制要求 `token.secret.key`，原来为空，所以启动报 `Required config missing: token.secret.key`。必须两者都配置完整，Nacos 才能正常启动。

本地单机用默认的 `nacos/nacos` 可以；生产或集群环境应改为随机值，且所有节点保持一致。

---

## 四、经验总结

1. Windows 上向 `PATH` 写值时不要给整段加引号；`Path` 的每一项应独立、无引号。
2. 修改环境变量后，已打开的终端/IDE 不会自动刷新；要么完全重启程序，要么在启动脚本内做兜底清洗。
3. 排查启动失败要看**最后一条致命异常**，中间的 `Connection refused` 等可能只是启动过程中的噪声。
4. 修掉一个错误后常会暴露下一个被掩盖的错误，需要逐层验证。
5. 同一数据库目录只能被一个 Nacos 实例占用；启动失败时先确认没有旧实例残留。
