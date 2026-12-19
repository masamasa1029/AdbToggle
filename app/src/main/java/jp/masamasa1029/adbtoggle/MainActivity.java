package jp.masamasa1029.adbtoggle;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/** USBデバッグの状態表示と切り替えを行う画面。 */
public class MainActivity extends Activity {

    private TextView statusLabel;

    /** 画面を作り、現在の状態を表示する。 */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout rootLayout = new LinearLayout(this);
        rootLayout.setOrientation(LinearLayout.VERTICAL);
        rootLayout.setFitsSystemWindows(true);
        int paddingPixels = (int) (24 * getResources().getDisplayMetrics().density);
        rootLayout.setPadding(paddingPixels, paddingPixels, paddingPixels, paddingPixels);

        TextView titleLabel = new TextView(this);
        titleLabel.setText("USBデバッグ");
        titleLabel.setTextSize(20);
        rootLayout.addView(titleLabel);

        statusLabel = new TextView(this);
        statusLabel.setTextSize(16);
        rootLayout.addView(statusLabel);

        LinearLayout.LayoutParams buttonSpacing = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        buttonSpacing.topMargin = paddingPixels / 2;

        Button toggleButton = new Button(this);
        toggleButton.setText("有効 / 無効を切り替える");
        toggleButton.setLayoutParams(buttonSpacing);
        toggleButton.setOnClickListener(view -> toggleAdb());
        rootLayout.addView(toggleButton);

        Button reloadButton = new Button(this);
        reloadButton.setText("再読み込み");
        reloadButton.setLayoutParams(buttonSpacing);
        reloadButton.setOnClickListener(view -> updateStatusLabel());
        rootLayout.addView(reloadButton);

        setContentView(rootLayout);
        updateStatusLabel();
    }

    /** 画面へ戻るたびに状態を読み直す。 */
    @Override
    protected void onResume() {
        super.onResume();
        if (statusLabel != null) {
            updateStatusLabel();
        }
    }

    /** 現在の状態をラベルへ表示する。 */
    private void updateStatusLabel() {
        try {
            statusLabel.setText("現在: "
                    + (AdbSetting.isEnabled() ? "有効" : "無効"));
        } catch (Exception exception) {
            statusLabel.setText("現在: 取得できない (root許可が必要だよ)");
        }
    }

    /** USBデバッグの有効・無効を反転する。 */
    private void toggleAdb() {
        try {
            AdbSetting.setEnabled(!AdbSetting.isEnabled());
        } catch (Exception exception) {
            Toast.makeText(this,
                    "root許可が必要だよ",
                    Toast.LENGTH_LONG).show();
        }
        updateStatusLabel();
    }
}
