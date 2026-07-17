package com.example.alacenadigital.activities.listacompras;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EscanearFacturaActivity extends AppCompatActivity {

    public static final String EXTRA_TOTAL = "extra_total_factura";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        IntentIntegrator integrator = new IntentIntegrator(this);
        integrator.setPrompt("Escanea el QR de tu factura");
        integrator.setBeepEnabled(true);
        integrator.setOrientationLocked(true);
        integrator.initiateScan();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (result != null && result.getContents() != null) {
            double total = extraerTotal(result.getContents());
            if (total >= 0) {
                Intent intent = new Intent();
                intent.putExtra(EXTRA_TOTAL, total);
                setResult(RESULT_OK, intent);
            } else {
                Toast.makeText(this,
                        "No se pudo leer el total automáticamente. Intenta con otra factura.",
                        Toast.LENGTH_LONG).show();
                setResult(RESULT_CANCELED);
            }
        } else {
            setResult(RESULT_CANCELED);
        }
        finish();
    }

    /**
     * El contenido del QR de facturas electrónicas suele ser una URL con
     * parámetros. Aquí buscamos parámetros comunes como "valor", "total" o "monto".
     * AJUSTA este método según el formato real de las facturas que van a escanear
     * (SRI Ecuador, DIAN Colombia, etc.) — pégame un ejemplo de QR real y te
     * dejo el parser exacto.
     */
    private double extraerTotal(String contenidoQr) {
        try {
            // Caso 1: el QR contiene directamente un número (ej. "45.90")
            return Double.parseDouble(contenidoQr.trim());
        } catch (NumberFormatException ignored) { }

        Pattern pattern = Pattern.compile("(valor|total|monto)[=:]?([0-9]+\\.?[0-9]*)",
                Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(contenidoQr);
        if (matcher.find()) {
            try {
                return Double.parseDouble(matcher.group(2));
            } catch (NumberFormatException ignored) { }
        }
        return -1;
    }
}