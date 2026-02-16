package com.example.mytpnews.helpers;

import com.example.mytpnews.models.Article;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class GsonHelper {

    // Static method → we don't need to create object of GsonHelper
    public static List<Article> parseJson(String json) {

        // Create Gson object (from Gson library)
        Gson gson = new Gson();

        // Tell Gson: we want to convert JSON into List<Article>
        Type listType = new TypeToken<List<Article>>(){}.getType();

        // Convert JSON string into Java list
        return gson.fromJson(json, listType);
    }
}
