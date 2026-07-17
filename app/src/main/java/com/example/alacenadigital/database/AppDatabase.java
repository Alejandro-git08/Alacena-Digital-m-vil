package com.example.alacenadigital.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.alacenadigital.model.Producto;

@Database(

        entities = {Producto.class},

        version = 1,

        exportSchema = false

)

public abstract class AppDatabase extends RoomDatabase {

    public abstract ProductoDao productoDao();

}
