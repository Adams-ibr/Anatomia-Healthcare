package com.hamaacademy.app.network;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public final class NetworkClient {
    // Override with -PANATOMIA_API_BASE_URL=https://your-api/ when building.
    private static final String BASE_URL = BuildConfig.ANATOMIA_API_BASE_URL;
    private static Retrofit retrofit;

    private NetworkClient() {}

    public static Retrofit getRetrofitInstance() {
        if (retrofit == null) {
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(BuildConfig.DEBUG ? HttpLoggingInterceptor.Level.BASIC : HttpLoggingInterceptor.Level.NONE);
            OkHttpClient client = new OkHttpClient.Builder().addInterceptor(logging).build();
            retrofit = new Retrofit.Builder().baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create()).client(client).build();
        }
        return retrofit;
    }

    public static AnatomiaApi getApi() { return getRetrofitInstance().create(AnatomiaApi.class); }
}
