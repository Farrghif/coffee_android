package com.p1.halamankopi;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HomeRecViewProductAdapterNew extends RecyclerView.Adapter<HomeRecViewProductAdapterNew.ViewHolder> {
    List<Coffee> listCoffee;

    public HomeRecViewProductAdapterNew(List<Coffee> listCoffee) {
        this.listCoffee = listCoffee;
    }

    @NonNull
    @Override
    public HomeRecViewProductAdapterNew.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull HomeRecViewProductAdapterNew.ViewHolder holder, int position) {
        View layoutProduct = holder.itemView;
        Coffee coffee = listCoffee.get(position);

        ImageView gambarCoffee = layoutProduct.findViewById(R.id.gambarKopi);
        TextView namaCoffee = layoutProduct.findViewById(R.id.namaKopi);
        TextView hargaCoffee = layoutProduct.findViewById(R.id.harga);
        TextView toppingCoffee = layoutProduct.findViewById(R.id.topping);
        TextView ratingCoffee = layoutProduct.findViewById(R.id.rating);

        gambarCoffee.setImageDrawable(coffee.getImage());
        namaCoffee.setText(coffee.getName());
        hargaCoffee.setText(coffee.getPrice().toString());
        toppingCoffee.setText(coffee.getTopping());
        ratingCoffee.setText(coffee.getRating().toString());

        layoutProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Coffee.selectedCoffee = coffee;
                Intent intent = new Intent(layoutProduct.getContext(),CoffeeDetailActivity.class);
                layoutProduct.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listCoffee.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
