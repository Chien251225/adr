package com.example.productapp;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {
    private List<Product> list;

    public ProductAdapter(List<Product> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Kết nối với file giao diện item_product.xml
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product p = list.get(position);

        // 1. Hiển thị thông tin cơ bản
        holder.txtTitle.setText(p.title);
        holder.txtPrice.setText("$" + p.price);

        // 2. Tải hình ảnh bằng thư viện Glide
        Glide.with(holder.itemView.getContext())
                .load(p.image)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.img);

        // 3. Xử lý sự kiện click vào item để xem CHI TIẾT SẢN PHẨM
        holder.itemView.setOnClickListener(v -> {
            // Khởi tạo Intent chuyển từ màn hình hiện tại sang ProductDetailActivity
            Intent intent = new Intent(v.getContext(), ProductDetailActivity.class);

            // Gửi dữ liệu sản phẩm đi kèm
            intent.putExtra("p_name", p.title);
            intent.putExtra("p_price", p.price);
            intent.putExtra("p_image", p.image);

            // Bắt đầu chuyển màn hình
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView txtTitle, txtPrice;

        public ViewHolder(View v) {
            super(v);
            // Ánh xạ các View từ file item_product.xml
            img = v.findViewById(R.id.imgProduct);
            txtTitle = v.findViewById(R.id.txtTitle);
            txtPrice = v.findViewById(R.id.txtPrice);
        }
    }
}