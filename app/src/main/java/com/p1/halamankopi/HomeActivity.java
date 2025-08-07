package com.p1.halamankopi;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    RecyclerView recViewProduct;
    EditText txtSearch;
    RecyclerView getRecCategory;

    List<Coffee> listCoffe = new ArrayList<>();
    List<Category> categoryList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView txtSearch = findViewById(R.id.search);

//        String[] categoryData = {
//                "Americano",
//                "Cappucino",
//                "Expresso",
//                "latte",
//                "Macchiato"
//
//        };
//
//        Drawable[][] gambarProduct = {
//            new Drawable[] {
//                    getResources().getDrawable(R.drawable.american_classic,getTheme()),
//                    getResources().getDrawable(R.drawable.american_dream,getTheme()),
//                    getResources().getDrawable(R.drawable.americano_awakening,getTheme())
//            },
//            new Drawable[] {
//                    getResources().getDrawable(R.drawable.cappuccino_bliss,getTheme()),
//                    getResources().getDrawable(R.drawable.cappuccino_delight,getTheme())
//            },
//                new Drawable[] {
//                        getResources().getDrawable(R.drawable.espresso_royale,getTheme())
//
//                },
//                new Drawable[] {
//                        getResources().getDrawable(R.drawable.cappuccino_carnival,getTheme()),
//                        getResources().getDrawable(R.drawable.cappuccino_dream,getTheme()),
//                        getResources().getDrawable(R.drawable.cappuccino_delight,getTheme())
//                },
//                new Drawable[] {
//                        getResources().getDrawable(R.drawable.espresso_extravaganza,getTheme()),
//                        getResources().getDrawable(R.drawable.espresso_royale,getTheme()),
//                        getResources().getDrawable(R.drawable.espresso_elegance,getTheme()),
//                        getResources().getDrawable(R.drawable.espresso_supreme,getTheme()),
//                        getResources().getDrawable(R.drawable.cappuccino_carnival,getTheme()),
//                        getResources().getDrawable(R.drawable.classic_americano,getTheme())
//                },
//
//        };
//
//        Integer[][] idGambarProduct = {
//                new Integer[] {
//                        R.drawable.american_classic,
//                        R.drawable.american_dream,
//                        R.drawable.americano_awakening
//                },
//                new Integer[] {
//                        R.drawable.cappuccino_bliss,
//                        R.drawable.cappuccino_delight
//                },
//                new Integer[] {
//                        R.drawable.espresso_royale
//
//                },
//                new Integer[] {
//                        R.drawable.cappuccino_carnival,
//                        R.drawable.cappuccino_dream,
//                        R.drawable.cappuccino_delight
//                },
//                new Integer[] {
//                        R.drawable.espresso_extravaganza,
//                        R.drawable.espresso_royale,
//                        R.drawable.espresso_elegance,
//                        R.drawable.espresso_supreme,
//                        R.drawable.cappuccino_carnival,
//                        R.drawable.classic_americano
//                },
//
//        };
//
//        String[][] namaProduct = {
//                new String[] {
//                        "American Classic",
//                        "American Dream",
//                        "American Awakening",
//                },
//                new String[] {
//                        "Cappucino Bliss",
//                        "Cappucino Delight",
//                },
//                new String[] {
//                        "Espresso Royale"
//                },
//                new String[] {
//                        "Cappucino Carnival",
//                        "Cappucino Dream",
//                        "Cappucino Delight"
//                },
//                new String[] {
//                        "Espresso Extravaganza",
//                        "Espresso Royale",
//                        "Espresso Elegance",
//                        "Espresso Supreme",
//                        "Cappucino Carnival",
//                        "Classic Americano"
//                },
//        };
//        Double[][] hargaProduct = {
//                new Double[] {
//                        0.99,
//                        1.49,
//                        1.99
//                },
//                new Double[] {
//                        1.59,
//                        0.89
//                },
//                new Double[] {
//                        10.99
//                },
//                new Double[] {
//                        2.09,
//                        0.99,
//                        0.89
//                },
//                new Double[] {
//                        2.79,
//                        10.99,
//                        1.89,
//                        1.99,
//                        2.09,
//                        2.59
//                },
//        };
//        Double[][] ratingProduct = {
//                new Double[] {
//                        2.8,
//                        4.1,
//                        3.7,
//                },
//                new Double[] {
//                        3.9,
//                        4.8,
//                },
//                new Double[] {
//                        4.9
//                },
//                new Double[] {
//                        3.5,
//                        4.7,
//                        4.8
//                },
//                new Double[] {
//                        3.9,
//                        4.9,
//                        4.1,
//                        4.2,
//                        3.5,
//                        4.1
//                },
//        };
//
//        String[][] toppingProduct = {
//                new String[] {
//                        "Whipped Cream, Chocolate Syrup",
//                        "Vanilla Syrup, Caramel Drizzle",
//                        "Cinnamon Sprinkle, Nutmeg",
//                },
//                new String[] {
//                        "Cinnamon, Extra Foam",
//                        "Chocolate Shavings, Caramel Drizzle"
//                },
//                new String[] {
//                        "None"
//                },
//                new String[] {
//                        "Whipped Cream, Caramel Drizzle",
//                        "Chocolate Shavings, Cinnamon",
//                        "Extra Foam, Caramel Drizzle"
//                },
//                new String[] {
//                        "Chocolate Syrup, Whipped Cream",
//                        "Vanilla Syrup, Cinnamon",
//                        "Almonds, Whipped Cream",
//                        "Caramel Drizzle, Sea Salt",
//                        "Chocolate Shavings, Whipped Cream",
//                        "Nutmeg, Caramel Drizzle"
//                },
//        };
//
//
//        Drawable[] categoryIconData = {
//                getResources().getDrawable(R.drawable.coffee_beans, getTheme()),
//                getResources().getDrawable(R.drawable.ice_coffee, getTheme()),
//                getResources().getDrawable(R.drawable.latte_art, getTheme()),
//                getResources().getDrawable(R.drawable.cup, getTheme()),
//                getResources().getDrawable(R.drawable.coffee_hot_mug_hand_drawn_outline, getTheme()),
//        };
//
//         getRecCategory = findViewById(R.id.recViewCategory);
//         getRecCategory.setAdapter(new HomeRecViewCategoryAdapter(categoryData, categoryIconData));
//         getRecCategory.setLayoutManager(new LinearLayoutManager(HomeActivity.this, LinearLayoutManager.HORIZONTAL, false));
//
//
//         HomeRecViewCategoryAdapter categoryAdapter = (HomeRecViewCategoryAdapter) getRecCategory.getAdapter();
//         int position = categoryAdapter.selectItemPosition;
//
//
//         recViewProduct = findViewById(R.id.recViewProduct);
//         recViewProduct.setAdapter(new HomeRecViewProductAdapter(
//                 gambarProduct,
//                 idGambarProduct,
//                 namaProduct,
//                 toppingProduct,
//                 hargaProduct,
//                 ratingProduct
//         ));
//         recViewProduct.setLayoutManager(new LinearLayoutManager(HomeActivity.this,LinearLayoutManager.HORIZONTAL,false));
//
//         Drawable[] gambarSpecialOffer = {
//                 getResources().getDrawable(R.drawable.latte_art, getTheme()),
//                 getResources().getDrawable(R.drawable.espresso_royale, getTheme())
//         };
//
//         String[] textSpecialOffer = {
//                 "Auto Berdiri",
//                 "Auto Bangkit"
//         };
//
//         String[] tipeSpecialOffer = {
//                 "25%",
//                 "50%"
//         };

