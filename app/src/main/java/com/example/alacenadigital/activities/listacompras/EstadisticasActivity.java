package com.example.alacenadigital.activities.listacompras;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.example.alacenadigital.R;
import com.example.alacenadigital.model.CompraFactura;
import com.example.alacenadigital.repository.ListaCompraRepository;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class EstadisticasActivity extends AppCompatActivity {

    private ListaCompraRepository repository;
    private BarChart barChart;
    private Spinner spinnerAnio, spinnerMes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estadisticas);

        repository = new ListaCompraRepository(getApplication());
        barChart = findViewById(R.id.barChart);
        spinnerAnio = findViewById(R.id.spinnerAnio);
        spinnerMes = findViewById(R.id.spinnerMes);

        int anioActual = Calendar.getInstance().get(Calendar.YEAR);
        List<String> anios = new ArrayList<>();
        for (int i = anioActual - 3; i <= anioActual; i++) anios.add(String.valueOf(i));

        ArrayAdapter<String> adapterAnio = new ArrayAdapter<>(this, R.layout.spinner_item_texto_negro, anios);
        adapterAnio.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAnio.setAdapter(adapterAnio);
        spinnerAnio.setSelection(anios.size() - 1);

        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};

        ArrayAdapter<String> adapterMes = new ArrayAdapter<>(this, R.layout.spinner_item_texto_negro, meses);
        adapterMes.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMes.setAdapter(adapterMes);
        spinnerMes.setSelection(Calendar.getInstance().get(Calendar.MONTH));

        findViewById(R.id.btnAtras).setOnClickListener(v -> finish());
        findViewById(R.id.btnFiltrar).setOnClickListener(v -> filtrarYMostrar());

        filtrarYMostrar(); // mes y año actual
    }

    private void filtrarYMostrar() {
        int anio = Integer.parseInt((String) spinnerAnio.getSelectedItem());
        int mes = spinnerMes.getSelectedItemPosition(); // 0 = Enero

        Calendar inicio = Calendar.getInstance();
        inicio.set(anio, mes, 1, 0, 0, 0);
        Calendar fin = (Calendar) inicio.clone();
        fin.add(Calendar.MONTH, 1);

        new Thread(() -> {
            List<CompraFactura> compras = repository.obtenerComprasEntreFechas(
                    inicio.getTimeInMillis(), fin.getTimeInMillis());

            double[] totalesPorSemana = new double[5];
            for (CompraFactura c : compras) {
                Calendar cal = Calendar.getInstance();
                cal.setTimeInMillis(c.getFecha());
                int semana = cal.get(Calendar.WEEK_OF_MONTH) - 1;
                if (semana >= 0 && semana < 5) {
                    totalesPorSemana[semana] += c.getTotal();
                }
            }

            runOnUiThread(() -> mostrarGrafica(totalesPorSemana));
        }).start();
    }

    private void mostrarGrafica(double[] totalesPorSemana) {
        List<BarEntry> entries = new ArrayList<>();
        for (int i = 0; i < totalesPorSemana.length; i++) {
            entries.add(new BarEntry(i + 1, (float) totalesPorSemana[i]));
        }
        BarDataSet dataSet = new BarDataSet(entries, "Gasto semanal ($)");
        BarData barData = new BarData(dataSet);
        barChart.setData(barData);
        barChart.setFitBars(true);
        barChart.getDescription().setEnabled(false);
        barChart.invalidate();
    }
}