package com.wapp.messenger.presentation.ui.viewholder;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.wapp.messenger.R;


public class RegistrationViewHolder {
    private final TextView textViewRegistrationTitle;
    private final EditText editTextEmailRegistration;
    private final EditText editTextPasswordRegistration;
    private final EditText editTextName;
    private final EditText editTextLastName;
    private final EditText editTextAge;
    private final Button buttonSignUp;
    public RegistrationViewHolder(View root) {
        textViewRegistrationTitle = root.findViewById(R.id.textViewRegistrationTitle);
        editTextEmailRegistration = root.findViewById(R.id.editTextEmailRegistration);
        editTextAge = root.findViewById(R.id.editTextAge);
        editTextLastName = root.findViewById(R.id.editTextLastName);
        editTextName = root.findViewById(R.id.editTextName);
        editTextPasswordRegistration = root.findViewById(R.id.editTextPasswordRegistration);
        buttonSignUp = root.findViewById(R.id.buttonSignUp);
    }
    public String getEmailInput() {
        return editTextEmailRegistration.getText().toString();
    }

    public String getPasswordInput() {
        return editTextPasswordRegistration.getText().toString();
    }

    public String getNameInput() {
        return editTextName.getText().toString();
    }

    public String getLastNameInput() {
        return editTextLastName.getText().toString();
    }

    public String getAgeInput() {
        return editTextAge.getText().toString();
    }

    public void setButtonText(String text) {
        buttonSignUp.setText(text);
    }

    public void setTitleText(String text) {
        textViewRegistrationTitle.setText(text);
    }

    public void setEmailError(String error) {
        editTextEmailRegistration.setError(error);
    }

    public void setPasswordError(String error) {
        editTextPasswordRegistration.setError(error);
    }

    public void setNameError(String error) {
        editTextName.setError(error);
    }

    public void setLastNameError(String error) {
        editTextLastName.setError(error);
    }

    public void setAgeError(String error) {
        editTextAge.setError(error);
    }
    public void setButtonSignUpListener(Runnable click) {
        buttonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                click.run();
            }
        });
    }
}