//        List<Coffee> listCoffe = new ArrayList<>();
//        listCoffe.add(new Coffee(
//                "American Classic",
//                3.50,
//                "Smooth and Balanced",
//                4.70,
//                getResources().getDrawable(R.drawable.american_classic, getTheme()),
//                "The classic Americano with a smooth taste",
//                "Americano"
//        ));
//        listCoffe.add(new Coffee(
//                "American Dream",
//                3.45,
//                "with Chocolate",
//                4.75,
//                getResources().getDrawable(R.drawable.american_dream, getTheme()),
//                "Wake up to the bold, rich flavor of your morning ambitions",
//                "Americano"
//        ));
//        listCoffe.add(new Coffee(
//                "Americano Awakening",
//                3.60,
//                "Strong and Bold",
//                4.80,
//                getResources().getDrawable(R.drawable.americano_awakening, getTheme()),
//                "A bold Americano to kickstart your day",
//                "Americano"
//        ));
//        listCoffe.add(new Coffee(
//                "Cappuccino Bliss",
//                3.75,
//                "Creamy and Smooth",
//                4.85,
//                getResources().getDrawable(R.drawable.cappuccino_bliss, getTheme()),
//                "A blissful cappuccino experience",
//                "Cappuccino"
//        ));
//        listCoffe.add(new Coffee(
//                "Cappuccino Delight",
//                3.80,
//                "with Vanilla",
//                4.90,
//                getResources().getDrawable(R.drawable.cappuccino_delight, getTheme()),
//                "A delightful cappuccino with a hint of vanilla",
//                "Cappuccino"
//        ));
//        listCoffe.add(new Coffee(
//                "Espresso Royale",
//                3.90,
//                "Rich and Intense",
//                5.00,
//                getResources().getDrawable(R.drawable.espresso_royale, getTheme()),
//                "An intense espresso for the true connoisseur",
//                "Espresso"
//        ));
//        listCoffe.add(new Coffee(
//                "Cappuccino Carnival",
//                3.85,
//                "with Cinnamon",
//                4.95,
//                getResources().getDrawable(R.drawable.cappuccino_carnival, getTheme()),
//                "A carnival of flavors with a touch of cinnamon",
//                "Cappuccino"
//        ));
//        listCoffe.add(new Coffee(
//                "Cappuccino Dream",
//                3.75,
//                "Smooth and Dreamy",
//                4.85,
//                getResources().getDrawable(R.drawable.cappuccino_dream, getTheme()),
//                "A dreamy cappuccino experience",
//                "Cappuccino"
//        ));
//        listCoffe.add(new Coffee(
//                "Cappuccino Delight",
//                3.80,
//                "with Vanilla",
//                4.90,
//                getResources().getDrawable(R.drawable.cappuccino_delight, getTheme()),
//                "A delightful cappuccino with a hint of vanilla",
//                "Cappuccino"
//        ));
//        listCoffe.add(new Coffee(
//                "Espresso Extravaganza",
//                3.95,
//                "Extra Strong",
//                5.10,
//                getResources().getDrawable(R.drawable.espresso_extravaganza, getTheme()),
//                "An extravagant espresso experience",
//                "Espresso"
//        ));
//        listCoffe.add(new Coffee(
//                "Espresso Elegance",
//                3.85,
//                "with Hazelnut",
//                5.00,
//                getResources().getDrawable(R.drawable.espresso_elegance, getTheme()),
//                "An elegant espresso with a hint of hazelnut",
//                "Espresso"
//        ));
//        listCoffe.add(new Coffee(
//                "Espresso Supreme",
//                3.95,
//                "Rich and Bold",
//                5.20,
//                getResources().getDrawable(R.drawable.espresso_supreme, getTheme()),
//                "A supreme espresso experience",
//                "Espresso"
//        ));
//        listCoffe.add(new Coffee(
//                "Classic Americano",
//                3.50,
//                "Smooth and Balanced",
//                4.70,
//                getResources().getDrawable(R.drawable.classic_americano, getTheme()),
//                "A classic Americano with a smooth taste",
//                "Americano"
//        ));
//
//        List<Category> categoryList = new ArrayList<>();
//        categoryList.add(new Category(
//                "Americano",
//                getResources().getDrawable(R.drawable.american_dream,getTheme())
//        ));
//
//        List<SpecialOffer> specialOfferList = new ArrayList<>();
//
//        specialOfferList.add(new SpecialOffer(
//                getResources().getDrawable(R.drawable.americano_awakening, getTheme()),
//                "El phenomeno(disc 90%)",
//                "Auto berdiri"
//
//
//        ));
//
//        specialOfferList.add(new SpecialOffer(
//                getResources().getDrawable(R.drawable.espresso_elegance, getTheme()),
//                "El bicho(disc 80%)",
//                "Auto beludak-blubuk"
//
//
//        ));
//
//
//        RecyclerView recViewSpecialOffer = findViewById(R.id.homeRecViewSpecialOffer);
//        recViewSpecialOffer.setAdapter(new HomRecViewSpecialOfferAdapterNew(specialOfferList));
//        recViewSpecialOffer.setLayoutManager(new LinearLayoutManager(HomeActivity.this, LinearLayoutManager.VERTICAL, false));
//
//

