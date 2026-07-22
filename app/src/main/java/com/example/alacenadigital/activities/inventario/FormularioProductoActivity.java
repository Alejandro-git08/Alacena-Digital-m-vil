package com.example.alacenadigital.activities.inventario;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.alacenadigital.R;
import com.example.alacenadigital.model.Producto;
import com.example.alacenadigital.repository.ProductoRepository;
import com.example.alacenadigital.utils.ImageUtils;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import android.app.DatePickerDialog;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import android.text.TextUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import android.content.Intent;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

public class FormularioProductoActivity extends AppCompatActivity {

    // Toolbar
    private MaterialToolbar toolbarFormulario;

    // Imagen
    private ImageView imgProducto;
    private Bitmap bitmapProducto;

    // TextInputLayouts
    private TextInputLayout layoutNombre;
    private TextInputLayout layoutMarca;
    private TextInputLayout layoutCantidad;
    private TextInputLayout layoutPrecio;
    private TextInputLayout layoutCodigo;
    private TextInputLayout layoutFechaCompra;
    private TextInputLayout layoutFechaCaducidad;
    private TextInputLayout layoutDescripcion;

    // EditText
    private TextInputEditText etNombre;
    private TextInputEditText etMarca;
    private TextInputEditText etCantidad;
    private TextInputEditText etPrecio;
    private TextInputEditText etCodigoBarras;
    private TextInputEditText etFechaCompra;
    private TextInputEditText etFechaCaducidad;
    private TextInputEditText etDescripcion;

    // Spinners
    private Spinner spCategoria;
    private Spinner spUnidad;
    private MaterialButton btnGuardar;
    private MaterialButton btnCancelar;
    private ProductoRepository repository;
    private Producto productoActual;
    private boolean modoEdicion = false;

