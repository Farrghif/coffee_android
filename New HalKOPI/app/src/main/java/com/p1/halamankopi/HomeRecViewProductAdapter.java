package com.p1.halamankopi;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class HomeRecViewProductAdapter extends RecyclerView.Adapter<HomeRecViewProductAdapter.ViewHolder> {
    Drawable[][] dataGambar;
    Integer[][] dataIDGambar;
    String[][] dataNama;
    String[][] dataTopping;
    Double[][] dataHarga;
    Double[][] dataRating;

    int selectedCategoryPosition = 0;


    public HomeRecViewProductAdapter(Drawable[][] dataGambar, Integer[][] dataIDGambar, String[][] dataNama, String[][] dataTopping, Double[][] dataHarga, Double[][] dataRating) {
        this.dataGambar = dataGambar;
        this.dataIDGambar = dataIDGambar;
        this.dataNama = dataNama;
        this.dataTopping = dataTopping;
        this.dataHarga = dataHarga;
        this.dataRating = dataRating;
    }

    public void updateData(Drawable[][] dataGambar, Integer[][] dataIDGambar, String[][] dataNama, String[][] dataTopping, Double[][] dataHarga, Double[][] dataRating) {
        this.dataGambar = dataGambar;
        this.dataIDGambar = dataIDGambar;
        this.dataNama = dataNama;
        this.dataTopping = dataTopping;
        this.dataHarga = dataHarga;
        this.dataRating = dataRating;
    }



    @NonNull
    @Override
    public HomeRecViewProductAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull HomeRecViewProductAdapter.ViewHolder holder, int position) {
        View layoutProduct = holder.itemView;

        Drawable itemGambar = dataGambar[selectedCategoryPosition][position];
        String itemNama = dataNama[selectedCategoryPosition][position];
        Double itemHarga = dataHarga[selectedCategoryPosition][position];
        Double itemRating = dataRating[selectedCategoryPosition][position];
        String itemTopping = dataTopping[selectedCategoryPosition][position];

        TextView lblnama = layoutProduct.findViewById(R.id.namaKopi);
        ImageView imgproduct = layoutProduct.findViewById(R.id.gambarKopi);
        TextView lblrating = layoutProduct.findViewById(R.id.rating);
        TextView lblharga = layoutProduct.findViewById(R.id.harga);
        TextView lbltopping = layoutProduct.findViewById(R.id.topping);

        lblnama.setText(itemNama);
        imgproduct.setImageDrawable(itemGambar);
        lblharga.setText(itemHarga.toString());
        lblrating.setText(itemRating.toString());
        lbltopping.setText(itemTopping);

        Integer itemIDGambar = dataIDGambar[selectedCategoryPosition][position];


        layoutProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(layoutProduct.getContext(), CoffeeDetailActivity.class);
                // nama detail coffee
                intent.putExtra("coffeeName", itemNama);
                intent.putExtra("coffeeImageID", itemIDGambar);
                intent.putExtra("coffeeTopping", itemTopping);
                intent.putExtra("coffeeRating", itemRating);
                intent.putExtra("coffeeHarga", itemHarga);

                layoutProduct.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return dataGambar[selectedCategoryPosition].length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
