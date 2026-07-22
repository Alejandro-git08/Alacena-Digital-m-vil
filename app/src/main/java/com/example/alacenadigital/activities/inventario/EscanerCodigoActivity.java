package com.example.alacenadigital.activities.inventario;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;

import com.example.alacenadigital.R;
import com.example.alacenadigital.api.ProductoApiService;
import com.example.alacenadigital.api.ProductoData;
import com.example.alacenadigital.api.ProductoResponse;
import com.example.alacenadigital.api.RetrofitClient;
import com.example.alacenadigital.model.Producto;

import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class EscanerCodigoActivity extends AppCompatActivity {

    private ProductoApiService apiService;
    private ActivityResultLauncher<ScanOptions> barcodeLauncher;
    private boolean escaneoIniciado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_escaner_codigo);

        apiService =
                RetrofitClient
                        .getClient()
                        .create(ProductoApiService.class);

        barcodeLauncher =
                registerForActivityResult(
                        new ScanContract(),
                        result -> {
                            if(result.getContents() != null){
                                String codigo =
                                        result.getContents();
                                buscarProducto(codigo);
                            }else{
                                finish();
                            }
                        }
                );

        if(!escaneoIniciado){
            escaneoIniciado = true;
            iniciarEscaner();
        }
    }

    private void iniciarEscaner(){
        ScanOptions options =
                new ScanOptions();

        options.setDesiredBarcodeFormats(
                ScanOptions.ALL_CODE_TYPES
        );

        options.setPrompt(
                "Escanea el código de barras"
        );
        options.setBeepEnabled(true);
        options.setOrientationLocked(false);
        barcodeLauncher.launch(options);
    }

    private void buscarProducto(String codigo){

        Toast.makeText(
                this,
                "Buscando producto...",
                Toast.LENGTH_SHORT
        ).show();

        apiService.obtenerProducto(codigo)
                .enqueue(new Callback<ProductoResponse>() {
                    @Override
                    public void onResponse(
                            Call<ProductoResponse> call,
                            Response<ProductoResponse> response
                    ) {
                        if(response.isSuccessful()
                                && response.body() != null
                                && response.body().getProduct() != null){
                            ProductoData data =
                                    response.body()
                                            .getProduct();
                            Producto producto =
                                    new Producto();
                            producto.setCodigoBarras(
                                    codigo
                            );
                            producto.setNombre(
                                    data.getProduct_name()
                            );
                            producto.setMarca(
                                    data.getBrands()
                            );
                            producto.setCategoria(
                                    data.getCategories()
                            );
                            //imagen vacía, por el problema de los formatos
                            producto.setImagen("");
                            abrirFormulario(producto);
                        }else{
                            Toast.makeText(
                                    EscanerCodigoActivity.this,
                                    "Producto no encontrado",
                                    Toast.LENGTH_LONG
                            ).show();
                            abrirFormularioManual(codigo);
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<ProductoResponse> call,
                            Throwable t
                    ){

                        Toast.makeText(
                                EscanerCodigoActivity.this,
                                "Error de conexión",
                                Toast.LENGTH_LONG
                        ).show();

                        abrirFormularioManual(codigo);

                    }
                });
    }

    private void abrirFormulario(Producto producto){
        Intent intent =
                new Intent(
                        this,
                        FormularioProductoActivity.class
                );
        intent.putExtra(
                "productoEscaneado",
                producto
        );
        intent.addFlags(
                Intent.FLAG_ACTIVITY_CLEAR_TOP |
                        Intent.FLAG_ACTIVITY_NEW_TASK
        );
        startActivity(intent);
        finish();
    }

    private void abrirFormularioManual(String codigo){
        Producto producto =
                new Producto();
        producto.setCodigoBarras(
                codigo
        );
        Intent intent =
                new Intent(
                        this,
                        FormularioProductoActivity.class
                );
        intent.putExtra(
                "productoEscaneado",
                producto
        );
        intent.addFlags(
                Intent.FLAG_ACTIVITY_CLEAR_TOP |
                        Intent.FLAG_ACTIVITY_NEW_TASK
        );
        startActivity(intent);
        finish();
    }
}