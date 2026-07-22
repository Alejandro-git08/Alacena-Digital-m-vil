package com.example.alacenadigital.activities.listacompras;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alacenadigital.R;
import com.example.alacenadigital.model.ProductoListaCompra;

import java.util.ArrayList;
import java.util.List;

public class DetalleListaActivity extends AppCompatActivity {
    public static final int REQUEST_SELECCIONAR_INVENTARIO = 100;
    public static final int REQUEST_PRODUCTO_NUEVO = 101;
    public static final int REQUEST_ESCANEAR_QR = 102;
    public static final String EXTRA_MODO_SELECCION = "extra_modo_seleccion";

    private int listaId;
    private ProductoListaAdapter adapter;
    private DetalleListaViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_lista);

        listaId = getIntent().getIntExtra(ListaComprasActivity.EXTRA_LISTA_ID, -1);
        String nombreLista = getIntent().getStringExtra(ListaComprasActivity.EXTRA_LISTA_NOMBRE);

        ((TextView) findViewById(R.id.tvTituloLista)).setText(nombreLista);

        RecyclerView rv = findViewById(R.id.rvProductos);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductoListaAdapter(
                producto -> {
                    producto.setComprado(!producto.isComprado());
                    viewModel.actualizarProducto(producto);
                },
                producto -> viewModel.eliminarProducto(producto)
        );
        rv.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(DetalleListaViewModel.class);
        viewModel.getProductos(listaId).observe(this, productos -> adapter.setProductos(productos));

        findViewById(R.id.btnAtras).setOnClickListener(v -> finish());
        findViewById(R.id.fabAgregarProducto).setOnClickListener(v -> mostrarDialogoAgregar());
        findViewById(R.id.btnGuardar).setOnClickListener(v -> {
            Toast.makeText(this, "Lista guardada", Toast.LENGTH_SHORT).show();
            finish();
        });
        findViewById(R.id.btnCancelar).setOnClickListener(v -> finish());

        findViewById(R.id.btnEscanearQr).setOnClickListener(v -> {
            Intent intent = new Intent(this, EscanearFacturaActivity.class);
            startActivityForResult(intent, REQUEST_ESCANEAR_QR);
        });

        findViewById(R.id.btnVerTotal).setOnClickListener(v -> mostrarTotal());

        findViewById(R.id.btnVerEstadisticas).setOnClickListener(v ->
                startActivity(new Intent(this, EstadisticasActivity.class)));
    }

    private void mostrarDialogoAgregar() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_agregar_producto_simple, null);
        EditText etNombre = dialogView.findViewById(R.id.etNombreProducto);
        EditText etPrecio = dialogView.findViewById(R.id.etPrecioProducto);

        new AlertDialog.Builder(this)
                .setTitle("Agregar producto")
                .setView(dialogView)
                .setPositiveButton("Agregar", (dialog, which) -> {
                    String nombre = etNombre.getText().toString().trim();
                    String precioTexto = etPrecio.getText().toString().trim();

                    if (nombre.isEmpty()) {
                        Toast.makeText(this, "Escribe el nombre del producto", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    double precio;
                    try {
                        precio = precioTexto.isEmpty() ? 0 : Double.parseDouble(precioTexto);
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Escribe un precio válido", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    ProductoListaCompra nuevo = new ProductoListaCompra(
                            listaId, null, nombre, 1, "unidad", precio, false);
                    List<ProductoListaCompra> lista = new ArrayList<>();
                    lista.add(nuevo);
                    viewModel.agregarProductos(lista);
                })
                .setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void abrirSeleccionDeInventario() {
        Intent intent = new Intent(this, com.example.alacenadigital.activities.inventario.InventarioActivity.class);
        intent.putExtra(EXTRA_MODO_SELECCION, true);
        startActivityForResult(intent, REQUEST_SELECCIONAR_INVENTARIO);
    }

    private void abrirFormularioProductoNuevo() {
        Intent intent = new Intent(this,
                com.example.alacenadigital.activities.inventario.FormularioProductoActivity.class);
        startActivityForResult(intent, REQUEST_PRODUCTO_NUEVO);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK || data == null) return;

        if (requestCode == REQUEST_ESCANEAR_QR) {
            double total = data.getDoubleExtra(EscanearFacturaActivity.EXTRA_TOTAL, -1);
            if (total >= 0) {
                viewModel.guardarCompra(listaId, total);
            }
        }

        if (requestCode == REQUEST_PRODUCTO_NUEVO) {
            String nombre = data.getStringExtra("nombre_producto");
            double cantidad = data.getDoubleExtra("cantidad_producto", 1);
            String unidad = data.getStringExtra("unidad_producto");
            double precio = data.getDoubleExtra("precio_producto", 0);

            if (nombre != null) {
                ProductoListaCompra nuevo = new ProductoListaCompra(
                        listaId, null, nombre, cantidad, unidad, precio, false);
                List<ProductoListaCompra> lista = new ArrayList<>();
                lista.add(nuevo);
                viewModel.agregarProductos(lista);
            }
        }
    }

    private void mostrarTotal() {
        viewModel.obtenerUltimoTotalAsync(listaId, total -> {
            new AlertDialog.Builder(this)
                    .setTitle("Total de la compra")
                    .setMessage(total >= 0 ? ("$" + total) : "Aún no has escaneado ninguna factura")
                    .setPositiveButton("Aceptar", null)
                    .show();
        });
    }
}