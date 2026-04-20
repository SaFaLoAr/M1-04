package com.example.calculadora;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvResultado;
    private String operador = "";
    private double primerNumero = 0;
    private boolean nuevoNumero = true;
    private static final String TAG_LIFECYCLE = "LifecycleCheck";
    private static final String TAG_CALC = "CalculadoraLog";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG_LIFECYCLE, "onCreate - La actividad se esta creando");

        tvResultado = findViewById(R.id.tvResultado);

        asignarBoton(R.id.btn0, "0");
        asignarBoton(R.id.btn1, "1");
        asignarBoton(R.id.btn2, "2");
        asignarBoton(R.id.btn3, "3");
        asignarBoton(R.id.btn4, "4");
        asignarBoton(R.id.btn5, "5");
        asignarBoton(R.id.btn6, "6");
        asignarBoton(R.id.btn7, "7");
        asignarBoton(R.id.btn8, "8");
        asignarBoton(R.id.btn9, "9");
        asignarBoton(R.id.btnPunto, ".");

        findViewById(R.id.btnSuma).setOnClickListener(v -> aplicarOperacion("+"));
        findViewById(R.id.btnResta).setOnClickListener(v -> aplicarOperacion("-"));
        findViewById(R.id.btnMultiplicacion).setOnClickListener(v -> aplicarOperacion("*"));
        findViewById(R.id.btnDivision).setOnClickListener(v -> aplicarOperacion("/"));
        findViewById(R.id.btnPorcentaje).setOnClickListener(v -> aplicarOperacion("%"));

        findViewById(R.id.btnIgual).setOnClickListener(v -> calcularResultado());

        findViewById(R.id.btnLimpiar).setOnClickListener(v -> {
            primerNumero = 0;
            operador = "";
            nuevoNumero = true;
            tvResultado.setText("0");
            Log.d(TAG_CALC, "Limpiado");
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG_LIFECYCLE, "onStart - La actividad es visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG_LIFECYCLE, "onResume - La actividad esta en primer plano interactiva");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG_LIFECYCLE, "onPause - La actividad pierde el foco");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG_LIFECYCLE, "onStop - La actividad ya no es visible");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG_LIFECYCLE, "onRestart - La actividad se esta reiniciando");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG_LIFECYCLE, "onDestroy - La actividad sera destruida");
    }

    private void asignarBoton(int id, String valor) {
        Button boton = findViewById(id);
        boton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (nuevoNumero) {
                    tvResultado.setText(valor);
                    nuevoNumero = false;
                } else {
                    String actual = tvResultado.getText().toString();
                    if (valor.equals(".") && actual.contains(".")) return;
                    tvResultado.setText(actual + valor);
                }
            }
        });
    }

    private void aplicarOperacion(String op) {
        if (!nuevoNumero) calcularResultado();
        try {
            primerNumero = Double.parseDouble(tvResultado.getText().toString());
        } catch (NumberFormatException e) {
            primerNumero = 0;
        }
        operador = op;
        nuevoNumero = true;
        Log.d(TAG_CALC, "Operador: " + op + " | Num1: " + primerNumero);
    }

    private void calcularResultado() {
        if (operador.isEmpty()) return;

        double segundoNumero = 0;
        try {
            segundoNumero = Double.parseDouble(tvResultado.getText().toString());
        } catch (NumberFormatException e) {
            segundoNumero = 0;
        }

        double resultado = 0;
        boolean error = false;

        switch (operador) {
            case "+":
                resultado = primerNumero + segundoNumero;
                break;
            case "-":
                resultado = primerNumero - segundoNumero;
                break;
            case "*":
                resultado = primerNumero * segundoNumero;
                break;
            case "/":
                if (segundoNumero == 0) {
                    error = true;
                    tvResultado.setText("Error: NaN");
                    Log.e(TAG_CALC, "Division por cero");
                } else {
                    resultado = primerNumero / segundoNumero;
                }
                break;
            case "%":
                resultado = (primerNumero * segundoNumero) / 100;
                break;
        }

        if (!error) {
            if (Double.isNaN(resultado) || Double.isInfinite(resultado)) {
                tvResultado.setText("Error");
                Log.e(TAG_CALC, "NaN o Infinity");
            } else {
                if (resultado == (long) resultado) {
                    tvResultado.setText(String.valueOf((long) resultado));
                } else {
                    tvResultado.setText(String.valueOf(resultado));
                }
                Log.d(TAG_CALC, primerNumero + " " + operador + " " + segundoNumero + " = " + resultado);
            }
        }

        operador = "";
        nuevoNumero = true;
        primerNumero = 0;
    }
}