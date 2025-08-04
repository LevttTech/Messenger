package com.wapp.messenger.presentation.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.wapp.messenger.R;
import com.wapp.messenger.presentation.ui.viewholder.LoginViewHolder;

public class LoginActivity extends AppCompatActivity {
    LoginViewHolder viewHolder;
    private static final String TAG = "LoginActivity";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        initLoginViewHolder();

        viewHolder.setButtonLoginListener(this, new Runnable() {
            @Override
            public void run() {
                startActivity(UserActivity.newIntent(LoginActivity.this));
            }
        });

        viewHolder.setRegistrationViewListener(this, new Runnable() {
            @Override
            public void run() {
                startActivity(RegistrationActivity.newIntent(LoginActivity.this));
            }
        });

        viewHolder.setForgotPasswordViewListener(this, new Runnable() {
            @Override
            public void run() {
                //TODO
            }
        });
    }

    private void initLoginViewHolder() {
        viewHolder = new LoginViewHolder(findViewById(R.id.main));
    }

}
