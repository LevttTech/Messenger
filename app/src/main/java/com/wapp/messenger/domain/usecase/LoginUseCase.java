package com.wapp.messenger.domain.usecase;

import android.util.Log;

import com.wapp.messenger.domain.model.User;
import com.wapp.messenger.domain.repository.AuthRepository;

import javax.security.auth.callback.Callback;

public class LoginUseCase {
    private AuthRepository repository;

    public LoginUseCase(AuthRepository repository) {
        this.repository = repository;
    }

    public void execute(String email, String password, AuthRepository.Callback<User> callback) {
        String emailTrim = email.trim();
        Log.d("VM","inexecute");
        if (emailTrim.isEmpty() || password.isEmpty()) {
            callback.onError("Fields shouldn`t be empty");
        } else {
            this.repository.authentication(emailTrim, password,
                    new AuthRepository.Callback<User>() {
                @Override
                public void onSuccess(User result) {
                    Log.d("VM","tyta");
                    callback.onSuccess(result);
                }

                @Override
                public void onError(String error) {
                    Log.d("VM",error);
                    callback.onError(error);
                }
            });
        }
    }
}
