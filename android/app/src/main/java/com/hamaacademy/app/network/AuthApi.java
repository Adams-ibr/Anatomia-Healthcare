package com.hamaacademy.app.network;

import com.hamaacademy.app.models.User;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AuthApi {
    @POST("api/auth/login")
    Call<User> login(@Body User user);

    @POST("api/auth/register")
    Call<User> register(@Body User user);
}