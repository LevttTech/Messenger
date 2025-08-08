package com.wapp.messenger.presentation.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.wapp.messenger.R;
import com.wapp.messenger.presentation.ui.viewholder.ResetPasswordViewHolder;

public class ResetPasswordActivity extends AppCompatActivity {
    private static final String EXTRA_EMAIL="EXTRA_EMAIL";
    private ResetPasswordViewHolder viewHolder;
    private String email;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reset_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initViewHolder();
        email = getIntent().getStringExtra(EXTRA_EMAIL);
        viewHolder.setEmail(email);
        viewHolder.setButtonResetPasswordListener(new Runnable() {
            @Override
            public void run() {
                finish();
            }
        });
    }

    public void initViewHolder() {
        viewHolder = new ResetPasswordViewHolder(findViewById(R.id.main));
    }
    public static Intent newIntent(Context context, String email) {
        Intent intent = new Intent(context, ResetPasswordActivity.class);
        intent.putExtra(EXTRA_EMAIL,email);

        return intent;
    }
}