<h1 align="center">DroidTrail</h1>

<p align="center"><strong>Open-source test automation for real Android devices</strong><br>Control a phone in natural language, save steps from a recording or an agent run, then replay them and verify the results.</p>

<p align="center">
  <a href="#build-from-source"><img src="./readme-assets/icon-mobile.svg" width="18" height="18" alt=""> <strong>Build Android APK</strong></a>
  &nbsp;·&nbsp;
  <a href="droidtrail-desktop/README.md"><img src="./readme-assets/icon-desktop.svg" width="18" height="18" alt=""> Desktop</a>
  &nbsp;·&nbsp;
  <a href="#start-with-the-cli"><img src="./readme-assets/icon-terminal.svg" width="18" height="18" alt=""> Harness / CLI</a>
</p>

<p align="center"><a href="#quick-start">Quick Start</a> · <a href="./README.md">中文</a></p>

## Core Features

The Android Harness case list supports searching by name, description, or app package, and requires confirmation before deleting a case. Export is available in multi-select mode. Select All selects the current search results; clear the search to select and export every case.

- **AI chat and secondary-display control:** Start a task in natural language, follow its progress in chat, and open the floating preview to see the secondary display. Stop or take over when needed.
- **Record and replay test cases:** Record your actions or save steps from a chat. Edit steps and run parameters, import or export cases, and replay them individually or in batches.
- **Assertions and test reports:** Check for expected elements, text, or screenshot contents. Review failed steps and available screenshots and logs. For example, a failed-login test should check for the expected error message, not just whether the login button was tapped.
- **Screen recording and performance analysis:** Review or export recordings, inspect memory and CPU trends, and export performance data.

## Quick Start

1. [Build and install DroidTrailHarness](#build-from-source). Desktop does not bundle an Android APK.
2. **Record and replay:** Enable the accessibility service when prompted, choose a target app, and record a flow. Save it and run it from the test case list. Recording alone does not require a model.
3. **Try AI control:** Add a model under Settings → Model Configuration, then try “Open Android Settings and tell me what options are on the first screen. Do not change anything.”

### Start with the CLI

Run these commands from the repository root. The first lists built-in workflows without connecting to a phone. After enabling USB debugging and authorizing the computer, use the second to check the device, companion app, permissions, and protocol. Replace `device-serial` with the value from `adb devices -l`.

```bash
./droidtrail-skill/scripts/droidtrail-ai --pretty workflow-list
./droidtrail-skill/scripts/droidtrail-ai --serial 'device-serial' --pretty doctor
```

[Full Skill / Harness guide](droidtrail-skill/SKILL.md) · [Built-in workflows and prerequisites](droidtrail-skill/references/workflows.md) · [Troubleshooting](droidtrail-skill/references/troubleshooting.md)

**An executed action is not a passed test.** To test that a wrong password is rejected, tapping Log In is not enough. The expected error must be observed and the other required checks satisfied for `passed`. A confirmed mismatch is `failed`; insufficient evidence is `not_tested`. See [how results are determined](droidtrail-skill/references/verification-engine.md).

### System and Permissions

- The APK supports Android 8.0 or later on `arm64-v8a` and `x86_64`. Secondary-display control requires Android 14 or later, on-device ADB, and the accessibility service. The floating preview also requires permission to display over other apps. Compatibility depends on the device and target app.
- AI chat and model-based screenshot assertions require a configured model.

### Optional Assistant Features

DroidTrailHarness supports chat memory and contact-specific rules for archiving and replying to direct messages. Availability depends on the target app, notification permissions, and reply channel. When external-model replies are enabled, relevant messages and retrieved context are sent to the configured model.

## Desktop, CLI, and Classic App

| What you want to do | Start here |
| --- | --- |
| Inspect device screens, select elements, and record or replay from a computer | [DroidTrail Desktop](droidtrail-desktop/README.md) |
| Run and verify tests from a coding agent or script | [Skill / Harness](droidtrail-skill/SKILL.md) · [CLI reference](droidtrail-skill/references/cli-reference.md) · [Verification plans](droidtrail-skill/references/verification-engine.md) |
| Use the original Android automation tools | [Classic Android app](droidtrail-app/README_eng.md) |

iOS and HarmonyOS NEXT support is experimental and belongs to separate toolchains, not this Android APK.

## Build from Source

The source is in [`droidtrail-harness-apk/`](droidtrail-harness-apk/). Install JDK 17, Android SDK 36, NDK `28.2.13676358`, and CMake `3.22.1`, then run from the repository root:

```bash
./droidtrail-harness-apk/gradlew -p droidtrail-harness-apk :app:assembleDebug
adb install -r droidtrail-harness-apk/app/build/outputs/apk/debug/DroidTrailHarness.apk
```

Harness uses `com.droidtrail.harness` and Classic uses `com.droidtrail.classic`. Android installs them as new apps rather than replacing the old packages. Build Desktop, the CLI, and the Android apps from the same DroidTrail revision. Older identifiers are not kept as aliases. Complete device and accessibility authorization on the phone.

## Community and Contributing

Use [Issues](https://github.com/honglian11/test111/issues) or pull requests to discuss improvements. Read the [contribution guide](CONTRIBUTING.md) before submitting a change.

## License and Usage

Use authorized test devices and accounts. Review screenshots, recordings, and logs for personal data before sharing them or sending them to an external model.

DroidTrail is released under the [Apache License 2.0](LICENSE). See [NOTICE](NOTICE.md) for third-party attribution and read the [disclaimer](Disclaimer.md) before use.
