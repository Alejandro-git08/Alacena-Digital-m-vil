package com.example.alacenadigital.activities.listacompras;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.alacenadigital.model.ListaCompra;
import com.example.alacenadigital.repository.ListaCompraRepository;

import java.util.List;

public class ListaComprasViewModel extends AndroidViewModel {

    private final ListaCompraRepository repository;
    private final LiveData<List<ListaCompra>> listas;

    public ListaComprasViewModel(Application application) {
        super(application);
        repository = new ListaCompraRepository(application);
        listas = repository.obtenerListas();
    }

    public LiveData<List<ListaCompra>> getListas() {
        return listas;
    }

    public void crearLista(String nombre) {
        repository.crearLista(nombre);
    }
}