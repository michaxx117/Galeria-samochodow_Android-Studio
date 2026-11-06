package com.example.przykladowyprojekt;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    Random random = new Random();
    protected static ArrayList<Integer> imageViewsArray;
    private Button buttonDalej, buttonWstecz, buttonLosuj;
    private int ktorezdjecie = 0;
    private TextView textView;

    private ImageView imageView;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
            //pusty, wyglad, przyciski, dalej dziala
        });
        textView = findViewById(R.id.textView);
        imageView = findViewById(R.id.imageViewauto1);
        buttonDalej = findViewById(R.id.buttondalej);
        buttonWstecz = findViewById(R.id.buttonwstecz);
        buttonLosuj = findViewById(R.id.buttonlosuj);
        listaaut();
        pokazZdjecie(ktorezdjecie);
        buttonDalej.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        ktorezdjecie++;
                        if (ktorezdjecie>3){
                            textView.setText("Jestes na ostatnim zdjeciu");
                        }
                        else {
                            pokazZdjecie(ktorezdjecie);
                        }

                    }
                }
        );
        buttonWstecz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        ktorezdjecie--;
                        if (ktorezdjecie<0){
                            textView.setText("Jestes na pierwszym zdjeciu");
                        }
                        else {
                            pokazZdjecie(ktorezdjecie);
                        }
                    }
                }
        );
        buttonLosuj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        ktorezdjecie = random.nextInt(imageViewsArray.size());
                        pokazZdjecie(ktorezdjecie);
                    }
                }
        );



    }
    private void pokazZdjecie (int ktore){
        imageView.setImageResource(imageViewsArray.get(ktore));
    }
    private void listaaut(){
        imageViewsArray = new ArrayList<>();
        imageViewsArray.add(R.drawable.auto1);
        imageViewsArray.add(R.drawable.auto2);
        imageViewsArray.add(R.drawable.auto3);
        imageViewsArray.add(R.drawable.auto4);
    }
}