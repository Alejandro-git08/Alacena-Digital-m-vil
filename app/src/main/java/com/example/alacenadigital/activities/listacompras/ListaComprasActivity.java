package com.example.alacenadigital.activities.listacompras;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alacenadigital.R;
import com.example.alacenadigital.model.ListaCompra;


public class ListaComprasActivity extends AppCompatActivity {

    public static final String EXTRA_LISTA_ID = "extra_lista_id";
    public static final String EXTRA_LISTA_NOMBRE = "extra_lista_nombre";

    private ListaComprasViewModel viewModel;
    private ListaComprasAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_compras);

        RecyclerView rv = findViewById(R.id.rvListas);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ListaComprasAdapter(lista -> {
            Intent intent = new Intent(ListaComprasActivity.this, DetalleListaActivity.class);
            intent.putExtra(EXTRA_LISTA_ID, lista.getId());
            intent.putExtra(EXTRA_LISTA_NOMBRE, lista.getNombre());
            startActivity(intent);
        });
        rv.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(ListaComprasViewModel.class);
        viewModel.getListas().observe(this, listas -> adapter.setListas(listas));

        findViewById(R.id.fabAgregarLista).setOnClickListener(v -> mostrarDialogoNuevaLista());
        findViewById(R.id.btnAtras).setOnClickListener(v -> finish());
    }

    private void mostrarDialogoNuevaLista() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_nueva_lista, null);
        EditText etNombre = dialogView.findViewById(R.id.etNombreLista);

        new AlertDialog.Builder(this)
                .setView(dialogView)
                .setPositiveButton("Aceptar", (dialog, which) -> {
                    String nombre = etNombre.getText().toString().trim();
                    if (nombre.isEmpty()) {
                        Toast.makeText(this, "Escribe un nombre para la lista", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    viewModel.crearLista(nombre);
                })
                .setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss())
                .show();
    }
}