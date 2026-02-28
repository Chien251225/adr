package com.example.productapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Kết nối với file giao diện XML
        setContentView(R.layout.activity_product_detail);

        // 1. Ánh xạ các View từ file activity_product_detail.xml
        ImageView imgDetail = findViewById(R.id.imgDetail);
        TextView tvNameDetail = findViewById(R.id.tvNameDetail);
        TextView tvPriceDetail = findViewById(R.id.tvPriceDetail);

        // 2. Lấy dữ liệu được gửi từ ProductAdapter thông qua Intent
        // Lưu ý: Các "Key" (p_name, p_price, p_image) phải khớp chính xác với bên Adapter
        String name = getIntent().getStringExtra("p_name");
        double price = getIntent().getDoubleExtra("p_price", 0);
        String imageUrl = getIntent().getStringExtra("p_image");

        // 3. Hiển thị dữ liệu lên giao diện
        if (name != null) {
            tvNameDetail.setText(name);
        }

        tvPriceDetail.setText("Price: $" + price);

        // Sử dụng Glide để tải ảnh từ URL vào ImageView
        Glide.with(this)
                .load(imageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(imgDetail);
    }
}