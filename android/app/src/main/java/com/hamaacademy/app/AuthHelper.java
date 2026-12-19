package com.hamaacademy.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.hamaacademy.app.network.NetworkClient;
import com.hamaacademy.app.network.AuthApi;
import com.hamaacademy.app.models.User;

public class AuthHelper {
    private static final String PREFS_NAME = "AnatomiaPrefs";
    private static final String KEY_TOKEN = "auth_token";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_USER_NAME = "user_name";

    private SharedPreferences sharedPrefs;
    private AuthApi authApi;

    public AuthHelper(Context context) {
        sharedPrefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        authApi = NetworkClient.getRetrofitInstance().create(AuthApi.class);
    }

    public boolean isLoggedIn() {
        return getToken() != null && !getToken().trim().isEmpty();
    }

    public String getToken() {
        return sharedPrefs.getString(KEY_TOKEN, null);
    }

    public String getUserName() {
        return sharedPrefs.getString(KEY_USER_NAME, "Guest");
    }

    public void login(User user, OnAuthCallback callback) {
        authApi.login(user).enqueue(new retrofit2.Callback<User>() {
            @Override
            public void onResponse(retrofit2.Response<User> response) {
                if (response.isSuccessful() && response.body() != null) {
                    saveAuth(response.body());
                    if (callback != null) callback.onSuccess(response.body());
                } else {
                    String errorMsg = "Login failed";
                    if (response.code() == 401) errorMsg = "Invalid credentials";
                    if (callback != null) callback.onError(errorMsg);
                }
            }

            @Override
            public void onFailure(Throwable t) {
                if (callback != null) callback.onError("Network error - check connection");
            }
        });
    }

    public void register(User user, OnAuthCallback callback) {
        authApi.register(user).enqueue(new retrofit2.Callback<User>() {
            @Override
            public void onResponse(retrofit2.Response<User> response) {
                if (response.isSuccessful() && response.body() != null) {
                    saveAuth(response.body());
                    if (callback != null) callback.onSuccess(response.body());
                } else {
                    String errorMsg = "Registration failed";
                    if (response.code() == 409) errorMsg = "Email already exists";
                    if (callback != null) callback.onError(errorMsg);
                }
            }

            @Override
            public void onFailure(Throwable t) {
                if (callback != null) callback.onError("Network error");
            }
        });
    }

    public void logout() {
        SharedPreferences.Editor editor = sharedPrefs.edit();
        editor.remove(KEY_TOKEN).remove(KEY_USER_EMAIL).remove(KEY_USER_NAME).apply();
        // TODO: navigate to login screen
    }

    private void saveAuth(User user) {
        SharedPreferences.Editor editor = sharedPrefs.edit();
        if (user.getToken() == null || user.getToken().trim().isEmpty()) return;
        editor.putString(KEY_TOKEN, user.getToken())
              .putString(KEY_USER_EMAIL, user.getEmail())
              .putString(KEY_USER_NAME, user.getName()).apply();
    }

    public interface OnAuthCallback {
        void onSuccess(User user);
        void onError(String message);
    }
}