//        RecyclerView recViewSpecialOffer = findViewById(R.id.homeRecViewSpecialOffer);
//        recViewSpecialOffer.setAdapter(new HomeRecViewSpecialOfferAdapter(gambarSpecialOffer, textSpecialOffer, tipeSpecialOffer));
//        recViewSpecialOffer.setLayoutManager(new LinearLayoutManager(HomeActivity.this, LinearLayoutManager.VERTICAL, false));

//        EditText txtSearch = findViewById(R.id.search);
//        txtSearch.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable editable) {
//                HomeRecViewProductAdapter productAdapter = (HomeRecViewProductAdapter) recViewProduct.getAdapter();
//                String searchText = txtSearch.getText().toString();
//                List<Integer[]> kotakIDHijauGambarBaru = new ArrayList<>();
//                List<String[]> kotakHijauNamaBaru = new ArrayList<>();
//                List<String[]> kotakHijauToppingBaru = new ArrayList<>();
//                List<Drawable[]> kotakHijauGambarBaru = new ArrayList<>();
//                List<Double[]> kotakHijauNamaHargaBaru = new ArrayList<>();
//                List<Double[]> kotakHijauNamaRatingBaru = new ArrayList<>();
//
//                for (int h = 0; h < categoryData.length; h = h + 1) {
//                    List<Integer> kotakOrangeIDGambarBaru = new ArrayList<>();
//                    List<String> kotakOrangeNamaBaru = new ArrayList<>();
//                    List<Drawable> kotakOrangeGambarBaru = new ArrayList<>();
//                    List<Double> kotakOrangeNamaHargaBaru = new ArrayList<>();
//                    List<Double> kotakOrangeNamaRatingBaru = new ArrayList<>();
//                    List<String> kotakOrangeToppingBaru = new ArrayList<>();
//
//                    for (int i = 0; i < namaProduct[h].length; i = i + 1) {
//                        if (namaProduct[h][i].toLowerCase().contains(searchText.toLowerCase())) {
//                            //
//                            kotakOrangeIDGambarBaru.add(idGambarProduct[h][i]);
//                            //Masukkan ke kotakOrangeNamaBaru
//                            kotakOrangeNamaBaru.add(namaProduct[h][i]);
//
//                            //Masukkan gambar product ke kotak orange nama yang baru
//                            //...........
//                            kotakOrangeGambarBaru.add(gambarProduct[h][i]);
//                            //Masukkan topping ke kotak orange topping
//                            kotakOrangeToppingBaru.add(toppingProduct[h][i]);
//                            //Masukkan harga ke kotak orange harga
//                            kotakOrangeNamaHargaBaru.add(hargaProduct[h][i]);
//                            //Masukkan rating ke kotak orange rating
//                            kotakOrangeNamaRatingBaru.add(ratingProduct[h][i]);
//
//                            Log.d("Kategory - Nama Product", categoryData[h] + " - " + namaProduct[h][i]);
//                        }
//                    }
//
//                   kotakHijauNamaBaru.add(kotakOrangeNamaBaru.toArray(new String[0]));
//                    kotakIDHijauGambarBaru.add(kotakOrangeIDGambarBaru.toArray(new Integer[0]));
//                        //masukkan kotak orange gambar ke kotak hijua gambar
//                    kotakHijauGambarBaru.add(kotakOrangeGambarBaru.toArray(new Drawable[0]));
//                    kotakHijauToppingBaru.add(kotakOrangeToppingBaru.toArray(new String[0]));
//                    kotakHijauNamaHargaBaru.add(kotakOrangeNamaHargaBaru.toArray(new Double[0]));
//                    kotakHijauNamaRatingBaru.add(kotakOrangeNamaRatingBaru.toArray(new Double[0]));
//                    }
//
//                // ngesett data ke recycle
//                HomeRecViewProductAdapter ProductAdapter = (HomeRecViewProductAdapter) recViewProduct.getAdapter();
//                productAdapter.updateData(
//                        kotakHijauGambarBaru.toArray(new Drawable[0][0]),
//                        kotakIDHijauGambarBaru.toArray(new Integer[0][0]),
//                        kotakHijauNamaBaru.toArray(new String[0][0]),
//                        kotakHijauToppingBaru.toArray(new String[0][0]),
//                        kotakHijauNamaHargaBaru.toArray(new Double[0][0]),
//                        kotakHijauNamaRatingBaru.toArray(new Double[0][0])
//                        );
//
//                productAdapter.notifyDataSetChanged();
        loadCoffee();
        loadSpecialOffer();
        loadCategoty();

        txtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
                loadCoffee();
            }
        });
    }

    public void loadCoffee() {

        listCoffe = new ArrayList<>();
        listCoffe.add(new Coffee(
                "American Classic",
                3.50,
                "Smooth and Balanced",
                4.70,
                getResources().getDrawable(R.drawable.american_classic, getTheme()),
                "The classic Americano with a smooth taste",
                "Americano"
        ));
        listCoffe.add(new Coffee(
                "American Dream",
                3.45,
                "with Chocolate",
                4.75,
                getResources().getDrawable(R.drawable.american_dream, getTheme()),
                "Wake up to the bold, rich flavor of your morning ambitions",
                "Americano"
        ));
        listCoffe.add(new Coffee(
                "Americano Awakening",
                3.60,
                "Strong and Bold",
                4.80,
                getResources().getDrawable(R.drawable.americano_awakening, getTheme()),
                "A bold Americano to kickstart your day",
                "Americano"
        ));
        listCoffe.add(new Coffee(
                "Cappuccino Bliss",
                3.75,
                "Creamy and Smooth",
                4.85,
                getResources().getDrawable(R.drawable.cappuccino_bliss, getTheme()),
                "A blissful cappuccino experience",
                "Cappuccino"
        ));
        listCoffe.add(new Coffee(
                "Cappuccino Delight",
                3.80,
                "with Vanilla",
                4.90,
                getResources().getDrawable(R.drawable.cappuccino_delight, getTheme()),
                "A delightful cappuccino with a hint of vanilla",
                "Cappuccino"
        ));
        listCoffe.add(new Coffee(
                "Espresso Royale",
                3.90,
                "Rich and Intense",
                5.00,
                getResources().getDrawable(R.drawable.espresso_royale, getTheme()),
                "An intense espresso for the true connoisseur",
                "Espresso"
        ));
        listCoffe.add(new Coffee(
                "Cappuccino Carnival",
                3.85,
                "with Cinnamon",
                4.95,
                getResources().getDrawable(R.drawable.cappuccino_carnival, getTheme()),
                "A carnival of flavors with a touch of cinnamon",
                "Cappuccino"
        ));
        listCoffe.add(new Coffee(
                "Cappuccino Dream",
                3.75,
                "Smooth and Dreamy",
                4.85,
                getResources().getDrawable(R.drawable.cappuccino_dream, getTheme()),
                "A dreamy cappuccino experience",
                "Cappuccino"
        ));
        listCoffe.add(new Coffee(
                "Cappuccino Delight",
                3.80,
                "with Vanilla",
                4.90,
                getResources().getDrawable(R.drawable.cappuccino_delight, getTheme()),
                "A delightful cappuccino with a hint of vanilla",
                "Cappuccino"
        ));
        listCoffe.add(new Coffee(
                "Espresso Extravaganza",
                3.95,
                "Extra Strong",
                5.10,
                getResources().getDrawable(R.drawable.espresso_extravaganza, getTheme()),
                "An extravagant espresso experience",
                "Espresso"
        ));
        listCoffe.add(new Coffee(
                "Espresso Elegance",
                3.85,
                "with Hazelnut",
                5.00,
                getResources().getDrawable(R.drawable.espresso_elegance, getTheme()),
                "An elegant espresso with a hint of hazelnut",
                "Espresso"
        ));
        listCoffe.add(new Coffee(
                "Espresso Supreme",
                3.95,
                "Rich and Bold",
                5.20,
                getResources().getDrawable(R.drawable.espresso_supreme, getTheme()),
                "A supreme espresso experience",
                "Espresso"
        ));
        listCoffe.add(new Coffee(
                "Classic Americano",
                3.50,
                "Smooth and Balanced",
                4.70,
                getResources().getDrawable(R.drawable.classic_americano, getTheme()),
                "A classic Americano with a smooth taste",
                "Americano"
        ));

        List<Category> categoryList = new ArrayList<>();
        categoryList.add(new Category(
                "Americano",
                getResources().getDrawable(R.drawable.american_dream, getTheme())
        ));

        List<SpecialOffer> specialOfferList = new ArrayList<>();

        specialOfferList.add(new SpecialOffer(
                getResources().getDrawable(R.drawable.americano_awakening, getTheme()),
                "El phenomeno(disc 90%)",
                "Auto berdiri"


        ));

        specialOfferList.add(new SpecialOffer(
                getResources().getDrawable(R.drawable.espresso_elegance, getTheme()),
                "El bicho(disc 80%)",
                "Auto beludak-blubuk"


        ));


        RecyclerView recViewSpecialOffer = findViewById(R.id.homeRecViewSpecialOffer);
        recViewSpecialOffer.setAdapter(new HomRecViewSpecialOfferAdapterNew(specialOfferList));
        recViewSpecialOffer.setLayoutManager(new LinearLayoutManager(HomeActivity.this, LinearLayoutManager.VERTICAL, false));

    }

    public void loadSpecialOffer() {


        List<SpecialOffer> specialOfferList = new ArrayList<>();

        specialOfferList.add(new SpecialOffer(
                getResources().getDrawable(R.drawable.americano_awakening, getTheme()),
                "El phenomeno(disc 90%)",
                "Auto berdiri"


        ));

        specialOfferList.add(new SpecialOffer(
                getResources().getDrawable(R.drawable.espresso_elegance, getTheme()),
                "El bicho(disc 80%)",
                "Auto beludak-blubuk"


        ));


        RecyclerView recViewSpecialOffer = findViewById(R.id.homeRecViewSpecialOffer);
        recViewSpecialOffer.setAdapter(new HomRecViewSpecialOfferAdapterNew(specialOfferList));
        recViewSpecialOffer.setLayoutManager(new LinearLayoutManager(HomeActivity.this, LinearLayoutManager.VERTICAL, false));

    }

public void loadCategoty(){
    List<Category> categoryList = new ArrayList<>();
    categoryList.add(new Category(
            "Americano",
            getResources().getDrawable(R.drawable.american_dream, getTheme())
    ));

    RecyclerView recViewSpecialOffer = findViewById(R.id.homeRecViewSpecialOffer);
    recViewSpecialOffer.setLayoutManager(new LinearLayoutManager(HomeActivity.this, LinearLayoutManager.VERTICAL, false));

}

}






