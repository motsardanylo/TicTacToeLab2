package stu.cn.ua.tictactoe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        findViewById(R.id.signInButton).setOnClickListener(v -> signIn());
    }

    private void signIn() {
        String login = ((EditText) findViewById(R.id.loginEditText))
                .getText().toString().trim();
        String password = ((EditText) findViewById(R.id.passwordEditText))
                .getText().toString();
        if (login.isEmpty()) {
            Toast.makeText(this, R.string.error_empty_login, Toast.LENGTH_SHORT).show();
        } else if (password.length() < 4) {
            Toast.makeText(this, R.string.error_short_password, Toast.LENGTH_SHORT).show();
        } else {
            startActivity(new Intent(this, GameActivity.class)
                    .putExtra(GameActivity.EXTRA_LOGIN, login));
            finish();
        }
    }
}
