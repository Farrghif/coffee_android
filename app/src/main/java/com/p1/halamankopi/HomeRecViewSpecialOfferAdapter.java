package com.p1.halamankopi;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.w3c.dom.Text;

import java.util.List;

public class HomeRecViewSpecialOfferAdapter extends RecyclerView.Adapter<HomeRecViewSpecialOfferAdapter.ViewHolder> {
    Drawable[] dataGambar;
    String[] dataText;
    String[] dataTipe;

    public HomeRecViewSpecialOfferAdapter(Drawable[] dataGambar, String[] dataText, String[] dataTipe) {
        this.dataGambar = dataGambar;
        this.dataText = dataText;
        this.dataTipe = dataTipe;
    }




    @NonNull
    @Override
    public HomeRecViewSpecialOfferAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_special_offer, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull HomeRecViewSpecialOfferAdapter.ViewHolder holder, int position) {
        View layoutSpecialOffer = holder.itemView;

        ImageView imgSpecialOffer = layoutSpecialOffer.findViewById(R.id.imageSpes);
        TextView btnDis = layoutSpecialOffer.findViewById(R.id.discount);
        TextView textSpecial = layoutSpecialOffer.findViewById(R.id.txtSpes);

        // masukin data ke komponen
        imgSpecialOffer.setImageDrawable(dataGambar[position]);
        btnDis.setText(dataTipe[position]);
        textSpecial.setText(dataText[position]);

    }

    @Override
    public int getItemCount() {
        return dataGambar.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
