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

    public String getEmailInput() {
        return editTextEmail.getText().toString();
    }

    public String getPasswordInput() {
        return editTextPassword.getText().toString();
    }

    public void setButtonText(String text) {
        buttonLogin.setText(text);
    }

    public void setTitleText(String text) {
        textViewTitle.setText(text);
    }

    public void setErrorMessage(String message) {
        textViewPassword.setText(message);
    }

    public void setRegistrationText(String text) {
        textViewRegistration.setText(text);
    }

    public void setButtonLoginListener(Runnable click) {
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                click.run();
            }
        });
    }

    public void setRegistrationViewListener(Runnable click) {
        textViewRegistration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                click.run();
            }
        });
    }

    public void setForgotPasswordViewListener(Runnable click) {
        textViewPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
    }

    public void setEditTextEmailListener(Runnable click) {
        editTextEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                click.run();
            }
        });
    }

    public void setEditTextPasswordListener(Runnable click) {
        editTextPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                click.run();
            }
        });
    }

}
