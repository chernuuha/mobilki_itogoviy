package com.example.projectkostin.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.projectkostin.R;
import com.example.projectkostin.database.DatabaseHelper;
import com.example.projectkostin.model.CartItem;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private java.util.List<CartItem> cartItems;
    private OnCartActionListener listener;

    public interface OnCartActionListener {
        void onCartUpdated();
    }

    public CartAdapter(java.util.List<CartItem> cartItems, OnCartActionListener listener) {
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartItem item = cartItems.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvName, tvPrice;
        View btnDelete;

        ViewHolder(View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivCartImage);
            tvName = itemView.findViewById(R.id.tvCartName);
            tvPrice = itemView.findViewById(R.id.tvCartPrice);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        void bind(CartItem item) {
            // Загрузка изображения
            String imageName = item.getProduct().getImageResName();
            int resId = itemView.getContext().getResources().getIdentifier(imageName, "drawable", itemView.getContext().getPackageName());
            ivImage.setImageResource(resId != 0 ? resId : R.drawable.ic_launcher_foreground);

            tvName.setText(item.getProduct().getName());
            tvPrice.setText("€" + String.format("%.0f", item.getProduct().getPrice()));

            btnDelete.setOnClickListener(v -> {
                DatabaseHelper dbHelper = new DatabaseHelper(itemView.getContext());
                dbHelper.removeFromCart(item.getProduct().getId());
                cartItems.remove(getAdapterPosition());
                notifyItemRemoved(getAdapterPosition());
                if (listener != null) listener.onCartUpdated();
            });
        }
    }
}