package com.example.mealcategories;

import com.google.gson.annotations.SerializedName;

public class Category {

    @SerializedName("idCategory")
    private String id;

    @SerializedName("strCategory")
    private String name;

    @SerializedName("strCategoryThumb")
    private String imageUrl;

    @SerializedName("strCategoryDescription")
    private String description;

    public String getId() { return id; }
    public String getName() { return name; }
    public String getImageUrl() { return imageUrl; }
    public String getDescription() { return description; }
}