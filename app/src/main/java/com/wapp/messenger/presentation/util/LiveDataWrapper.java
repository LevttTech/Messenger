package com.wapp.messenger.presentation.util;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class LiveDataWrapper<T> {
    private final MutableLiveData<State<T>> state = new MutableLiveData<>();

    public static class State<T> {
        private final Status status;
        private final T data;
        private final String msg;

        private State(Status status, T data, String msg) {
            this.status = status;
            this.data = data;
            this.msg = msg;
        }

        public static <T> State<T> loading() {
            return new State<>(Status.LOADING, null ,"loading");
        }

        public static <T> State<T> success(T data) {
            return new State<>(Status.SUCCESS, data, "success");
        }

        public static <T> State<T> error(String msg) {
            return new State<>(Status.ERROR, null, msg);
        }
        public Status getStatus() {
            return status;
        }

        public T getData() {
            return data;
        }

        public String getErrorMessage() {
            return msg;
        }

    }

    public LiveData<State<T>> getState() {
        return state;
    }

    public void setLoading() {
        state.postValue(State.loading());
    }

    public void setSuccess(T data) {
        state.postValue(State.success(data));
    }

    public void setError(String errorMessage) {
        state.postValue(State.error(errorMessage));
    }
    public enum Status{
        LOADING,
        SUCCESS,
        ERROR
    }
}
