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
            AdbSetting.setEnabled(!AdbSetting.isEnabled());
        } catch (Exception exception) {
            Toast.makeText(this,
                    "root許可が必要だよ",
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
        boolean enabled;
        try {
            enabled = AdbSetting.isEnabled();
        } catch (Exception exception) {
            tile.setState(Tile.STATE_UNAVAILABLE);
            tile.setSubtitle("root許可が必要");
            tile.updateTile();
            return;
        }
        tile.setState(enabled ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.setSubtitle(enabled ? "有効" : "無効");
        tile.updateTile();
    }
}
