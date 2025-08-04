package com.wapp.messenger.presentation.ui.viewholder;

import android.content.Context;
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

    public void setOnClickListenerButton(Runnable click) {
        buttonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                click.run();
            }
        });
    }
}
