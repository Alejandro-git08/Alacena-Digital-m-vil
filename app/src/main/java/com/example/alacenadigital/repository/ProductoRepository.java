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

    // Obtener todos los productos
    public List<Producto> obtenerProductos() {

        return dao.obtenerTodos();

    }

    // Insertar producto
    public void insertar(Producto producto) {

        dao.insertar(producto);

    }

    // Actualizar producto
    public void actualizar(Producto producto) {

        dao.actualizar(producto);

    }

    // Eliminar producto
    public void eliminar(Producto producto) {

        dao.eliminar(producto);

    }

    /**
     * Solo se ejecuta la primera vez
     */
    public void cargarDatosIniciales() {

        if (dao.contarProductos() == 0) {

            for (Producto p : DatosPrueba.obtenerProductos()) {

                dao.insertar(p);

            }

        }

    }

}
