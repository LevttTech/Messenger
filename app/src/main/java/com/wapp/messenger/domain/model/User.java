package com.wapp.messenger.domain.model;


import com.google.firebase.auth.FirebaseUser;

public class User {
    private final String uid;
    private final String email;
    private final String fullName;
    private final String age;

    public User(String uid, String email, String fullName, String age) {
        this.uid = uid;
        this.email = email;
        this.fullName = fullName;
        this.age = age;

    }

    public String getUid() {
        return uid;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "User{" +
                "uid='" + uid + '\'' +
                ", email='" + email + '\'' +
                ", fullName='" + fullName + '\'' +
                ", age='" + age + '\'' +
                '}';
    }
}