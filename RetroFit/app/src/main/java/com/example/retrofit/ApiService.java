package com.example.retrofit;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("posts/1")
    Call<Post> getPostOne();

    @GET("posts/2")
    Call<Post> getPostTwo();
}
