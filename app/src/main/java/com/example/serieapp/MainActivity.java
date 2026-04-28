package com.example.serieapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText etNumero;
    private Button btnGenerar;
    private TextView tvSerie;
    private TextView tvSuma;

    private final DecimalFormat formatoDecimal = new DecimalFormat("#.##");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumero = findViewById(R.id.etNumero);
        btnGenerar = findViewById(R.id.btnGenerar);
        tvSerie = findViewById(R.id.tvSerie);
        tvSuma = findViewById(R.id.tvSuma);

        btnGenerar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                generarSerie();
            }
        });
    }

    private void generarSerie() {
        String valorIngresado = etNumero.getText().toString().trim();

        if (valorIngresado.isEmpty()) {
            etNumero.setError("Debe ingresar un valor para n");
            etNumero.requestFocus();
            tvSerie.setText("La serie aparecerá aquí.");
            tvSuma.setText("Sumatoria: 0");
            return;
        }

        int n;

        try {
            n = Integer.parseInt(valorIngresado);
        } catch (NumberFormatException e) {
            etNumero.setError("Debe ingresar un número válido");
            etNumero.requestFocus();
            tvSerie.setText("La serie aparecerá aquí.");
            tvSuma.setText("Sumatoria: 0");
            return;
        }

        if (n <= 0) {
            etNumero.setError("El valor de n debe ser mayor a 0");
            etNumero.requestFocus();
            tvSerie.setText("La serie aparecerá aquí.");
            tvSuma.setText("Sumatoria: 0");
            return;
        }

        StringBuilder serie = new StringBuilder();
        double suma = 0;

        for (int i = 1; i <= n; i++) {
            double termino = calcularTermino(i);
            suma += termino;

            serie.append(formatoDecimal.format(termino));

            if (i < n) {
                serie.append(", ");
            }
        }

        tvSerie.setText("Serie:\n" + serie.toString());
        tvSuma.setText("Sumatoria: " + formatoDecimal.format(suma));
    }

    private double calcularTermino(int posicion) {
        double valor = (Math.pow(posicion, 2) + 1) / 2.0;

        if (posicion % 2 == 0) {
            valor = valor * -1;
        }

        return valor;
    }
}