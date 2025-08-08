package com.wapp.messenger.domain.repository;


import com.wapp.messenger.domain.model.User;

public interface AuthRepository {
    void authentication (String email, String password, Callback<User> callback);
    User getCurrentUser();

    interface Callback<T> {
        void onSuccess(T result);
        void onError(String error);
    }
}
