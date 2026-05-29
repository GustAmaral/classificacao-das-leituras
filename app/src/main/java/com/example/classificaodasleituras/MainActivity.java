package com.example.classificaodasleituras;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Mesmas chaves usadas pelo App A
    private static final String EXTRA_PROXIMIDADE = "proximidade";
    private static final String EXTRA_LUMINOSIDADE = "luminosidade";
    private static final String EXTRA_CLASS_LUZ    = "classLuz";
    private static final String EXTRA_CLASS_PROX   = "classProx";

    private float proximidade;
    private float luminosidade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvProx = findViewById(R.id.tvProximidade);
        TextView tvLuz  = findViewById(R.id.tvLuminosidade);
        Button btnDevolver = findViewById(R.id.btnDevolver);

        // Recebe os valores enviados pelo App A
        Intent intent = getIntent();
        proximidade   = intent.getFloatExtra(EXTRA_PROXIMIDADE, 0f);
        luminosidade  = intent.getFloatExtra(EXTRA_LUMINOSIDADE, 0f);

        tvProx.setText("Proximidade recebida: " + proximidade + " cm");
        tvLuz.setText("Luminosidade recebida: " + luminosidade + " lx");

        btnDevolver.setOnClickListener(v -> devolverClassificacoes());
    }

    private void devolverClassificacoes() {
        // Regra de luz: < 20 lx → "baixa", senão → "alta"
        String classLuz = (luminosidade < 20.0f) ? "baixa" : "alta";

        // Regra de proximidade: > 3 cm → "distante", senão → "proximo"
        String classProx = (proximidade > 3.0f) ? "distante" : "proximo";

        Intent resultIntent = new Intent();
        resultIntent.putExtra(EXTRA_CLASS_LUZ, classLuz);
        resultIntent.putExtra(EXTRA_CLASS_PROX, classProx);

        setResult(Activity.RESULT_OK, resultIntent);
        finish();
    }
}