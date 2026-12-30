<h1 align="center">DroidTrail</h1>

<p align="center"><strong>开源 Android 真机自动化测试工具</strong><br>用自然语言操作手机，把手动录制或 Agent 执行的步骤保存为用例，再回放并核对结果。</p>

<p align="center">
  <a href="#从源码构建"><img src="./readme-assets/icon-mobile.svg" width="18" height="18" alt=""> <strong>Android 源码构建</strong></a>
  &nbsp;·&nbsp;
  <a href="droidtrail-desktop/README.md"><img src="./readme-assets/icon-desktop.svg" width="18" height="18" alt=""> 桌面端</a>
  &nbsp;·&nbsp;
  <a href="#从-cli-开始"><img src="./readme-assets/icon-terminal.svg" width="18" height="18" alt=""> Harness / CLI</a>
</p>

<p align="center"><a href="#快速开始">快速开始</a> · <a href="./README_eng.md">English</a></p>

## 核心功能

DroidTrail 的 Android Harness 用例列表支持按名称、描述或应用包名搜索，删除用例前需确认。批量导出使用多选模式；全选只选择当前搜索结果，清空搜索后可全选并导出全部用例。

- **AI 对话与副屏操控**：用自然语言发起任务，在对话里查看执行过程，展开悬浮窗查看副屏，必要时停止或接管。
- **用例录制与回放**：直接录制操作，或从对话保存执行步骤。支持编辑步骤和运行参数、导入导出、单次回放和批量重复运行。
- **断言与测试报告**：检查元素、文字或截图是否符合预期，从报告查看失败步骤及可用的截图和日志。比如验证登录失败时，检查的是「页面显示密码错误」，而不只是「点到了登录按钮」。
- **录屏与性能分析**：回看或导出录屏，查看内存、CPU 等指标的趋势，也可以导出性能数据。

## 快速开始

1. [从源码构建并安装 DroidTrailHarness](#从源码构建)。桌面端不附带 Android 安装包。
2. **录制回放**：按提示开启无障碍服务，选择目标 App 并录制；保存后在「测试用例」里运行。仅录制不需要先配置模型。
3. **体验 AI 操作**：在「设置 → 模型配置」添加模型，试试「打开系统设置，告诉我首页有哪些选项，不更改设置」。

### 从 CLI 开始

在仓库根目录运行下面的命令。第一条只列出内置工作流，不需要连接手机；第二条在开启 USB 调试并授权电脑后，检查设备、配套 App、权限和协议。把 `设备序列号` 换成 `adb devices -l` 显示的值。

```bash
./droidtrail-skill/scripts/droidtrail-ai --pretty workflow-list
./droidtrail-skill/scripts/droidtrail-ai --serial '设备序列号' --pretty doctor
```

[完整 Skill / Harness 文档](droidtrail-skill/SKILL.md) · [内置工作流与运行前提](droidtrail-skill/references/workflows.md) · [故障排查](droidtrail-skill/references/troubleshooting.md)

**动作执行不等于测试通过。** 例如，测试错误密码能否被拒绝时，点到登录按钮并不算通过：只有检查到预期的错误提示且满足其他必需条件，才是 `passed`；证据确认结果不符是 `failed`；没有足够证据判定则是 `not_tested`。[查看结果判定规则](droidtrail-skill/references/verification-engine.md)。

### 系统与权限

- APK 支持 Android 8.0 及以上的 `arm64-v8a` 和 `x86_64` 设备。副屏操控需要 Android 14 及以上、本机 ADB 和无障碍服务；悬浮预览还需要悬浮窗权限。实际兼容性取决于系统和目标 App。
- AI 对话和模型截图断言需要配置模型。

### 可选助理功能

支持对话记忆，以及为指定私聊联系人配置消息归档和自动回复。消息归档和回复受目标 App、通知权限和回复通道限制。启用外部模型回复时，相关消息和检索到的上下文会发送给所配置的模型。

## Desktop、CLI 与经典版

| 如果你想…… | 从这里开始 |
| --- | --- |
| 在电脑上检查设备页面、选择节点、录制和回放 | [DroidTrail Desktop](droidtrail-desktop/README.md) |
| 让编码 Agent 或脚本发起测试和核对结果 | [Skill / Harness](droidtrail-skill/SKILL.md) · [CLI 参考](droidtrail-skill/references/cli-reference.md) · [验证计划](droidtrail-skill/references/verification-engine.md) |
| 继续使用原有的 Android 工具 | [经典 Android App](droidtrail-app/README.md) |

iOS 和 HarmonyOS NEXT 是其他工具链的实验能力，不属于这个 Android APK。

## 从源码构建

源码位于 [`droidtrail-harness-apk/`](droidtrail-harness-apk/)。准备 JDK 17、Android SDK 36、NDK `28.2.13676358` 和 CMake `3.22.1`，在仓库根目录执行：

```bash
./droidtrail-harness-apk/gradlew -p droidtrail-harness-apk :app:assembleDebug
adb install -r droidtrail-harness-apk/app/build/outputs/apk/debug/DroidTrailHarness.apk
```

Harness 的包名为 `com.droidtrail.harness`，经典版为 `com.droidtrail.classic`。它们作为新应用安装，不会覆盖旧包。桌面端、CLI 和 Android 端应使用同一版本的 DroidTrail 源码。旧版标识不会作为兼容别名使用。设备授权和无障碍权限请在手机上完成。

## 社区与贡献

欢迎通过 [Issue](https://github.com/honglian11/test111/issues) 或 Pull Request 讨论问题与改进。提交前请阅读[贡献指南](CONTRIBUTING.md)。

## 许可与使用边界

涉及设备、账号、图片或日志时，请使用经授权的测试环境；分享报告前检查个人信息。启用外部模型或上传图片前，请确认发送范围和被测数据适合共享。

DroidTrail 以 [Apache License 2.0](LICENSE) 开源；第三方组件及素材适用各自许可证，详见 [NOTICE](NOTICE.md)。使用前请阅读[免责声明](Disclaimer.md)。
