package com.example.mealcategories;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("categories.php")
    Call<CategoryResponse> getCategories();
}