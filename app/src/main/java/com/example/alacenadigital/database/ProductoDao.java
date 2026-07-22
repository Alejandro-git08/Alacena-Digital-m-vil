package com.example.alacenadigital.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.alacenadigital.model.Producto;

import java.util.List;

@Dao
public interface ProductoDao {
    @Insert
    long insertar(Producto producto);
    @Update
    void actualizar(Producto producto);
    @Delete
    void eliminar(Producto producto);
    @Query("SELECT * FROM productos ORDER BY nombre ASC")
    List<Producto> obtenerTodos();
    @Query("SELECT COUNT(*) FROM productos")
    int contarProductos();
    @Query("DELETE FROM productos")
    void eliminarTodos();
    @Query("SELECT * FROM productos WHERE id = :id LIMIT 1")
    Producto obtenerPorId(int id);
}
