# DroidTrail 历史用例与录制

用户要求导入 DroidTrail 历史用例时，使用确定性转换命令，不手动改写源用例 JSON：

```sh
droidtrail-desktop cases import-droidtrail --file old-droidtrail-case.json --out new-desktop-case.json --json
droidtrail-desktop cases create --file new-desktop-case.json --library LIBRARY_ID --json
```

第一条生成新文件。第二条在用户指定的库内新增草稿。`--phone SN` 可选，用于设置草稿的默认设备。输入支持 DroidTrailHarness 的类型化 `steps`、经典 `operationLog`、以及 `case-get` 的完整 JSON 回执。外置操作记录须先由 DroidTrail 完整导出。

检查 `operationCount`、`issues`、`runnable`，转换成功不代表业务通过。输入内容默认移除；暂不支持的操作保留为待处理节点并拦截执行，不能删除标记绕过。需要补齐定位、输入变量、控制流或断言时，在用户授权范围内编辑草稿。

新录制由桌面用例库的「DroidTrail 录制生成」入口触发。请先在设备上安装从项目源码构建的 `DroidTrailHarness.apk`；桌面端不附带安装包。控制包为 `com.droidtrail.harness`，录制沿用头部所选设备和被测应用。Desktop CLI 的 `run case` 和 `run task` 通过桌面运行器执行 DroidTrailHarness 回放节点。需要从命令行录制时，可在当前设备空闲时通过独立的 `droidtrail-ai record-start` 和 `record-stop` 操作。

启动/停止结果不明时恢复同一会话，不重复创建；已确认未分发到手机的前置失败不会保留录制占用。历史用例离线导入不要求连接设备或安装手机组件。
