package jp.masamasa1029.adbtoggle;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * USBデバッグの有効・無効を読み書きする共通処理。
 *
 * 用語ガイド:
 * - adb_enabled: USBデバッグの有効状態を持つGlobal設定キー
 *
 * このキーは通常アプリからは読み書きが制限されるため、root経由で
 * settingsコマンドから扱う。初回にroot許可が必要。
 */
final class AdbSetting {

    private AdbSetting() {
    }

    /** USBデバッグが有効かどうかをroot経由で読む。 */
    static boolean isEnabled() throws Exception {
        Process process = Runtime.getRuntime().exec(new String[]{
                "su", "-c", "settings get global adb_enabled"});
        String output;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream()))) {
            output = reader.readLine();
        }
        if (process.waitFor() != 0 || output == null) {
            throw new SecurityException("su settings get failed");
        }
        return "1".equals(output.trim());
    }

    /** USBデバッグの有効・無効をroot経由で書き込む。 */
    static void setEnabled(boolean enabled) throws Exception {
        Process process = Runtime.getRuntime().exec(new String[]{
                "su", "-c",
                "settings put global adb_enabled " + (enabled ? "1" : "0")});
        if (process.waitFor() != 0) {
            throw new SecurityException("su settings put failed");
        }
    }
}
