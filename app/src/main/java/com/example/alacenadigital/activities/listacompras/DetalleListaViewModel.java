package com.example.alacenadigital.activities.listacompras;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.alacenadigital.model.CompraFactura;
import com.example.alacenadigital.model.ProductoListaCompra;
import com.example.alacenadigital.repository.ListaCompraRepository;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DetalleListaViewModel extends AndroidViewModel {
    private final ListaCompraRepository repository;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    public DetalleListaViewModel(Application application) {
        super(application);
        repository = new ListaCompraRepository(application);
    }
    public LiveData<List<ProductoListaCompra>> getProductos(int listaId) {
        return repository.obtenerProductos(listaId);
    }
    public void agregarProductos(List<ProductoListaCompra> productos) {
        repository.agregarProductos(productos);
    }
    public void actualizarProducto(ProductoListaCompra producto) {
        repository.actualizarProducto(producto);
    }
    public void eliminarProducto(ProductoListaCompra producto) {
        repository.eliminarProducto(producto);
    }
    public void guardarCompra(int listaId, double total) {
        repository.guardarCompra(listaId, total);
    }
    public interface OnTotalObtenidoListener {
        void onTotalObtenido(double total);
    }
    public void obtenerUltimoTotalAsync(int listaId, OnTotalObtenidoListener listener) {
        executor.execute(() -> {
            CompraFactura c = repository.obtenerUltimaCompra(listaId);
            double total = (c != null) ? c.getTotal() : -1;
            new android.os.Handler(android.os.Looper.getMainLooper())
                    .post(() -> listener.onTotalObtenido(total));
        });
    }
}