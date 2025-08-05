package com.wapp.messenger.presentation.ui.viewholder;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.wapp.messenger.R;

public class ResetPasswordViewHolder {
    private TextView textViewForgotPassword;
    private EditText editTextForgotPassword;
    private Button buttonResetPassword;
    public ResetPasswordViewHolder(View root) {
        textViewForgotPassword = root.findViewById(R.id.textViewForgotPassword);
        editTextForgotPassword = root.findViewById(R.id.editTextForgotPassword);
        buttonResetPassword = root.findViewById(R.id.buttonResetPassword);
    }

    private void setOnClickListener(View view, Runnable click) {
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                click.run();
            }
        });
    }
    public void setButtonResetPasswordListener(Runnable click) {
        setOnClickListener(buttonResetPassword, click);
    }
}
