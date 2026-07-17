package com.example.alacenadigital.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.alacenadigital.model.ListaCompra;

import java.util.List;

@Dao
public interface ListaCompraDao {

    @Insert
    long insertar(ListaCompra lista);

    @Update
    void actualizar(ListaCompra lista);

    @Delete
    void eliminar(ListaCompra lista);

    @Query("SELECT * FROM listas_compra ORDER BY fechaCreacion DESC")
    LiveData<List<ListaCompra>> obtenerTodas();

    @Query("SELECT * FROM listas_compra WHERE id = :id")
    ListaCompra obtenerPorId(int id);
}