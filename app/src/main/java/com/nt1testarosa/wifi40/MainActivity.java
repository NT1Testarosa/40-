package com.nt1testarosa.wifi40;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 36, 28, 36);
        root.setBackgroundColor(Color.rgb(13, 19, 32));

        TextView title = new TextView(this);
        title.setText("Wi-Fi 2.4 GHz");
        title.setTextColor(Color.WHITE);
        title.setTextSize(27);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = new TextView(this);
        subtitle.setText("Контроллер ширины канала");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(16);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = 12; sp.bottomMargin = 44;
        root.addView(subtitle, sp);

        Button action = new Button(this);
        action.setText("ВКЛЮЧИТЬ\n40 MHz");
        action.setTextSize(22);
        action.setAllCaps(false);
        action.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        action.setTextColor(Color.WHITE);
        action.setBackgroundTintList(ColorStateList.valueOf(Color.rgb(36, 112, 220)));
        root.addView(action, new LinearLayout.LayoutParams(-1, 180));

        TextView note = new TextView(this);
        note.setText("Проверка возможности изменения. Приложение не будет показывать успех без подтверждения.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(14);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, -2);
        np.topMargin = 30;
        root.addView(note, np);

        action.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("Изменение 40 MHz")
            .setMessage("Android 15 / HyperOS не предоставляет обычным приложениям API для принудительного включения ширины 40 MHz на 2.4 GHz.\n\nShizuku без Root не гарантирует доступ к настройкам драйвера Wi-Fi.\n\nЧтобы включить 40 MHz, открой настройки роутера и установи ширину канала 40 MHz, если роутер и региональные ограничения это допускают.")
            .setPositiveButton("ПОНЯТНО", (d, w) -> d.dismiss())
            .show());
        setContentView(root);
    }
}
