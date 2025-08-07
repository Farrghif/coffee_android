package com.p1.halamankopi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;

public class CartActivity extends AppCompatActivity {

    RecyclerView recView;
    TextView lblTotal;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recView = findViewById(R.id.cartRecView);
        ImageView imgBack = findViewById(R.id.imgBtnCartBack);
        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // cara pertama untuk back ke home
                Intent intentBack = new Intent(CartActivity.this, HomeActivity.class);
                startActivity(intentBack);
            }
            // cara kedua untuk back ke home
            //coffeeDetailActivity.super.onBackPressed();

        });





        recView = findViewById(R.id.cartRecView);
        recView.setAdapter(new CartRecViewAdapter(CartItem.myCart));
        recView.setLayoutManager(new LinearLayoutManager(CartActivity.this, LinearLayoutManager.VERTICAL, false));

        lblTotal = findViewById(R.id.cartLblTotal);
        LoadGrandTotal();
    }
    public void LoadGrandTotal(){
        Double grandTotal = 0.0;

        // pakai looping for biasa
        for (int posiTion = 0; posiTion < CartItem.myCart.size(); posiTion++ ) {
            // posisi kode disini samaa dengan di adapter
            CartItem barangYangDiKeranjang = CartItem.myCart.get(posiTion);

            double priceperCoffee = barangYangDiKeranjang.getCoffee().getPrice();
            if (barangYangDiKeranjang.getSize().equals("Small")) {
                priceperCoffee = priceperCoffee;
            } else if (barangYangDiKeranjang.getSize().equals("Medium")) {
//            pricePerCoffee *= 1.5;
                priceperCoffee = priceperCoffee + (priceperCoffee * 50/100);
            } else if (barangYangDiKeranjang.getSize().equals("Large")) {
                priceperCoffee = priceperCoffee * 2;
            }
            Double subTotalPrice = priceperCoffee * barangYangDiKeranjang.getQuantity();
            grandTotal += subTotalPrice;
        }
        NumberFormat formatter = NumberFormat.getNumberInstance();
        formatter.setMinimumFractionDigits(2);
        formatter.setMaximumFractionDigits(2);

        lblTotal.setText("$ " + formatter.format(grandTotal));
    }
}