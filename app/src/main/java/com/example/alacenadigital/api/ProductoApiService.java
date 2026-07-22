package com.example.alacenadigital.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ProductoApiService {
    @GET("api/v2/product/{codigo}.json")
    Call<ProductoResponse> obtenerProducto(
            @Path("codigo") String codigo
    );
}
