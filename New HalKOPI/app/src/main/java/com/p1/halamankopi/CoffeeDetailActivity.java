package com.p1.halamankopi;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.icu.number.NumberFormatter;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;
import java.util.List;

public class CoffeeDetailActivity extends AppCompatActivity {

    int position = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_coffee_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        ImageView imgButton = findViewById(R.id.imgBack);
        imgButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // cara pertama untuk back ke home
                Intent intentBack = new Intent(CoffeeDetailActivity.this, HomeActivity.class);
                startActivity(intentBack);
            }
            // cara kedua untuk back ke home
            //coffeeDetailActivity.super.onBackPressed();

        });




         //nama
        TextView lblNama = findViewById(R.id.coffeeDetailNama);
        lblNama.setText(Coffee.selectedCoffee.getName());

        ImageView imgProduct = findViewById(R.id.coffeeDetailImg);
        imgProduct.setImageDrawable(Coffee.selectedCoffee.getImage());

        TextView lblTopping = findViewById(R.id.detailTopping);
        lblTopping.setText(Coffee.selectedCoffee.getTopping());

        TextView lblRating = findViewById(R.id.detailRating);
        lblRating.setText(Coffee.selectedCoffee.getRating().toString());

        TextView lblHarga = findViewById(R.id.hargaDetailProduct);
        lblHarga.setText(Coffee.selectedCoffee.getPrice().toString());

        TextView lblDescription = findViewById(R.id.descriptionDetail);
        lblDescription.setText(Coffee.selectedCoffee.getDescription());


        NumberFormat formatter = NumberFormat.getInstance();
        formatter.setMaximumFractionDigits(2);

        Button btnSmall = findViewById(R.id.btnSmall);
        Button btnMedium = findViewById(R.id.btnMedium);
        Button btnLarge = findViewById(R.id.btnLarge);
        btnSmall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                position = 0;

                btnSmall.setBackgroundColor(getResources().getColor(R.color.Hijau, btnSmall.getContext().getTheme()));
                btnSmall.setTextColor(getResources().getColor(R.color.white, btnSmall.getContext().getTheme()));

                btnMedium.setBackgroundColor(getResources().getColor(R.color.white, btnSmall.getContext().getTheme()));
                btnMedium.setTextColor(getResources().getColor(R.color.black, btnSmall.getContext().getTheme()));

                btnLarge.setBackgroundColor(getResources().getColor(R.color.white, btnSmall.getContext().getTheme()));
                btnLarge.setTextColor(getResources().getColor(R.color.black, btnSmall.getContext().getTheme()));

                lblHarga.setText(formatter.format(Coffee.selectedCoffee.price * 1));

            }
        });


        btnMedium.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                position = 1;

                btnSmall.setBackgroundColor(getResources().getColor(R.color.white, btnSmall.getContext().getTheme()));
                btnSmall.setTextColor(getResources().getColor(R.color.black, btnSmall.getContext().getTheme()));

                btnMedium.setBackgroundColor(getResources().getColor(R.color.Hijau, btnSmall.getContext().getTheme()));
                btnMedium.setTextColor(getResources().getColor(R.color.white, btnSmall.getContext().getTheme()));

                btnLarge.setBackgroundColor(getResources().getColor(R.color.white, btnSmall.getContext().getTheme()));
                btnLarge.setTextColor(getResources().getColor(R.color.black, btnSmall.getContext().getTheme()));

                lblHarga.setText(formatter.format(Coffee.selectedCoffee.price * 1.5));

            }
        });

        btnLarge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                position = 2;

                btnSmall.setBackgroundColor(getResources().getColor(R.color.white, btnSmall.getContext().getTheme()));
                btnSmall.setTextColor(getResources().getColor(R.color.black, btnSmall.getContext().getTheme()));

                btnMedium.setBackgroundColor(getResources().getColor(R.color.white, btnSmall.getContext().getTheme()));
                btnMedium.setTextColor(getResources().getColor(R.color.black, btnSmall.getContext().getTheme()));

                btnLarge.setBackgroundColor(getResources().getColor(R.color.Hijau, btnSmall.getContext().getTheme()));
                btnLarge.setTextColor(getResources().getColor(R.color.white, btnSmall.getContext().getTheme()));

                lblHarga.setText(formatter.format(Coffee.selectedCoffee.price * 2));

            }
        });

        CardView btnAddToCart = findViewById(R.id.addToCart);
        btnAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (position == 0) {
                    Toast.makeText(CoffeeDetailActivity.this, "Small", Toast.LENGTH_SHORT).show();
                    CartItem.myCart.add(new CartItem(Coffee.selectedCoffee, 1, "Small"));
                } else if (position == 1) {
                    Toast.makeText(CoffeeDetailActivity.this, "Medium", Toast.LENGTH_SHORT).show();
                    CartItem.myCart.add(new CartItem(Coffee.selectedCoffee, 1, "Medium"));
                } else if (position == 2) {
                    Toast.makeText(CoffeeDetailActivity.this, "Large", Toast.LENGTH_SHORT).show();
                    CartItem.myCart.add(new CartItem(Coffee.selectedCoffee, 1, "Large"));
                }
                Intent intentCart = new Intent(CoffeeDetailActivity.this, CartActivity.class);
                startActivity(intentCart);
            }
        });



    }
}