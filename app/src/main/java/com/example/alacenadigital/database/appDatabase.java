package com.example.alacenadigital.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.alacenadigital.model.CompraFactura;
import com.example.alacenadigital.model.ListaCompra;
import com.example.alacenadigital.model.Producto;
import com.example.alacenadigital.model.ProductoListaCompra;

@Database(
        entities = {
                Producto.class,              // ya existente (de Alejo)
                ListaCompra.class,           // nuevo
                ProductoListaCompra.class,   // nuevo
                CompraFactura.class          // nuevo
        },
        version = 2,           // <- sube la versión porque cambia el esquema
        exportSchema = false
)
public abstract class appDatabase extends RoomDatabase {

    public abstract ProductoDao productoDao();
    public abstract ListaCompraDao listaCompraDao();
    public abstract ProductoListaDao productoListaDao();
    public abstract CompraFacturaDao compraFacturaDao();

    private static volatile appDatabase INSTANCE;

    public static appDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (appDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    appDatabase.class, "alacena_digital_db")
                            .fallbackToDestructiveMigration() // solo mientras están en desarrollo
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}