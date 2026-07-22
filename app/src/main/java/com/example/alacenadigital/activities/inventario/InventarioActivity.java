package com.example.alacenadigital.activities.inventario;

import android.os.Bundle;

import android.content.Intent;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alacenadigital.R;
import com.example.alacenadigital.adapter.ProductoAdapter;
import com.example.alacenadigital.model.Producto;

import com.example.alacenadigital.repository.ProductoRepository;

import java.util.ArrayList;

public class InventarioActivity extends AppCompatActivity {

    private RecyclerView rvProductos;
    private MaterialToolbar toolbarInventario;
    private SearchView searchProductos;
    private FloatingActionButton fabAgregarProducto;
    private ProductoAdapter adapter;
    private ArrayList<Producto> listaProductos;
    private ArrayList<Producto> listaProductosOriginal;
    private ProductoRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventario);
        rvProductos = findViewById(R.id.rvProductos);
        toolbarInventario = findViewById(R.id.toolbarInventario);
        searchProductos = findViewById(R.id.searchProductos);
        fabAgregarProducto = findViewById(R.id.fabAgregarProducto);
        //ProductoRepository repository = new ProductoRepository();
        repository = new ProductoRepository(this);
        repository.cargarDatosIniciales();
        listaProductosOriginal =
                new ArrayList<>(repository.obtenerProductos());

        listaProductos =
                new ArrayList<>(listaProductosOriginal);

        adapter =
                new ProductoAdapter(this, listaProductos);

        rvProductos.setLayoutManager(new GridLayoutManager(this,2));
        rvProductos.setAdapter(adapter);
        configurarBusqueda();
        fabAgregarProducto.setOnClickListener(v -> {
            String[] opciones = {
                    "Agregar manualmente",
                    "Escanear código de barras"
            };
            new MaterialAlertDialogBuilder(this)
                    .setTitle("Agregar producto")
                    .setItems(opciones, (dialog, which) -> {
                        if (which == 0) {
                            Intent intent = new Intent(
                                    InventarioActivity.this,
                                    FormularioProductoActivity.class);
                            startActivity(intent);
                        } else {
                            Intent intent = new Intent(
                                    InventarioActivity.this,
                                    EscanerCodigoActivity.class);
                            startActivity(intent);
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });
    }

    private void cargarProductos() {
        listaProductos.clear();
        listaProductos.addAll(repository.obtenerProductos());
        adapter.notifyDataSetChanged();

    }

    private void configurarBusqueda() {
        searchProductos.setOnQueryTextListener(
                new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        filtrarProductos(query);
                        return true;
                    }
                    @Override
                    public boolean onQueryTextChange(String newText) {
                        filtrarProductos(newText);
                        return true;
                    }
                }
        );
    }

    private void filtrarProductos(String texto){

        ArrayList<Producto> filtrados =
                new ArrayList<>();
        String busqueda =
                texto.toLowerCase().trim();
        if(busqueda.isEmpty()){

            filtrados.addAll(
                    listaProductosOriginal
            );
        }else{
            for(Producto producto :
                    listaProductosOriginal){
                if(
                        producto.getNombre()
                                .toLowerCase()
                                .contains(busqueda)

                                ||

                                producto.getMarca()
                                        .toLowerCase()
                                        .contains(busqueda)

                                ||

                                producto.getCategoria()
                                        .toLowerCase()
                                        .contains(busqueda)

                                ||

                                producto.getCodigoBarras()
                                        .toLowerCase()
                                        .contains(busqueda)

                ){
                    filtrados.add(producto);
                }
            }
        }
        adapter.actualizarLista(filtrados);
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarProductos();
    }

}