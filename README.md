# The Ether Union

Minecraft **1.7.10** · Forge **10.13.4.1614** · Java **8** · 当前版本 **0.2.2**

将 The Ether 1.6.4 的内容移植到 1.7.10，并与 1.7.10 重制版内容并存维护。
新增独立的伪-下界、贴地黑雾，以及认知偏差、抵抗和原初精华玩法。

本仓库为独立 Mod 源码仓库，不包含整合包、Minecraft/Forge 二进制、
原始 Mod JAR、玩家存档或反编译中间产物。
原作作者为 **Damoniy**，移植与新增玩法维护者为 **luotiany1**。
来源和许可范围见 [NOTICE.md](NOTICE.md) 与 [LICENSE.md](LICENSE.md)：
新增原创部分采用 MIT；尚未核实的原作许可不由本仓库重新授予。

## 游戏内容

| 工具 | 门框 | 目的地 | 默认维度 ID |
| --- | --- | --- | --- |
| 原版打火石 | 黑曜石 | 原版下界 | -1 |
| 旧版金色打火石 | 萤石 | 移植自 1.6.4 的以太 | 164 |
| 伪-打火石 | 萤石 | 1.7.10 重制版以太 | 165 |
| 伪-打火石 | 黑曜石 | 伪-下界 | 166 |

- 保留原版下界与原版打火石配方。
- 伪-打火石：羽毛 × 1 + 燧石 × 2，无序合成。
- 伪-下界的黑雾为贴地、半透明、缓慢漂移的云团粒子。
- 保留两版各自的世界、生物、装备、Boss 和地下城代码。
- 翅膀背包默认按 P 打开，骑乘飞行使用跳跃键。

认知偏差玩法默认启用。以太净化维度默认仅为黄金打火石进入的旧版以太；
可填写多个维度 ID 联动其他模组。四档随机效果各有 3 个独立额度，
最大并发数为 3 / 6 / 9 / 12。100% 后清除其他认知负面效果，
仅保留会升级且持续到本次死亡的凋零，并有三个稀有成就。

完整规则和全部 44 项效果见 [认知偏差说明](docs/COGNITION.md)。
配置示例见 [config-examples](config-examples)；实际配置首次启动时自动生成。

伪-下界内即使侵蚀为 0% 也显示提示条；其他维度中侵蚀和抵抗均为 0% 时隐藏。
已有抵抗时显示抵抗值。生存模式在伪-下界累计停留
一分钟才会首次增加 1%，暂停游戏期间不计时，创造模式默认不受影响。
输入 `/ethercognition status` 可查看当前数值、所在维度、下一次结算的剩余时间
以及提示条隐藏的原因。管理员可用 `/ethercognition set 25` 测试阈值；
该命令不会解除已经锁定的致死凋零。

0.2.1 补全两版方块、物品及变体的简体中文名称，修复翅膀背包标题，
并避免随机发作结束时误删其他来源的同类药水效果。
0.2.2 调整为进入伪-下界立即显示 0% 提示，离开后仍按数值决定是否显示。

## 构建

当前构建流程面向 Windows PowerShell 7 和 Java 8 JDK。
需要一个已经由启动器补齐依赖、资源和 LWJGL 2 natives 的独立
Minecraft 1.7.10 / Forge 10.13.4.1614 安装目录。
建议使用只含该版本依赖的安装目录，避免多版本库混用。

```powershell
$jdk = 'C:\path\to\jdk8'
$mc = 'D:\Minecraft\.minecraft'
$version = 'your-installed-1.7.10-forge-profile-id'

.\Setup-Dev.ps1 -JavaHome $jdk -MinecraftDirectory $mc -Version $version
.\Build.ps1 -JavaHome $jdk -MinecraftDirectory $mc
```

如果启动器把 natives 放在其他位置，给 `Setup-Dev.ps1` 加
`-NativesDirectory 'D:\path\to\natives'`。
也可用环境变量 `JAVA_HOME` 和 `ETHER_MINECRAFT_DIR` 代替重复传参。

`Setup-Dev.ps1` 从 Forge Maven 获取 MCP stable 12 名称映射，
临时启动一个隔离的开发导出客户端，并在导出完成后自动退出；
它只在本机生成开发依赖，不把这些二进制上传到仓库。
准备好的开发依赖可以反复使用，修改源码后只需运行 `Build.ps1`。

输出为：

```text
build/libs/ether-union-1.7.10-0.2.2.jar
```

客户端与服务端使用同一个 JAR。升级时替换旧的并集 JAR，
不要同时安装两个原版 Ether JAR 或多个并集版本。
JAR 内有 `ether`、`etherreborn` 两个入口，模组列表显示两项正常。
首次试玩建议使用新存档，暂不承诺原版模组旧存档 ID 的兼容性。

## 验证

客户端检查会创建隔离测试世界，截取黑雾、以太、翅膀背包、侵蚀提示和成就画面，
并检查最终死亡和复活后的 25% 侵蚀：

```powershell
.\Run-ClientSmoke.ps1 -JavaHome $jdk -MinecraftDirectory $mc -Version $version
```

服务端检查需要自己准备原版 1.7.10 server JAR，
以及本人阅读并接受 Minecraft EULA 后的 `eula.txt`：

```powershell
$server = 'D:\MinecraftServer\minecraft_server.1.7.10.jar'
$eula = 'D:\MinecraftServer\eula.txt'

.\Run-Smoke.ps1 -JavaHome $jdk -MinecraftDirectory $mc -ServerJar $server -EulaFile $eula
```

加 `-WithPack` 会把指定安装目录的服务端模组和配置复制到隔离测试目录。
加 `-DisableCognition` 验证关闭认知偏差功能时的行为。
测试服务器只监听本机；测试目录、日志和世界均被 Git 忽略。

0.2.1 已通过 Java 8 编译、SRG 打包、独立客户端与联合
Galacticraft / GalaxySpace / ExtraPlanets / More Planets 的服务端检查。
范围包括 24 类生物构造/NBT/基础更新、地形、传送门、结构、
配方、睡眠、抵抗、效果池额度、凋零、成就与死亡继承。
成就实机测试把时钟设置到临界点，完整升级时间曲线另有自动检查。
另外逐项检查了注册表中 235 个方块、物品及变体的中文键，
实际等待一分钟检查首次自然侵蚀与提示条，并覆盖同类药水的
预先存在、增强、延长、替换和保存恢复后的清理行为。
0.2.2 已编译并实机截图确认伪-下界的 0% 提示和主世界零值隐藏。
该版本完整自动客户端回归在自然增长阶段受到手动 `set 4` 改值而中断；
完整机制回归结果仍以上述 0.2.1 为准。

尚未完成长期生存流程、全部 Boss 战、44 种效果的所有叠加组合，
以及全部第三方客户端渲染/输入/生物 AI 模组组合的人工回归。

## 源码结构

| 路径 | 内容 |
| --- | --- |
| `src/main/java/top/luotiany1/ether/legacy` | 1.6.4 内容的 1.7.10 移植 |
| `src/main/java/top/luotiany1/ether/reborn` | 1.7.10 重制版内容与修复 |
| `src/main/java/top/luotiany1/ether/cognition` | 新增认知偏差、抵抗、精华与成就 |
| `src/main/java/top/luotiany1/ether/compat` | 兼容辅助与受 JVM 属性保护的测试代码 |
| `src/main/resources/assets` | 两版资源与新增资源 |
| `tools` | 本地开发依赖准备、名称映射与新贴图生成源码 |

测试入口只由对应脚本的 JVM 属性启用。普通游戏启动不会运行测试命令或自动创建测试世界。
