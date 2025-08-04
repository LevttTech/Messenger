package com.wapp.messenger.presentation.ui.viewholder;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.wapp.messenger.R;

public class LoginViewHolder {
    private final EditText editTextEmail;
    private final EditText editTextPassword;
    private final TextView textViewTitle;
    private final TextView textViewPassword;
    private final TextView textViewRegistration;
    private final Button buttonLogin;
    public LoginViewHolder(View rootView) {
        editTextEmail = rootView.findViewById(R.id.editTextEmail);
        editTextPassword = rootView.findViewById(R.id.editTextPassword);
        textViewTitle = rootView.findViewById(R.id.textViewTitle);
        textViewPassword = rootView.findViewById(R.id.textViewForgotPassword);
        textViewRegistration = rootView.findViewById(R.id.textViewRegistration);
        buttonLogin = rootView.findViewById(R.id.buttonLogin);
    }

    private void setClickListener(View view, Runnable click) {
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                click.run();
            }
        });
    }
    public void setButtonLoginListener(Context context, Runnable click) {
        setClickListener(buttonLogin, click);
    }

    public void setRegistrationViewListener(Context context, Runnable click) {
        setClickListener(textViewRegistration, click);
    }

    public void setForgotPasswordViewListener(Context context, Runnable click) {
        setClickListener(textViewPassword, click);
    }

}
