package com.p1.halamankopi;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainRec), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String[] arrayTitle = {
                "Rizki",
                "Abbay",
                "Farelz",
        };
        Drawable[] arrayImage = {
                getResources().getDrawable(R.drawable.coffee, getTheme()),
                getResources().getDrawable(R.drawable.coffee2, getTheme()),
                getResources().getDrawable(R.drawable.coffee3, getTheme())
        };
        ImageView circle1 = findViewById(R.id.circle3);
        ImageView circle2 = findViewById(R.id.circle1);
        ImageView circle3 = findViewById(R.id.circle2);


        Button btn = findViewById(R.id.btnstarted);
        RecyclerView rec = findViewById(R.id.mainRec);
        rec.setAdapter(new MainRec(arrayTitle, arrayImage));
        rec.setLayoutManager(new LinearLayoutManager(MainActivity.this, RecyclerView.HORIZONTAL, false));

        SnapHelper snapHelper = new PagerSnapHelper();
        snapHelper.attachToRecyclerView(rec);

        rec.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager manage = (LinearLayoutManager) recyclerView.getLayoutManager();
                int position = manage.findFirstCompletelyVisibleItemPosition();

                if (position == 0) {
                    circle1.setColorFilter(getResources().getColor(R.color.Hijau, getTheme()));
                    circle2.setColorFilter(getResources().getColor(R.color.CoklatAbu, getTheme()));
                    circle3.setColorFilter(getResources().getColor(R.color.CoklatAbu, getTheme()));
                } else if (position == 1) {
                    circle1.setColorFilter(getResources().getColor(R.color.CoklatAbu, getTheme()));
                    circle2.setColorFilter(getResources().getColor(R.color.Hijau, getTheme()));
                    circle3.setColorFilter(getResources().getColor(R.color.CoklatAbu, getTheme()));

                } else if (position == 2) {
                    circle1.setColorFilter(getResources().getColor(R.color.CoklatAbu, getTheme()));
                    circle2.setColorFilter(getResources().getColor(R.color.CoklatAbu, getTheme()));
                    circle3.setColorFilter(getResources().getColor(R.color.Hijau, getTheme()));
                }
            }
        });

        //pindah halaman
        Button btnGet = findViewById(R.id.btnstarted);
        btnGet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent getIntent = new Intent(MainActivity.this, HomeActivity.class);
                startActivity(getIntent);
            }
        });
    }
}