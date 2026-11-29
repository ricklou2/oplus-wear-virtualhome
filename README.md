# Oplus Wear Virtual Home

**Languages:** [English](#english) | [简体中文](#简体中文) | [繁體中文](#繁體中文)

---

## English

A one-tap shortcut that brings up the **app list** on Oplus-system watches (such as OPPO/OnePlus watches). The app has no user interface: on launch it starts the All-Apps activity of the Oplus system UI and immediately terminates itself, behaving like a virtual Home / app-list key.

**No root required. No permissions are declared.**

### Tested configuration

This tool was tested **only on a OnePlus Watch 2 Global running Wear OS 5.0**. It is not guaranteed to work on other devices, firmware, or regions.

### How it works

- Package: `com.example.homebutton`
- Primary target: `com.oplus.wearable.sysui` / `com.google.android.clockwork.sysui.experiences.globallauncher.AllAppsLauncherActivity`
- Fallback: an `android.intent.action.ALL_APPS` intent restricted to `com.oplus.wearable.sysui`
- After the call it runs `finishAffinity()` and kills its own process, leaving no background service.

### Install

```bash
adb install bins/oplus-wear-virtualhome.apk
```

Tap the icon once to open the system app list. It can also be placed as a shortcut on a watch face, notification, or third-party launcher.

### Artifact

| File | Size | MD5 |
|---|---:|---|
| bins/oplus-wear-virtualhome.apk | 16,892 B | `becc2c00047ec7943dcd49859400d654` |

### Repository layout

```
bins/   Prebuilt APK
src/    Source (manifest, Java, resources)
```

### License and terms

Licensed under the MIT License — see [LICENSE](LICENSE). Terms: [DISCLAIMER.md](DISCLAIMER.md). For lawful use on your own device and testing only.

---

## 简体中文

一个一键调出 Oplus 系统手表（如 OPPO/一加手表）**应用列表**的小工具。应用本身没有界面：启动后立即拉起 Oplus 系统 UI 的「全部应用」页并结束自己，效果等同于一个虚拟 Home / 应用列表键。

**不需要 root，Manifest 不声明任何权限。**

### 测试环境

本工具**仅在 OnePlus Watch 2 全球版、Wear OS 5.0 上测试过**，不保证在其他设备、固件或地区可用。

### 工作原理

- 包名：`com.example.homebutton`
- 主调用目标：`com.oplus.wearable.sysui` / `com.google.android.clockwork.sysui.experiences.globallauncher.AllAppsLauncherActivity`
- 兜底：向 `com.oplus.wearable.sysui` 发起 `android.intent.action.ALL_APPS`
- 调用后执行 `finishAffinity()` 并自杀进程，不留后台服务。

### 安装

```bash
adb install bins/oplus-wear-virtualhome.apk
```

点一下图标即可打开系统应用列表，也可作为快捷方式放到表盘、通知或第三方启动器中。

### 产物

| 文件 | 大小 | MD5 |
|---|---:|---|
| bins/oplus-wear-virtualhome.apk | 16,892 B | `becc2c00047ec7943dcd49859400d654` |

### 仓库结构

```
bins/   预编译 APK
src/    源码（清单、Java、资源）
```

### 许可证与条款

采用 MIT 许可证，见 [LICENSE](LICENSE)；使用条款见 [DISCLAIMER.md](DISCLAIMER.md)。仅供在你自己的设备上合法使用及测试。

---

## 繁體中文

一個一鍵叫出 Oplus 系統手錶（如 OPPO/一加手錶）**應用程式列表**的小工具。應用程式本身沒有介面：啟動後立即叫起 Oplus 系統 UI 的「全部應用程式」頁並結束自己，效果等同於一個虛擬 Home / 應用程式列表鍵。

**不需要 root，Manifest 不宣告任何權限。**

### 測試環境

本工具**僅在 OnePlus Watch 2 全球版、Wear OS 5.0 上測試過**，不保證在其他裝置、韌體或地區可用。

### 運作原理

- 套件名稱：`com.example.homebutton`
- 主要呼叫目標：`com.oplus.wearable.sysui` / `com.google.android.clockwork.sysui.experiences.globallauncher.AllAppsLauncherActivity`
- 備援：向 `com.oplus.wearable.sysui` 發起 `android.intent.action.ALL_APPS`
- 呼叫後執行 `finishAffinity()` 並自殺程序，不留背景服務。

### 安裝

```bash
adb install bins/oplus-wear-virtualhome.apk
```

點一下圖示即可開啟系統應用程式列表，也可做為捷徑放在錶面、通知或第三方啟動器中。

### 產物

| 檔案 | 大小 | MD5 |
|---|---:|---|
| bins/oplus-wear-virtualhome.apk | 16,892 B | `becc2c00047ec7943dcd49859400d654` |

### 倉庫結構

```
bins/   預編譯 APK
src/    原始碼（清單、Java、資源）
```

### 授權條款與條件

採用 MIT 授權條款，見 [LICENSE](LICENSE)；使用條款見 [DISCLAIMER.md](DISCLAIMER.md)。僅供在你自己的裝置上合法使用及測試。

---

## Donate

**English:** If you would like to donate to me:

**简体中文：** 如果你想捐赠支持我：

**繁體中文：** 如果你想捐贈支持我：

- USDT (BEP20): `0xf411865df639a6c39ba628856c4b193a3f7779a0`
- USDT (TRC20): `TCcHxQaE9As3a2nUBPYXXgue4HsPeHot8s`
- USDT (ERC20): `0xf411865df639a6c39ba628856c4b193a3f7779a0`
- HKD (FPS): Bank `930 EPAYLINKS TECHNOLOGY CO., LIMITED`; Account `ricklou2@outlook.com`
