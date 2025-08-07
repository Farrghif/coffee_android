package com.p1.halamankopi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HomeRecViewSpecialOfferAdapterNew extends RecyclerView.Adapter<HomeRecViewSpecialOfferAdapterNew.ViewHolder> {
    List<SpecialOffer> dataSpecialOffer;

    public HomeRecViewSpecialOfferAdapterNew(List<SpecialOffer> dataSpecialOffer) {
        this.dataSpecialOffer = dataSpecialOffer;
    }

    @NonNull
    @Override
    public HomeRecViewSpecialOfferAdapterNew.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_special_offer, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull HomeRecViewSpecialOfferAdapterNew.ViewHolder holder, int position) {
        View layoutSpecialOffer = holder.itemView;
        // dapetin per data
        SpecialOffer itemSpecialOffer = dataSpecialOffer.get(position);

        ImageView img = layoutSpecialOffer.findViewById(R.id.imageSpes);
        TextView lblTipe = layoutSpecialOffer.findViewById(R.id.Discount);
        TextView lblText = layoutSpecialOffer.findViewById(R.id.txtSpes);

        img.setImageDrawable(itemSpecialOffer.getImgSpecialOffer());
        lblTipe.setText(itemSpecialOffer.getDiscon());
        lblText.setText(itemSpecialOffer.getDescription());
    }

    @Override
    public int getItemCount() {
        return dataSpecialOffer.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
