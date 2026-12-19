# AdbToggle

USBデバッグ (`adb_enabled`) の有効・無効を、アプリ画面と
クイック設定タイルから切り替える小さなアプリ。

書き込みには WRITE_SECURE_SETTINGS 権限が必要で、adb か root で
一度だけ付与する。

```
adb shell pm grant jp.masamasa1029.adbtoggle \
    android.permission.WRITE_SECURE_SETTINGS
```

無効にするとadb接続はその場で切れる。再度有効にするのは
端末側の操作 (このアプリやタイル) かroot経由で行う。

## ビルド

依存ライブラリなしのJavaアプリ。Gradleを使わず、Android SDK
ツールだけでAPKを作る `build-manual.sh` を使う。署名鍵は
環境変数 `SIGNING_KEYSTORE` と
`SIGNING_KEYSTORE_PASSWORD_FILE` で渡す。
