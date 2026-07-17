package com.example.alacenadigital.utils;

import com.example.alacenadigital.model.Producto;

import java.util.ArrayList;

public class DatosPrueba {

    public static ArrayList<Producto> obtenerProductos() {

        ArrayList<Producto> productos = new ArrayList<>();

        productos.add(new Producto(
                1,
                "Leche",
                "Estrella Azul",
                "Lácteos",
                2,
                1.75,
                "Litros",
                "01/07/2026",
                "25/07/2026",
                "Leche entera",
                "111111111",
                "leche"
        ));

        productos.add(new Producto(
                2,
                "Huevos",
                "Río Grande",
                "Huevos",
                12,
                3.25,
                "unidades",
                "10/07/2026",
                "05/08/2026",
                "Huevos blancos",
                "222222222",
                "huevos"
        ));

        productos.add(new Producto(
                3,
                "Carne",
                "Toledano",
                "Carnes",
                2,
                12.50,
                "Kg",
                "14/07/2026",
                "20/07/2026",
                "Carne molida",
                "333333333",
                "carne"
        ));

        productos.add(new Producto(
                4,
                "Arroz",
                "Del Oro",
                "Granos",
                5,
                4.30,
                "lb",
                "02/07/2026",
                "01/01/2027",
                "Arroz blanco",
                "444444444",
                "arroz"
        ));

        productos.add(new Producto(
                5,
                "Pasta",
                "Barilla",
                "Pastas",
                3,
                1.10,
                "Paquetes",
                "08/07/2026",
                "15/03/2027",
                "Spaghetti",
                "555555555",
                "pasta"
        ));

        return productos;

    }

}
