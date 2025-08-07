package com.p1.halamankopi;

import android.content.res.ColorStateList;
import android.icu.text.Transliterator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class HomeRecViewCategoryAdapterNew extends RecyclerView.Adapter<HomeRecViewCategoryAdapterNew.ViewHolder> {
    List<Category> listCategory;
    int selectedPosition = 0;
    String selectedCategory = "Americano";

    public HomeRecViewCategoryAdapterNew(List<Category> listCategory) {
        this.listCategory = listCategory;
    }

    @NonNull
    @Override
    public HomeRecViewCategoryAdapterNew.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull HomeRecViewCategoryAdapterNew.ViewHolder holder, int position) {
        View layoutCategory = holder.itemView;

        Category category = listCategory.get(position);

        // icon
        MaterialButton buttonCategory = layoutCategory.findViewById(R.id.recCategory);
        buttonCategory.setText(category.getCategoryName());
        buttonCategory.setIcon(category.getCategoryIcon());

        if(position == selectedPosition) {
            buttonCategory.setBackgroundColor(layoutCategory.getResources().getColor(R.color.Hijau, layoutCategory.getContext().getTheme()));
            buttonCategory.setTextColor(layoutCategory.getResources().getColor(R.color.white, layoutCategory.getContext().getTheme()));
            buttonCategory.setIconTint(ColorStateList.valueOf(layoutCategory.getResources().getColor(R.color.white, layoutCategory.getContext().getTheme())));
        }
        else {
            buttonCategory.setBackgroundColor(layoutCategory.getResources().getColor(R.color.white, layoutCategory.getContext().getTheme()));
            buttonCategory.setTextColor(layoutCategory.getResources().getColor(R.color.black, layoutCategory.getContext().getTheme()));
            buttonCategory.setIconTint(ColorStateList.valueOf(layoutCategory.getResources().getColor(R.color.black, layoutCategory.getContext().getTheme())));
        }

        buttonCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // dgn animasi
                // sebelum
                notifyItemChanged(selectedPosition);
                selectedPosition = position;
                selectedCategory =category.getCategoryName();
                // sesudah
                notifyItemChanged(selectedPosition);
                // kasih tahu recview product update datanya
                // panggil loadCoffee() di home activity
                HomeActivity homeActivity = (HomeActivity) layoutCategory.getContext();
                homeActivity.loadCoffee();

                // tanpa animasi pindah
//                notifyDataSetChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        //ukuran
        return listCategory.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
