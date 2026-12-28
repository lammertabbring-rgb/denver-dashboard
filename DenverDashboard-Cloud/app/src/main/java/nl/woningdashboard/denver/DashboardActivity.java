package nl.woningdashboard.denver;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class DashboardActivity extends Activity {
    private WebView browser;
    private SharedPreferences settings;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN |
                WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        immersive();
        settings = getSharedPreferences("dashboard", Context.MODE_PRIVATE);
        browser = new WebView(this);
        browser.getSettings().setJavaScriptEnabled(true);
        browser.getSettings().setDomStorageEnabled(true);
        browser.setWebViewClient(new WebViewClient());
        setContentView(browser);
        String address = settings.getString("address", "");
        if (address.length() == 0) askAddress();
        else browser.loadUrl(address);
    }

    private void immersive() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
                View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
                View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
    }

    @Override public void onWindowFocusChanged(boolean focused) {
        super.onWindowFocusChanged(focused);
        if (focused) immersive();
    }

    private void askAddress() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(24, 16, 24, 8);
        TextView hint = new TextView(this);
        hint.setText("Vul het adres van het tabletdashboard in.");
        box.addView(hint);
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        input.setText(settings.getString("address", "http://"));
        box.addView(input);
        final EditText field = input;
        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Dashboardadres").setView(box)
                .setPositiveButton("Openen", null)
                .setNegativeButton("Sluiten", null).create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String address = field.getText().toString().trim();
                if (!(address.startsWith("http://") || address.startsWith("https://")) ||
                        android.net.Uri.parse(address).getHost() == null) {
                    field.setError("Vul een volledig adres in, inclusief http://");
                    return;
                }
                settings.edit().putString("address", address).apply();
                browser.loadUrl(address);
                dialog.dismiss();
            }
        });
    }

    @Override public void onBackPressed() {
        new AlertDialog.Builder(this).setTitle("Woningdashboard")
                .setItems(new String[] {"Dashboardadres wijzigen", "App afsluiten"},
                        new android.content.DialogInterface.OnClickListener() {
                            @Override public void onClick(android.content.DialogInterface d, int which) {
                                if (which == 0) askAddress(); else finish();
                            }
                        }).setNegativeButton("Annuleren", null).show();
    }
}
