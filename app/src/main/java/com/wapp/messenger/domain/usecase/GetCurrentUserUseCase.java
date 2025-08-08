package com.wapp.messenger.domain.usecase;

import com.wapp.messenger.domain.model.User;
import com.wapp.messenger.domain.repository.AuthRepository;

public class GetCurrentUserUseCase {

    private AuthRepository repository;
    public GetCurrentUserUseCase(AuthRepository repository) {
        this.repository = repository;
    }

    public User execute() {
        return repository.getCurrentUser();
    }
}
