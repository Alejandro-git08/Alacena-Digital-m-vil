package com.example.alacenadigital.repository;

import android.app.Application;
import android.os.AsyncTask;

import androidx.lifecycle.LiveData;

import com.example.alacenadigital.database.appDatabase;
import com.example.alacenadigital.database.ListaCompraDao;
import com.example.alacenadigital.database.ProductoListaDao;
import com.example.alacenadigital.database.CompraFacturaDao;
import com.example.alacenadigital.model.CompraFactura;
import com.example.alacenadigital.model.ListaCompra;
import com.example.alacenadigital.model.ProductoListaCompra;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListaCompraRepository {

    private final ListaCompraDao listaDao;
    private final ProductoListaDao productoListaDao;
    private final CompraFacturaDao compraFacturaDao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public ListaCompraRepository(Application application) {
        appDatabase db = appDatabase.getInstance(application);
        listaDao = db.listaCompraDao();
        productoListaDao = db.productoListaDao();
        compraFacturaDao = db.compraFacturaDao();
    }

    // ----- Listas -----
    public LiveData<List<ListaCompra>> obtenerListas() {
        return listaDao.obtenerTodas();
    }

    public void crearLista(String nombre) {
        executor.execute(() -> listaDao.insertar(new ListaCompra(nombre, System.currentTimeMillis())));
    }

    public void eliminarLista(ListaCompra lista) {
        executor.execute(() -> listaDao.eliminar(lista));
    }

    // ----- Productos dentro de una lista -----
    public LiveData<List<ProductoListaCompra>> obtenerProductos(int listaId) {
        return productoListaDao.obtenerPorLista(listaId);
    }

    public void agregarProductos(List<ProductoListaCompra> productos) {
        executor.execute(() -> productoListaDao.insertarTodos(productos));
    }

    public void actualizarProducto(ProductoListaCompra producto) {
        executor.execute(() -> productoListaDao.actualizar(producto));
    }

    public void eliminarProducto(ProductoListaCompra producto) {
        executor.execute(() -> productoListaDao.eliminar(producto));
    }

    // ----- Compras / facturas (para estadísticas) -----
    public void guardarCompra(int listaId, double total) {
        executor.execute(() -> compraFacturaDao.insertar(
                new CompraFactura(listaId, total, System.currentTimeMillis())));
    }

    public CompraFactura obtenerUltimaCompra(int listaId) {
        return compraFacturaDao.obtenerUltimaPorLista(listaId);
    }

    public List<CompraFactura> obtenerComprasEntreFechas(long desde, long hasta) {
        return compraFacturaDao.obtenerEntreFechas(desde, hasta);
    }
}