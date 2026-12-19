# AdbToggle

USBデバッグ (`adb_enabled`) の有効・無効を、アプリ画面と
クイック設定タイルから切り替える小さなアプリ。

adb_enabledは通常アプリから読み書きが制限されるため、root経由で
settingsコマンドから扱う。初回にroot許可が必要。

無効にするとadb接続はその場で切れる。再度有効にするのは
端末側の操作 (このアプリやタイル) かroot経由で行う。

## ビルド

依存ライブラリなしのJavaアプリ。Gradleを使わず、Android SDK
ツールだけでAPKを作る `build-manual.sh` を使う。署名鍵は
環境変数 `SIGNING_KEYSTORE` と
`SIGNING_KEYSTORE_PASSWORD_FILE` で渡す。
