package com.example.productapp;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

// Lưu ý: Sử dụng 'interface' thay vì 'class' để Retrofit có thể làm việc
public interface ApiService {

    // API lấy toàn bộ danh sách sản phẩm
    @GET("products")
    Call<List<Product>> getProducts();

    // API tìm kiếm sản phẩm theo tên
    @GET("products/search")
    Call<List<Product>> searchProducts(@Query("name") String name);
}