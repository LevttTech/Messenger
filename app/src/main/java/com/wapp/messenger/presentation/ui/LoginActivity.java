package com.wapp.messenger.presentation.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.wapp.messenger.R;
import com.wapp.messenger.domain.model.User;
import com.wapp.messenger.presentation.ui.viewholder.LoginViewHolder;
import com.wapp.messenger.presentation.ui.viewholder.ResetPasswordViewHolder;
import com.wapp.messenger.presentation.util.LiveDataWrapper;
import com.wapp.messenger.presentation.viewmodel.LoginActivityViewModel;

public class LoginActivity extends AppCompatActivity {
    LoginViewHolder viewHolder;
    private static final String TAG = "LoginActivity";
    private android.util.Log Log;
    private LoginActivityViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        initLoginViewHolder();
        viewModel = new ViewModelProvider(this).get(LoginActivityViewModel.class);
        viewHolder.setButtonLoginListener(new Runnable() {
            @Override
            public void run() {
                String email = viewHolder.getEmailInput();
                String password = viewHolder.getPasswordInput();
                Log.d("LoginActivity",email +"|"+password);
                viewModel.login(email,password);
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
                startActivity(ResetPasswordActivity.newIntent(LoginActivity.this,viewHolder.getEmailInput()));
            }
        });
        observeViewModel();
    }

    private void observeViewModel() {
        viewModel.getAuthState().observe(this, new Observer<LiveDataWrapper.State<User>>() {
            @Override
            public void onChanged(LiveDataWrapper.State<User> userState) {
                switch (userState.getStatus()) {
                    case LOADING:
                        Log.d(TAG,"Loading state");
                        break;
                    case SUCCESS:
                        Log.d(TAG,"success" + userState.getData().toString());
                        User user = userState.getData();
                        if (user == null) break;

                        Intent intent = UserActivity.newIntent(LoginActivity.this);
                        startActivity(intent);
                        finish();
                        break;
                    case ERROR:
                        Log.d(TAG,"error");
                        break;
                }
            }
        });
    }
    private void initLoginViewHolder() {
        viewHolder = new LoginViewHolder(findViewById(R.id.main));
    }
}
