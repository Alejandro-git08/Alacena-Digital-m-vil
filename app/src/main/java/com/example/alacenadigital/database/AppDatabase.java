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
                Producto.class,
                ListaCompra.class,
                ProductoListaCompra.class,
                CompraFactura.class
        },
        version = 2,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract ProductoDao productoDao();
    public abstract ListaCompraDao listaCompraDao();
    public abstract ProductoListaDao productoListaDao();
    public abstract CompraFacturaDao compraFacturaDao();
    private static volatile AppDatabase INSTANCE;


    public static AppDatabase getInstance(Context context) {

        if (INSTANCE == null) {

            synchronized (AppDatabase.class) {

                if (INSTANCE == null) {

                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "alacena_digital_db"
                            )
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