    private final ActivityResultLauncher<Intent> cameraLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK &&
                                result.getData() != null) {
                            Bitmap bitmap =
                                    (Bitmap) result.getData()
                                            .getExtras()
                                            .get("data");
                            bitmapProducto = bitmap;
                            imgProducto.setImageBitmap(bitmap);
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_formulario_producto);
        repository = new ProductoRepository(this);
        inicializarVistas();
        configurarToolbar();
        configurarSpinners();
        verificarModoEdicion();
        configurarEventos();
    }


    private void inicializarVistas() {

        toolbarFormulario = findViewById(R.id.toolbarFormulario);

        imgProducto = findViewById(R.id.imgProducto);

        layoutNombre = findViewById(R.id.layoutNombre);
        layoutMarca = findViewById(R.id.layoutMarca);
        layoutCantidad = findViewById(R.id.layoutCantidad);
        layoutPrecio = findViewById(R.id.layoutPrecio);
        layoutCodigo = findViewById(R.id.layoutCodigo);
        layoutFechaCompra = findViewById(R.id.layoutFechaCompra);
        layoutFechaCaducidad = findViewById(R.id.layoutFechaCaducidad);
        layoutDescripcion = findViewById(R.id.layoutDescripcion);

        etNombre = findViewById(R.id.etNombre);
        etMarca = findViewById(R.id.etMarca);
        etCantidad = findViewById(R.id.etCantidad);
        etPrecio = findViewById(R.id.etPrecio);
        etCodigoBarras = findViewById(R.id.etCodigoBarras);
        etFechaCompra = findViewById(R.id.etFechaCompra);
        etFechaCaducidad = findViewById(R.id.etFechaCaducidad);
        etDescripcion = findViewById(R.id.etDescripcion);
        spCategoria = findViewById(R.id.spCategoria);
        spUnidad = findViewById(R.id.spUnidad);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);
    }

    private void configurarToolbar() {
        setSupportActionBar(toolbarFormulario);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Nuevo producto");
        }
        toolbarFormulario.setNavigationOnClickListener(v -> finish());
    }

    private void configurarSpinners() {
        ArrayAdapter<CharSequence> categoriaAdapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.categorias,
                        android.R.layout.simple_spinner_item
                );
        categoriaAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spCategoria.setAdapter(categoriaAdapter);
        ArrayAdapter<CharSequence> unidadAdapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.unidades_medida,
                        android.R.layout.simple_spinner_item
                );
        unidadAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spUnidad.setAdapter(unidadAdapter);
    }

    private void verificarModoEdicion() {
        if (getIntent().hasExtra("producto")) {
            modoEdicion = true;
            productoActual =
                    (Producto) getIntent()
                            .getSerializableExtra("producto");
            btnGuardar.setText("Actualizar");

            cargarProducto();

        } else if (getIntent().hasExtra("productoEscaneado")) {
            modoEdicion = false;
            Producto productoEscaneado =
                    (Producto) getIntent()
                            .getSerializableExtra("productoEscaneado");
            cargarProductoEscaneado(productoEscaneado);
            btnGuardar.setText("Guardar");
        } else {
            modoEdicion = false;
            btnGuardar.setText("Guardar");
        }
    }

    private void cargarProductoEscaneado(Producto producto) {

        if(producto == null)
            return;

        etNombre.setText(producto.getNombre());
        etMarca.setText(producto.getMarca());
        etCodigoBarras.setText(
                producto.getCodigoBarras()
        );

        etDescripcion.setText(
                producto.getDescripcion()
        );

        if(producto.getImagen() != null &&
                !producto.getImagen().isEmpty()){
            bitmapProducto =
                    ImageUtils.base64ToBitmap(
                            producto.getImagen()
                    );
            imgProducto.setImageBitmap(
                    bitmapProducto
            );
        }
    }

    private void cargarProducto() {
        if (productoActual == null) return;
        etNombre.setText(productoActual.getNombre());
        etMarca.setText(productoActual.getMarca());
        etCantidad.setText(String.valueOf(productoActual.getCantidad()));
        etPrecio.setText(String.valueOf(productoActual.getPrecio()));
        etCodigoBarras.setText(productoActual.getCodigoBarras());
        etFechaCompra.setText(productoActual.getFechaCompra());
        etFechaCaducidad.setText(productoActual.getFechaCaducidad());
        etDescripcion.setText(productoActual.getDescripcion());
        ArrayAdapter categoriaAdapter =
                (ArrayAdapter) spCategoria.getAdapter();
        int categoria =
                categoriaAdapter.getPosition(productoActual.getCategoria());
        if (categoria >= 0) {
            spCategoria.setSelection(categoria);
        }
        ArrayAdapter unidadAdapter =
                (ArrayAdapter) spUnidad.getAdapter();
        int unidad =
                unidadAdapter.getPosition(productoActual.getUnidadMedida());
        if (unidad >= 0) {

            spUnidad.setSelection(unidad);
        }
    }

    private void configurarEventos() {
        btnCancelar.setOnClickListener(v -> finish());
        btnGuardar.setOnClickListener(v -> guardarProducto());
        imgProducto.setOnClickListener(v -> {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraLauncher.launch(intent);
        });
        etFechaCompra.setOnClickListener(v ->
                mostrarDatePicker(etFechaCompra));
        etFechaCaducidad.setOnClickListener(v ->
                mostrarDatePicker(etFechaCaducidad));
    }

    private void mostrarDatePicker(TextInputEditText editText) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    Calendar fecha = Calendar.getInstance();
                    fecha.set(year, month, dayOfMonth);
                    SimpleDateFormat formato =
                            new SimpleDateFormat(
                                    "dd/MM/yyyy",
                                    Locale.getDefault()
                            );
                    editText.setText(formato.format(fecha.getTime()));

                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        dialog.show();
    }

    private void guardarProducto() {
        if (!validarFormulario()) {
            return;
        }
        Producto producto = obtenerProductoFormulario();
        if (modoEdicion) {
            producto.setId(productoActual.getId());
            repository.actualizar(producto);
            Toast.makeText(
                    this,
                    "Producto actualizado correctamente",
                    Toast.LENGTH_SHORT
            ).show();
        } else {
            repository.insertar(producto);
            Toast.makeText(
                    this,
                    "Producto agregado correctamente",
                    Toast.LENGTH_SHORT
            ).show();
        }
        finish();
    }

    private Producto obtenerProductoFormulario() {
        Producto producto = new Producto();
        producto.setNombre(
                etNombre.getText().toString().trim()
        );
        producto.setMarca(
                etMarca.getText().toString().trim()
        );
        producto.setCategoria(
                spCategoria.getSelectedItem().toString()
        );
        producto.setCantidad(
                Double.parseDouble(
                        etCantidad.getText().toString().trim()
                )
        );
        String precioTexto =
                etPrecio.getText().toString().trim();
        if (precioTexto.isEmpty()) {
            producto.setPrecio(0);
        } else {
            producto.setPrecio(
                    Double.parseDouble(precioTexto)
            );
        }
        producto.setUnidadMedida(
                spUnidad.getSelectedItem().toString()
        );
        producto.setFechaCompra(
                etFechaCompra.getText().toString().trim()
        );
        producto.setFechaCaducidad(
                etFechaCaducidad.getText().toString().trim()
        );
        producto.setCodigoBarras(
                etCodigoBarras.getText().toString().trim()
        );
        producto.setDescripcion(
                etDescripcion.getText().toString().trim()
        );
        if (bitmapProducto != null) {
            producto.setImagen(
                    ImageUtils.bitmapToBase64(bitmapProducto)
            );
        } else if (modoEdicion) {
            producto.setImagen(
                    productoActual.getImagen()
            );
        } else {
            producto.setImagen("");
        }
        return producto;
    }

    private boolean validarFormulario() {
        layoutNombre.setError(null);
        layoutCantidad.setError(null);
        layoutPrecio.setError(null);
        String nombre =
                etNombre.getText().toString().trim();
        if (TextUtils.isEmpty(nombre)) {
            layoutNombre.setError("Ingrese un nombre");
            etNombre.requestFocus();
            return false;
        }
        String cantidadTexto =
                etCantidad.getText().toString().trim();
        if (TextUtils.isEmpty(cantidadTexto)) {
            layoutCantidad.setError("Ingrese una cantidad");
            etCantidad.requestFocus();
            return false;
        }
        double cantidad =
                Double.parseDouble(cantidadTexto);
        if (cantidad <= 0) {
            layoutCantidad.setError("Debe ser mayor que cero");
            etCantidad.requestFocus();
            return false;
        }
        String precioTexto =
                etPrecio.getText().toString().trim();
        if (!precioTexto.isEmpty()) {
            double precio =
                    Double.parseDouble(precioTexto);
            if (precio < 0) {
                layoutPrecio.setError("Precio inválido");
                etPrecio.requestFocus();
                return false;
            }
        }

        if (!validarFechas()) {
            layoutFechaCaducidad.setError(
                    "La fecha de caducidad no puede ser anterior a la compra"
            );
            return false;
        }
        return true;
    }

    private boolean validarFechas() {
        String compra =
                etFechaCompra.getText().toString().trim();
        String caducidad =
                etFechaCaducidad.getText().toString().trim();
        if (compra.isEmpty() || caducidad.isEmpty()) {
            return true;
        }
        try {
            SimpleDateFormat formato =
                    new SimpleDateFormat(
                            "dd/MM/yyyy",
                            Locale.getDefault()
                    );
            Date fechaCompra =
                    formato.parse(compra);
            Date fechaCaducidad =
                    formato.parse(caducidad);
            if (fechaCompra == null ||
                    fechaCaducidad == null) {
                return true;
            }
            return !fechaCaducidad.before(fechaCompra);
        } catch (ParseException e) {
            return true;
        }
    }
}