package me.est412.eternal;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ActionBar;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {
    int i = 0;

    TextView textView;

    Timer timer;

    int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_FULLSCREEN
            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE;

    @Override
    protected void onResume() {
        super.onResume();
        // Hide both the navigation bar and the status bar.
        // SYSTEM_UI_FLAG_FULLSCREEN is only available on Android 4.1 and higher, but as
        // a general rule, you should design your app to hide the status bar whenever you
        // hide the navigation bar.
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(uiOptions);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        View decorView = getWindow().getDecorView();
        decorView.setOnSystemUiVisibilityChangeListener(i1 -> {
            if (decorView.getSystemUiVisibility() == uiOptions) return;
            new Handler().postDelayed(() -> {
                runOnUiThread(() -> {
                    decorView.setSystemUiVisibility(uiOptions);
                });
            }, 5000);
        });

        setContentView(R.layout.activity_main);
        //textView = findViewById(R.id.taimer);
        //textView.setText("");

//        timer = new Timer();
//
//        timer.schedule(new TimerTask() {
//                           @Override
//                           public void run() {
//                               runOnUiThread(() -> textView.setText(String.format("%d", i++)));
//                           }
//                       },
//                0, 1000);
    }

}
