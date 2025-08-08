package com.wapp.messenger.presentation.ui.viewholder;

import android.util.Log;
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
                Log.d("VH",editTextForgotPassword.getText().toString());
                click.run();
            }
        });
    }
    public void setButtonResetPasswordListener(Runnable click) {
        setOnClickListener(buttonResetPassword, click);
    }
    public void setEmail(String email) {
        editTextForgotPassword.setText(email.trim());
    }
}
