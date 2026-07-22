package com.example.alacenadigital.repository;

import android.content.Context;

import com.example.alacenadigital.database.DatabaseClient;
import com.example.alacenadigital.database.ProductoDao;
import com.example.alacenadigital.model.Producto;
import com.example.alacenadigital.utils.DatosPrueba;

import java.util.List;

public class ProductoRepository {

    private final ProductoDao dao;

    public ProductoRepository(Context context) {

        dao = DatabaseClient
                .getDatabase(context)
                .productoDao();

    }

    public List<Producto> obtenerProductos() {
        return dao.obtenerTodos();
    }

    public void insertar(Producto producto) {
        dao.insertar(producto);
    }

    public void actualizar(Producto producto) {
        dao.actualizar(producto);
    }

    public Producto obtenerPorId(int id) {
        return dao.obtenerPorId(id);
    }

    public void eliminar(Producto producto) {
        dao.eliminar(producto);
    }
    public void cargarDatosIniciales() {
        if (dao.contarProductos() == 0) {
            for (Producto p : DatosPrueba.obtenerProductos()) {

                dao.insertar(p);
            }
        }
    }
}
