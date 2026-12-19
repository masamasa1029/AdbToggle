package jp.masamasa1029.adbtoggle;

import android.content.ContentResolver;
import android.provider.Settings;

/**
 * USBデバッグの有効・無効を読み書きする共通処理。
 *
 * 用語ガイド:
 * - adb_enabled: USBデバッグの有効状態を持つGlobal設定キー
 *
 * 書き込みには WRITE_SECURE_SETTINGS 権限が必要で、adb か root で
 * 一度だけ付与する:
 *   adb shell pm grant jp.masamasa1029.adbtoggle \
 *       android.permission.WRITE_SECURE_SETTINGS
 */
final class AdbSetting {

    private AdbSetting() {
    }

    /** USBデバッグが有効かどうかを返す。 */
    static boolean isEnabled(ContentResolver contentResolver) {
        return Settings.Global.getInt(
                contentResolver, Settings.Global.ADB_ENABLED, 0) != 0;
    }

    /** USBデバッグの有効・無効を書き込む。権限が無ければ例外。 */
    static void setEnabled(ContentResolver contentResolver, boolean enabled) {
        Settings.Global.putInt(
                contentResolver, Settings.Global.ADB_ENABLED, enabled ? 1 : 0);
    }
}
