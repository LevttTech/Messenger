package com.wapp.messenger.presentation.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.wapp.messenger.R;
import com.wapp.messenger.presentation.ui.viewholder.RegistrationViewHolder;

public class RegistrationActivity extends AppCompatActivity {

    private RegistrationViewHolder viewHolder;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initViewHolder();
        viewHolder.setButtonSignUpListener(new Runnable() {
            @Override
            public void run() {
                startActivity(UserActivity.newIntent(RegistrationActivity.this));
            }
        });
    }

    private void initViewHolder() {
        viewHolder = new RegistrationViewHolder(findViewById(R.id.main));
    }
    public static Intent newIntent(Context context) {
        return new Intent(context, RegistrationActivity.class);
    }
}