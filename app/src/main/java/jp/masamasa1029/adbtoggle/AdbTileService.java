package jp.masamasa1029.adbtoggle;

import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.widget.Toast;

/** クイック設定タイルからUSBデバッグを切り替えるサービス。 */
public class AdbTileService extends TileService {

    /** タイルが表示されるたびに状態を反映する。 */
    @Override
    public void onStartListening() {
        super.onStartListening();
        updateTileState();
    }

    /** タイルをタップしたら有効・無効を反転する。 */
    @Override
    public void onClick() {
        super.onClick();
        try {
            AdbSetting.setEnabled(getContentResolver(),
                    !AdbSetting.isEnabled(getContentResolver()));
        } catch (SecurityException exception) {
            Toast.makeText(this,
                    "WRITE_SECURE_SETTINGS権限が未付与だよ。adbで付与してね",
                    Toast.LENGTH_LONG).show();
        }
        updateTileState();
    }

    /** タイルの見た目を現在の状態に合わせる。 */
    private void updateTileState() {
        Tile tile = getQsTile();
        if (tile == null) {
            return;
        }
        boolean enabled = AdbSetting.isEnabled(getContentResolver());
        tile.setState(enabled ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.setSubtitle(enabled ? "有効" : "無効");
        tile.updateTile();
    }
}
