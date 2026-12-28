package stu.cn.ua.tictactoe;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;

public class SplashActivity extends BaseActivity {

    private static final String KEY_DEADLINE = "DEADLINE";

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable openLogin = () -> {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    };
    private long deadline;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        deadline = savedInstanceState != null
                ? savedInstanceState.getLong(KEY_DEADLINE)
                : SystemClock.elapsedRealtime() + 2000;
    }

    @Override
    protected void onStart() {
        super.onStart();
        handler.postDelayed(openLogin,
                Math.max(0, deadline - SystemClock.elapsedRealtime()));
    }

    @Override
    protected void onStop() {
        super.onStop();
        handler.removeCallbacks(openLogin);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putLong(KEY_DEADLINE, deadline);
    }
}
