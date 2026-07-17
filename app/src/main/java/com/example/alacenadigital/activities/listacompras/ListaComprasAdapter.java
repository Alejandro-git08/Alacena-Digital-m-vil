package com.example.alacenadigital.activities.listacompras;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alacenadigital.R;
import com.example.alacenadigital.model.ListaCompra;

import java.util.ArrayList;
import java.util.List;

public class ListaComprasAdapter extends RecyclerView.Adapter<ListaComprasAdapter.ViewHolder> {

    public interface OnListaClickListener {
        void onListaClick(ListaCompra lista);
    }

    private List<ListaCompra> listas = new ArrayList<>();
    private final OnListaClickListener listener;

    public ListaComprasAdapter(OnListaClickListener listener) {
        this.listener = listener;
    }

    public void setListas(List<ListaCompra> nuevasListas) {
        this.listas = nuevasListas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lista_compra, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ListaCompra lista = listas.get(position);
        holder.tvNombre.setText(lista.getNombre());
        holder.itemView.setOnClickListener(v -> listener.onListaClick(lista));
    }

    @Override
    public int getItemCount() {
        return listas.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre;
        ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreLista);
        }
    }
}