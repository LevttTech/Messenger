package com.wapp.messenger.domain.usecase;

import com.wapp.messenger.domain.repository.AuthRepository;

public class RegisterUseCase {
    private AuthRepository repository;

    public RegisterUseCase(AuthRepository repository) {
        this.repository = repository;
    }

    public void registerUser() {

    }
}
