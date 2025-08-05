package com.wapp.messenger.presentation.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.wapp.messenger.R;
import com.wapp.messenger.presentation.ui.viewholder.LoginViewHolder;
import com.wapp.messenger.presentation.ui.viewholder.ResetPasswordViewHolder;

public class LoginActivity extends AppCompatActivity {
    LoginViewHolder viewHolder;
    private static final String TAG = "LoginActivity";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        initLoginViewHolder();

        viewHolder.setButtonLoginListener(new Runnable() {
            @Override
            public void run() {
                startActivity(UserActivity.newIntent(LoginActivity.this));
            }
        });

        viewHolder.setRegistrationViewListener(new Runnable() {
            @Override
            public void run() {
                startActivity(RegistrationActivity.newIntent(LoginActivity.this));
            }
        });

        viewHolder.setForgotPasswordViewListener(new Runnable() {
            @Override
            public void run() {
                startActivity(ResetPasswordActivity.newIntent(LoginActivity.this,"abc"));
            }
        });
    }

    private void initLoginViewHolder() {
        viewHolder = new LoginViewHolder(findViewById(R.id.main));
    }
}
