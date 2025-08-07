package com.p1.halamankopi;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MainRec extends RecyclerView.Adapter<MainRec.ViewHolder>{
    public MainRec(String[] arrayTitle, Drawable[] arrayImage) {
        this.arrayTitleAdapter = arrayTitle;
        this.arrayImageAdapter = arrayImage;

    }

    private String[] arrayTitleAdapter;
    private Drawable[] arrayImageAdapter;

    @NonNull
    @Override
    public MainRec.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_kopi2, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull MainRec.ViewHolder holder, int position) {
        View layoutKopi = holder.itemView;

        TextView labelTitle = layoutKopi.findViewById(R.id.txt1);
        labelTitle.setText(arrayTitleAdapter[position]);

        ImageView imageCoffee = layoutKopi.findViewById(R.id.imageView);
        imageCoffee.setImageDrawable(arrayImageAdapter[position]);
    }

    @Override
    public int getItemCount() {
        return 3;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
