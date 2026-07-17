package com.example.alacenadigital.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.alacenadigital.model.CompraFactura;

import java.util.List;

@Dao
public interface CompraFacturaDao {

    @Insert
    void insertar(CompraFactura compra);

    @Query("SELECT * FROM compras_factura WHERE listaId = :listaId ORDER BY fecha DESC LIMIT 1")
    CompraFactura obtenerUltimaPorLista(int listaId);

    @Query("SELECT * FROM compras_factura WHERE fecha BETWEEN :desde AND :hasta ORDER BY fecha ASC")
    List<CompraFactura> obtenerEntreFechas(long desde, long hasta);
}