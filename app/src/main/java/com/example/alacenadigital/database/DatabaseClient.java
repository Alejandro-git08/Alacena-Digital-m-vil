package com.example.alacenadigital.database;

import android.content.Context;

import androidx.room.Room;

public class DatabaseClient {

    private static AppDatabase database;

    public static AppDatabase getDatabase(Context context){

        if(database==null){

            database = Room.databaseBuilder(

                            context.getApplicationContext(),

                            AppDatabase.class,

                            "alacena_database"

                    )

                    .fallbackToDestructiveMigration()

                    .allowMainThreadQueries()

                    .build();

        }

        return database;

    }

}
