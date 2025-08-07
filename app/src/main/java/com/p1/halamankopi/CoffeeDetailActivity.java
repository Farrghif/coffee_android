package com.p1.halamankopi;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CoffeeDetailActivity extends AppCompatActivity {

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
        CardView btnBack = findViewById(R.id.coffeDetailBTNback);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //csrs pertama untuk back ke home
                Intent intentBack = new Intent(CoffeeDetailActivity.this,HomeActivity.class);
                startActivity(intentBack);
                //cara kedua untuk bcak home
                // CoffeeDetailActivity.super.onBackPressed();
            }
        });

        TextView lblNama = findViewById(R.id.coffeeDetailLabelNama);
        ImageView imgProduct = findViewById(R.id.coffeedetailimg);
        


        Integer idGambar = getIntent().getIntExtra("coffeeImgID", 0);
        lblNama.setText(getIntent().getStringExtra("coffeeName"));
        Drawable gambar = getResources().getDrawable(idGambar,getTheme());


        imgProduct.setImageDrawable(gambar);


    }

}