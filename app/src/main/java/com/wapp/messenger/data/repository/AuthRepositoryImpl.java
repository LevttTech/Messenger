package com.wapp.messenger.data.repository;

import android.telecom.Call;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.wapp.messenger.domain.model.User;
import com.wapp.messenger.domain.repository.AuthRepository;

public class AuthRepositoryImpl implements AuthRepository {
    private FirebaseAuth auth;
    public AuthRepositoryImpl() {
        auth = FirebaseAuth.getInstance();
    }

    @Override
    public void authentication(String email, String password,Callback<User> callback) {
        auth.signInWithEmailAndPassword(email,password)
                .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                    @Override
                    public void onSuccess(AuthResult authResult) {
                        FirebaseUser user = authResult.getUser();
                        if (user == null) {
                            Log.d("VM","usernull");
                        } else {
                            callback.onSuccess(new User(user.getUid(),user.getEmail(),user.getDisplayName(), null));
                        }
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.d("VM",e.getMessage());
                        callback.onError(e.getMessage());
                    }
                });

        Log.d("VM","in");

    }

    @Override
    public User getCurrentUser() {
        FirebaseUser user = auth.getCurrentUser();
        if(user == null) return null;
        return new User(user.getUid(),user.getEmail(),user.getDisplayName(), null);
    }


}
