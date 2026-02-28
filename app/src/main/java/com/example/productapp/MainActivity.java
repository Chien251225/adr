package com.example.productapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import com.example.productapp.PersonalDetailActivity;

public class MainActivity extends AppCompatActivity {
    RecyclerView rv;
    ApiService apiService;
    EditText edtSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ các View từ XML
        rv = findViewById(R.id.recyclerView);
        edtSearch = findViewById(R.id.edtSearch);

        // Thiết lập hiển thị dạng lưới 2 cột (Question 2: Create Layout - 5đ)
        rv.setLayoutManager(new GridLayoutManager(this, 2));

        // 1. Khởi tạo Retrofit kết nối tới Backend Node.js
        // Sử dụng 10.0.2.2 nếu bạn dùng trình giả lập Android (Emulator)
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://10.0.2.2:3000/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        apiService = retrofit.create(ApiService.class);

        // 2. Chuyển sang trang Personal Detail khi nhấn Avatar (Bonus - 1đ)
        findViewById(R.id.imgAvatar).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, PersonalDetailActivity.class));
        });

        // 3. Xử lý tìm kiếm sản phẩm (Question 1: Search - 3đ)
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                getData(s.toString());
            }
            @Override public void beforeTextChanged(CharSequence s, int i, int i1, int i2) {}
            @Override public void afterTextChanged(Editable editable) {}
        });

        // Load danh sách sản phẩm ban đầu (Question 1: Get all - 3đ)
        getData("");
    }

    // Hàm gọi API tích hợp vào ứng dụng (Question 2: Integration - 3đ)
    void getData(String query) {
        Call<List<Product>> call = query.isEmpty() ? apiService.getProducts() : apiService.searchProducts(query);

        call.enqueue(new Callback<List<Product>>() {
            @Override
            public void onResponse(Call<List<Product>> call, Response<List<Product>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Đổ dữ liệu vào Adapter để hiển thị lên màn hình
                    rv.setAdapter(new ProductAdapter(response.body()));
                }
            }

            @Override
            public void onFailure(Call<List<Product>> call, Throwable t) {
                // Xử lý lỗi kết nối nếu cần
            }
        });
    }
}