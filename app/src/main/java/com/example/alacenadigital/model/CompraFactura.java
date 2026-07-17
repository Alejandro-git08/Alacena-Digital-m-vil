package com.example.alacenadigital.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "compras_factura")
public class CompraFactura {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int listaId;
    private double total;
    private long fecha; // timestamp (System.currentTimeMillis())

    public CompraFactura(int listaId, double total, long fecha) {
        this.listaId = listaId;
        this.total = total;
        this.fecha = fecha;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getListaId() { return listaId; }
    public void setListaId(int listaId) { this.listaId = listaId; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public long getFecha() { return fecha; }
    public void setFecha(long fecha) { this.fecha = fecha; }
}