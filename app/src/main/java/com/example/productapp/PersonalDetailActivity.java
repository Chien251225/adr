package com.example.productapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PersonalDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Kết nối đúng với file layout đã có
        setContentView(R.layout.activity_personal_detail);

        // Xử lý nút SAVE (Nếu bạn muốn thêm logic lưu trữ)
        Button btnSave = findViewById(R.id.btnSave);
        if (btnSave != null) {
            btnSave.setOnClickListener(v -> {
                Toast.makeText(this, "Thông tin đã được lưu!", Toast.LENGTH_SHORT).show();
            });
        }
    }
}