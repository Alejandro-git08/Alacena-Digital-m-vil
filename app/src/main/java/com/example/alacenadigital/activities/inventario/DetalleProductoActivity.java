package com.example.alacenadigital.activities.inventario;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.alacenadigital.R;
import com.example.alacenadigital.model.Producto;
import com.example.alacenadigital.repository.ProductoRepository;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class DetalleProductoActivity extends AppCompatActivity {

    private ImageView imgProducto;

    private TextView txtNombre;
    private TextView txtMarca;
    private TextView txtCategoria;
    private TextView txtCantidad;
    private TextView txtPrecio;
    private TextView txtFechaCompra;
    private TextView txtFechaCaducidad;
    private TextView txtCodigo;
    private TextView txtDescripcion;

    private Button btnEditar;
    private Button btnEliminar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_producto);

        imgProducto = findViewById(R.id.imgProducto);

        txtNombre = findViewById(R.id.txtNombre);
        txtMarca = findViewById(R.id.txtMarca);
        txtCategoria = findViewById(R.id.txtCategoria);
        txtCantidad = findViewById(R.id.txtCantidad);
        txtPrecio = findViewById(R.id.txtPrecio);
        txtFechaCompra = findViewById(R.id.txtFechaCompra);
        txtFechaCaducidad = findViewById(R.id.txtFechaCaducidad);
        txtCodigo = findViewById(R.id.txtCodigo);
        txtDescripcion = findViewById(R.id.txtDescripcion);

        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        Producto producto = (Producto) getIntent().getSerializableExtra("producto");

        if(producto != null){

            txtNombre.setText(producto.getNombre());

            txtMarca.setText("Marca: " + producto.getMarca());

            txtCategoria.setText("Categoría: " + producto.getCategoria());

            txtCantidad.setText("Cantidad: " +
                    producto.getCantidad() + " " +
                    producto.getUnidadMedida());

            txtPrecio.setText("Precio: B/. " + producto.getPrecio());

            txtFechaCompra.setText("Compra: " + producto.getFechaCompra());

            txtFechaCaducidad.setText("Caduca: " + producto.getFechaCaducidad());

            txtCodigo.setText(producto.getCodigoBarras());

            txtDescripcion.setText(producto.getDescripcion());

            int imagen = getResources().getIdentifier(
                    producto.getImagen(),
                    "drawable",
                    getPackageName());

            imgProducto.setImageResource(imagen);

        }

        MaterialToolbar toolbar = findViewById(R.id.toolbarDetalle);
        toolbar.setNavigationOnClickListener(v -> finish());

        btnEliminar.setOnClickListener(v -> {

            new MaterialAlertDialogBuilder(this)
                    .setTitle("Eliminar producto")
                    .setMessage("¿Está seguro de que desea eliminar este producto?")
                    .setNegativeButton("Cancelar", null)
                    .setPositiveButton("Eliminar", (dialog, which) -> {

                        // Aquí eliminaremos el producto cuando implementemos Room

                        //repository.eliminarProducto(producto);

                        ProductoRepository repository =
                                new ProductoRepository(this);

                        repository.eliminar(producto);

                        Toast.makeText(this,
                                        "Producto eliminado",
                                        Toast.LENGTH_SHORT)
                                .show();

                        finish();

                    })
                    .show();

        });


    }

}