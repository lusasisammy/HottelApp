package com.example.kenya29614_modulec2;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import okhttp3.*;
import com.example.kenya29614_modulec2.models.Hotel;
import com.example.kenya29614_modulec2.models.User;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

public class ApiClient {
    private static final String BASE_URL = "http://your-server-url.com/api/";
    private static final OkHttpClient client = new OkHttpClient();
    private static final Gson gson = new Gson();

    public interface HotelCallback {
        void onSuccess(List<Hotel> hotels);
        void onError(String error);
    }

    public interface UserCallback {
        void onSuccess(User user);
        void onError(String error);
    }

    public static void getHotels(HotelCallback callback) {
        Request request = new Request.Builder()
                .url(BASE_URL + "hotels")
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onError(e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String json = response.body().string();
                    Type hotelListType = new TypeToken<List<Hotel>>(){}.getType();
                    List<Hotel> hotels = gson.fromJson(json, hotelListType);
                    callback.onSuccess(hotels);
                } else {
                    callback.onError("Server error: " + response.code());
                }
            }
        });
    }

    public static void searchHotels(String query, String startDate, String endDate, HotelCallback callback) {
        HttpUrl.Builder urlBuilder = HttpUrl.parse(BASE_URL + "hotels/search").newBuilder();
        urlBuilder.addQueryParameter("q", query);
        urlBuilder.addQueryParameter("startDate", startDate);
        urlBuilder.addQueryParameter("endDate", endDate);

        Request request = new Request.Builder()
                .url(urlBuilder.build())
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onError(e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String json = response.body().string();
                    Type hotelListType = new TypeToken<List<Hotel>>(){}.getType();
                    List<Hotel> hotels = gson.fromJson(json, hotelListType);
                    callback.onSuccess(hotels);
                } else {
                    callback.onError("Search error: " + response.code());
                }
            }
        });
    }

    public static void loginUser(String email, String password, UserCallback callback) {
        RequestBody formBody = new FormBody.Builder()
                .add("email", email)
                .add("password", password)
                .build();

        Request request = new Request.Builder()
                .url(BASE_URL + "login")
                .post(formBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onError(e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String json = response.body().string();
                    User user = gson.fromJson(json, User.class);
                    callback.onSuccess(user);
                } else {
                    callback.onError("Login failed: " + response.code());
                }
            }
        });
    }
}