package com.example.alacenadigital.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.alacenadigital.model.ProductoListaCompra;

import java.util.List;

@Dao
public interface ProductoListaDao {

    @Insert
    void insertar(ProductoListaCompra producto);

    @Insert
    void insertarTodos(List<ProductoListaCompra> productos);

    @Update
    void actualizar(ProductoListaCompra producto);

    @Delete
    void eliminar(ProductoListaCompra producto);

    @Query("SELECT * FROM productos_lista WHERE listaId = :listaId")
    LiveData<List<ProductoListaCompra>> obtenerPorLista(int listaId);
}