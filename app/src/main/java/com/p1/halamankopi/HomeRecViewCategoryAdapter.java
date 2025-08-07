package com.p1.halamankopi;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.icu.text.Transliterator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

public class HomeRecViewCategoryAdapter  extends RecyclerView.Adapter<HomeRecViewCategoryAdapter.ViewHolder> {
    String[] arrayCategory;
    Drawable[] arrayCategoryIcon;

    int selectItemPosition = 0;

    public HomeRecViewCategoryAdapter(String[] categoryData, Drawable[] categoryIconData) {
        //mindahin data dari home ke adapter
        arrayCategory = categoryData;
        arrayCategoryIcon = categoryIconData;
    }

    public HomeRecViewCategoryAdapter(Drawable[] drawables, String[] strings, String[] strings1, Double[] Doubles, Double[] Doubles1) {
    }

    @NonNull
    @Override
    public HomeRecViewCategoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false));

    }

    @Override
    public void onBindViewHolder(@NonNull HomeRecViewCategoryAdapter.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        View hasilLayoutCategory = holder.itemView;
        MaterialButton btnCategory = hasilLayoutCategory.findViewById(R.id.recCategory);

        //sesuai posisi
        String textData = arrayCategory[position];
        Drawable textIcon = arrayCategoryIcon[position];

        //set teks dan ikon
        btnCategory.setText(textData);
        btnCategory.setIcon(textIcon);

        //select dan hapus warna
        if (position == selectItemPosition) {
            //ganti button jadi warna hijau
            //ganti teks jadi warna hitam
            btnCategory.setBackgroundColor(hasilLayoutCategory.getResources().getColor(R.color.Hijau, hasilLayoutCategory.getContext().getTheme()));
            btnCategory.setTextColor(hasilLayoutCategory.getResources().getColor(R.color.white, hasilLayoutCategory.getContext().getTheme()));
            btnCategory.setIconTint(ColorStateList.valueOf(hasilLayoutCategory.getResources().getColor(R.color.white, hasilLayoutCategory.getContext().getTheme())));
        }
        else {
            //ganti button jadi warna putih
            btnCategory.setBackgroundColor(hasilLayoutCategory.getResources().getColor(R.color.white, hasilLayoutCategory.getContext().getTheme()));
            //ganti teks jadi warna hitam
            btnCategory.setTextColor(hasilLayoutCategory.getResources().getColor(R.color.black, hasilLayoutCategory.getContext().getTheme()));
            btnCategory.setIconTint(ColorStateList.valueOf(hasilLayoutCategory.getResources().getColor(R.color.black, hasilLayoutCategory.getContext().getTheme())));
        }
        //pada saat button di klik =>
        btnCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                notifyItemChanged(selectItemPosition);
                selectItemPosition = position;
                notifyItemChanged(selectItemPosition);

                HomeActivity homeActivity = (HomeActivity) hasilLayoutCategory.getContext();
                HomeRecViewProductAdapter productAdapter = (HomeRecViewProductAdapter) homeActivity.recViewProduct.getAdapter();
                productAdapter.selectedCategoryPosition = position;
                productAdapter.notifyDataSetChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        //dinamis
        return arrayCategory.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
