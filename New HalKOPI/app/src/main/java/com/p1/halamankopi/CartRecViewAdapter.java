package com.p1.halamankopi;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.Formatter;
import java.util.List;

public class CartRecViewAdapter extends RecyclerView.Adapter<CartRecViewAdapter.ViewHolder> {
    List<CartItem> listCartItem;


    public CartRecViewAdapter(List<CartItem> listCartItem) {
        this.listCartItem = listCartItem;
    }

    @NonNull
    @Override
    public CartRecViewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull CartRecViewAdapter.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        View layoutCartItem = holder.itemView;
//        Coffee cartCoffee = listCartItem.get(position).getCoffee();
        ImageView img = layoutCartItem.findViewById(R.id.imgCart);
        TextView lblName = layoutCartItem.findViewById(R.id.nameCart);
        TextView lblTopping = layoutCartItem.findViewById(R.id.toppingCart);
        TextView lblPrice = layoutCartItem.findViewById(R.id.priceCart);
        TextView lblQuantity = layoutCartItem.findViewById(R.id.sizeCart);
        ImageView btnDelete = layoutCartItem.findViewById(R.id.deleteCart);




        CartItem barangYangAdaDikeranjang = listCartItem.get(position);
        img.setImageDrawable(barangYangAdaDikeranjang.getCoffee().getImage());
        lblName.setText(barangYangAdaDikeranjang.getCoffee().getName());
        lblTopping.setText(barangYangAdaDikeranjang.getCoffee().getTopping());
        lblQuantity.setText(barangYangAdaDikeranjang.getQuantity() + "cups(" + barangYangAdaDikeranjang.getSize() + ")");
        Double pricePerCoffee = barangYangAdaDikeranjang.getCoffee().getPrice();

        if (barangYangAdaDikeranjang.getSize().equals("Small")) {
            pricePerCoffee = pricePerCoffee;
        } else if (barangYangAdaDikeranjang.getSize().equals("Medium")) {
//            pricePerCoffee *= 1.5;
            pricePerCoffee = pricePerCoffee + (pricePerCoffee * 50/100);
        } else if (barangYangAdaDikeranjang.getSize().equals("Large")) {
            pricePerCoffee = pricePerCoffee * 2;
        }

        Double subTotalPrice = pricePerCoffee * barangYangAdaDikeranjang.getQuantity();
        NumberFormat formatter = NumberFormat.getInstance();
        formatter.setMaximumFractionDigits(2);
        formatter.setMinimumFractionDigits(2);

        lblPrice.setText("$ " + formatter.format(subTotalPrice));


        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CartItem.myCart.remove(position);
               notifyDataSetChanged();

               CartActivity cartActivity = (CartActivity) layoutCartItem.getContext();
               cartActivity.LoadGrandTotal();
            }
        });


    }

    @Override
    public int getItemCount() {
        return listCartItem.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
