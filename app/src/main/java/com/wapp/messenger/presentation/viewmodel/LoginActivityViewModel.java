package com.wapp.messenger.presentation.viewmodel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.wapp.messenger.data.repository.AuthRepositoryImpl;
import com.wapp.messenger.domain.model.User;
import com.wapp.messenger.domain.repository.AuthRepository;
import com.wapp.messenger.domain.usecase.GetCurrentUserUseCase;
import com.wapp.messenger.domain.usecase.LoginUseCase;
import com.wapp.messenger.presentation.ui.viewholder.LoginViewHolder;
import com.wapp.messenger.presentation.util.LiveDataWrapper;

public class LoginActivityViewModel extends ViewModel {

    private AuthRepositoryImpl repository;
    private LoginUseCase loginUseCase;
    private GetCurrentUserUseCase userUseCase;
    private LiveDataWrapper<User> authState =  new LiveDataWrapper<>();


    public LiveData<LiveDataWrapper.State<User>> getAuthState() {
        return this.authState.getState();
    }

    public LoginActivityViewModel() {
        this.repository = new AuthRepositoryImpl();
        this.loginUseCase = new LoginUseCase(this.repository);
        this.userUseCase = new GetCurrentUserUseCase(this.repository);
        User user = userUseCase.execute();
        if(user!= null) {
            Log.d("VM","user alive");
            authState.setSuccess(user);
        }
    }

    public void login(String email, String password) {

        authState.setLoading();
        loginUseCase.execute(email, password, new AuthRepository.Callback<User>() {
            @Override
            public void onSuccess(User result) {
                Log.d("VM",result.toString());
                authState.setSuccess(result);
            }

            @Override
            public void onError(String _error) {
                Log.d("VM",_error);
                authState.setError(_error);
            }
        });
    }
}
