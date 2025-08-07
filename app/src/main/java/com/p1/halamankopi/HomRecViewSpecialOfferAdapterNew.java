package com.p1.halamankopi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HomRecViewSpecialOfferAdapterNew extends RecyclerView.Adapter<HomRecViewSpecialOfferAdapterNew.ViewHolder> {

    List<SpecialOffer> dataSpecialOffer;

    public HomRecViewSpecialOfferAdapterNew(List<SpecialOffer> dataSpecialOffer) {
        this.dataSpecialOffer = dataSpecialOffer;
    }

    @NonNull
    @Override
    public HomRecViewSpecialOfferAdapterNew.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_special_offer,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull HomRecViewSpecialOfferAdapterNew.ViewHolder holder, int position) {
        View layoutSpecialOffer = holder.itemView;
        SpecialOffer itemSpecialOffer = dataSpecialOffer.get(position);


        ImageView img = layoutSpecialOffer.findViewById(R.id.imageSpes);
        TextView lblTipe = layoutSpecialOffer.findViewById(R.id.discount);
        TextView lblText = layoutSpecialOffer.findViewById(R.id.txtSpes);

        img.setImageDrawable(itemSpecialOffer.getImage());
        lblTipe.setText(itemSpecialOffer.getType());
        lblText.setText(itemSpecialOffer.getText());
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
