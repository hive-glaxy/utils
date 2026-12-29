# hive-utils

hive NPU 项目的 Chisel 硬件基础库（Scala 2.13 / Chisel 7），移植自 SpinalHDL 的 `spinal.lib` 总线库，所有代码位于 `hive.utils` 包下。

## 简介

- **AMBA 总线接口**：`Axi4`（含 ReadOnly / WriteOnly / Shared 变体及 `Axi4ToAxi4Shared` 转换）、`AxiLite4`（含 ReadOnly / WriteOnly）、`Apb4`（含 `Apb4Decoder` / `Apb4Hub`），均提供可裁剪的 `*Config` 参数（id / region / burst / lock / cache / qos / len / user 等可选信号）。
- **TileLink 总线**：`Bus` 及 A–E 五个通道、`BusParameter` / `M2sParameters` / `S2mParameters` 参数体系，以及 `Ram` 从设备和 `ErrorSlave`。
- **Stream / Flow 数据流原语**：带 valid/ready 握手的 `Stream` 与无反压的 `Flow`，支持 `<<` / `>>` 连接运算及与 `DecoupledIO` 的互转；提供 SpinalHDL 风格的 `master(...)` / `slave(...)` 端口声明（`IMasterSlave`）。
- **RegIf 寄存器接口生成器**：面向 APB4 / AXI4-Lite 的 `Apb4BusInterface` / `AxiLite4BusInterface`，提供 `newReg` / `newRegAt` / `newRAM` / `newWrFifo` / `newRdFifo` 寄存器 DSL、多级中断寄存器模板（`IntrRFMS4` 等），以及 HTML / C 头文件 / JSON / RALF / SystemRDL / SV 头文件文档生成器。
- **辅助工具**：`SizeMapping` 地址区间映射等。

移植约定：可选信号以 `Option[X]` 表示，`Bits` 统一映射为 `UInt`，总线 Bundle 按 master 视角声明方向，slave 端使用 `Flipped` / `slave(...)`。各文件头部注释列出了与原版的差异及未移植组件（如跨时钟域 FIFO、AXI 互联组件、SlaveFactory、formal 验证 API 等）。

## 作为依赖引用

在下游项目的 `build.sbt` 中添加：

```scala
libraryDependencies += "io.github.hive-glaxy" %% "hive-utils" % "0.2.0"
resolvers += Resolver.githubPackages("hive-glaxy")
```

版本号可改为 `"latest.release"`，或使用区间如 `"[0.2.0,0.3.0)"`。构件托管在 GitHub Packages 上，即使仓库公开，拉取依赖也需要令牌认证：请在运行 sbt 的环境中设置 `GITHUB_TOKEN` 环境变量（需具备 `read:packages` 权限）。

## 构建

```bash
sbt -batch compile
```

需要 JDK 17+ 与 sbt 1.10.x；CI 会执行 `sbt -batch Test/compile`。`MaskedLiteral.scala` 目前不参与编译。

## 发布

- **正式发布**：推送 `vX.Y.Z` 形式的 tag（如 `v0.2.0`）会触发 CI 将构件发布到 GitHub Packages，tag 需与 `build.sbt` 中的 `version` 一致。
- **本地发布**：`sbt publishLocal` 会将构件安装到 `~/.ivy2/local/`，供本机其他仓库在正式发布前联调测试。
