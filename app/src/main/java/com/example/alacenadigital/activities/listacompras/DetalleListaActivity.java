package com.example.alacenadigital.activities.listacompras;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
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

    // ---- Contrato de integración con el inventario (compañero) ----
    // Al volver de InventarioActivity en "modo selección", debe enviar:
    //   putExtra("productos_seleccionados", ArrayList<ProductoSeleccionado> o similar)
    // Ver el método onActivityResult más abajo.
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
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_agregar_producto, null);
        AlertDialog dialog = new AlertDialog.Builder(this).setView(dialogView).create();

        dialogView.findViewById(R.id.btnAgregarDelInventario).setOnClickListener(v -> {
            dialog.dismiss();
            abrirSeleccionDeInventario();
        });

        dialogView.findViewById(R.id.btnAgregarNuevo).setOnClickListener(v -> {
            dialog.dismiss();
            abrirFormularioProductoNuevo();
        });

        dialog.show();
    }

    /**
     * TODO INTEGRACIÓN: Reemplaza "InventarioActivity" por el nombre real
     * de la Activity de tu compañero cuando esté lista para modo selección.
     * Le pasamos un extra EXTRA_MODO_SELECCION = true para indicarle que
     * debe mostrar checkboxes y devolver la lista seleccionada con setResult().
     */
    private void abrirSeleccionDeInventario() {
        Intent intent = new Intent(this, com.example.alacenadigital.activities.inventario.InventarioActivity.class);
        intent.putExtra(EXTRA_MODO_SELECCION, true);
        startActivityForResult(intent, REQUEST_SELECCIONAR_INVENTARIO);
    }

    /**
     * TODO INTEGRACIÓN: Reemplaza por FormularioProductoActivity de tu compañero.
     * Él debe devolver, vía setResult(RESULT_OK, intent), los datos del producto
     * nuevo: nombre, cantidad, unidad y precio (ver claves EXTRA_* abajo).
     */
    private void abrirFormularioProductoNuevo() {
        Intent intent = new Intent(this,
                com.example.alacenadigital.activities.inventario.FormularioProductoActivity.class);
        startActivityForResult(intent, REQUEST_PRODUCTO_NUEVO);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK || data == null) return;

        if (requestCode == REQUEST_SELECCIONAR_INVENTARIO) {
            // Espera una lista de productos seleccionados. Ajusta el parseo
            // según la estructura real que use tu compañero.
            List<ProductoListaCompra> seleccionados = new ArrayList<>();
            // Ejemplo de contrato esperado (ajustar nombres reales):
            // ArrayList<Integer> ids = data.getIntegerArrayListExtra("ids_seleccionados");
            // ArrayList<String> nombres = data.getStringArrayListExtra("nombres_seleccionados");
            // ArrayList<Double> precios = ...
            // for (int i = 0; i < ids.size(); i++) {
            //     seleccionados.add(new ProductoListaCompra(listaId, ids.get(i), nombres.get(i), 1, "unidad", precios.get(i), false));
            // }
            if (!seleccionados.isEmpty()) {
                viewModel.agregarProductos(seleccionados);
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

        if (requestCode == REQUEST_ESCANEAR_QR) {
            double total = data.getDoubleExtra(EscanearFacturaActivity.EXTRA_TOTAL, -1);
            if (total >= 0) {
                viewModel.guardarCompra(listaId, total);
                Toast.makeText(this, "Total registrado: $" + total, Toast.LENGTH_LONG).show();
            }
        }
    }

    private void mostrarTotal() {
        double total = viewModel.obtenerUltimoTotal(listaId);
        new AlertDialog.Builder(this)
                .setTitle("Total de la compra")
                .setMessage(total >= 0 ? ("$" + total) : "Aún no has escaneado ninguna factura")
                .setPositiveButton("Aceptar", null)
                .show();
    }
}