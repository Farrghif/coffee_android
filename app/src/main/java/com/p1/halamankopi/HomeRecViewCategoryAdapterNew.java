package com.p1.halamankopi;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class HomeRecViewCategoryAdapterNew extends RecyclerView.Adapter<HomeRecViewCategoryAdapterNew.ViewHolder> {
    List<Category> categoryList ;
    int selectedPosition = 0;

    String selectedCategory = "Americano";

    public HomeRecViewCategoryAdapterNew(List<Category> categoryList) {
        this.categoryList = categoryList;
    }





    @NonNull
    @Override
    public HomeRecViewCategoryAdapterNew.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull HomeRecViewCategoryAdapterNew.ViewHolder holder, int position) {
        View layoutCategory = holder.itemView;

        Category category = categoryList.get(position);

        //icon
        MaterialButton categoryButton = layoutCategory.findViewById(R.id.recCategory);
        categoryButton.setText(category.getCategoryName());
        categoryButton.setIcon(category.getCategoryIcon());

        if(position == selectedPosition){
            categoryButton.setBackgroundColor(layoutCategory.getResources().getColor(R.color.Hijau, layoutCategory.getContext().getTheme()));
            categoryButton.setTextColor(layoutCategory.getResources().getColor(R.color.white, layoutCategory.getContext().getTheme()));
            categoryButton.setIconTint(ColorStateList.valueOf(layoutCategory.getResources().getColor(R.color.white, layoutCategory.getContext().getTheme())));

        }
        else {
            categoryButton.setBackgroundColor(layoutCategory.getResources().getColor(R.color.white, layoutCategory.getContext().getTheme()));
            categoryButton.setTextColor(layoutCategory.getResources().getColor(R.color.black, layoutCategory.getContext().getTheme()));
            categoryButton.setIconTint(ColorStateList.valueOf(layoutCategory.getResources().getColor(R.color.black, layoutCategory.getContext().getTheme())));
        }
    }

    @Override
    public int getItemCount() {
        return 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
