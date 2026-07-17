package com.example.alacenadigital.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "productos_lista",
        foreignKeys = @ForeignKey(
                entity = ListaCompra.class,
                parentColumns = "id",
                childColumns = "listaId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = { @Index("listaId") }
)
public class ProductoListaCompra {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int listaId;          // A qué lista pertenece
    private Integer productoInventarioId; // null si es producto nuevo (no viene del inventario)
    private String nombre;
    private double cantidad;
    private String unidad;
    private double precio;
    private boolean comprado;      // círculo marcado o no

    public ProductoListaCompra(int listaId, Integer productoInventarioId, String nombre,
                               double cantidad, String unidad, double precio, boolean comprado) {
        this.listaId = listaId;
        this.productoInventarioId = productoInventarioId;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.unidad = unidad;
        this.precio = precio;
        this.comprado = comprado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getListaId() { return listaId; }
    public void setListaId(int listaId) { this.listaId = listaId; }
    public Integer getProductoInventarioId() { return productoInventarioId; }
    public void setProductoInventarioId(Integer productoInventarioId) { this.productoInventarioId = productoInventarioId; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getCantidad() { return cantidad; }
    public void setCantidad(double cantidad) { this.cantidad = cantidad; }
    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public boolean isComprado() { return comprado; }
    public void setComprado(boolean comprado) { this.comprado = comprado; }
}