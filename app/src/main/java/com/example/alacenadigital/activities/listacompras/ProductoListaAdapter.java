package com.example.alacenadigital.activities.listacompras;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alacenadigital.R;
import com.example.alacenadigital.model.ProductoListaCompra;

import java.util.ArrayList;
import java.util.List;

public class ProductoListaAdapter extends RecyclerView.Adapter<ProductoListaAdapter.ViewHolder> {

    public interface OnCheckListener {
        void onCheck(ProductoListaCompra producto);
    }
    public interface OnDeleteListener {
        void onDelete(ProductoListaCompra producto);
    }

    private List<ProductoListaCompra> productos = new ArrayList<>();
    private final OnCheckListener checkListener;
    private final OnDeleteListener deleteListener;

    public ProductoListaAdapter(OnCheckListener checkListener, OnDeleteListener deleteListener) {
        this.checkListener = checkListener;
        this.deleteListener = deleteListener;
    }

    public void setProductos(List<ProductoListaCompra> productos) {
        this.productos = productos;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_producto_lista, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ProductoListaCompra p = productos.get(position);
        holder.tvNombre.setText(p.getNombre());
        holder.tvCantidadPrecio.setText(p.getCantidad() + " " + p.getUnidad() + "  •  $" + p.getPrecio());
        holder.cbComprado.setOnCheckedChangeListener(null);
        holder.cbComprado.setChecked(p.isComprado());
        holder.cbComprado.setOnCheckedChangeListener((btn, checked) -> checkListener.onCheck(p));
        holder.btnEliminar.setOnClickListener(v -> deleteListener.onDelete(p));
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CheckBox cbComprado;
        TextView tvNombre, tvCantidadPrecio;
        View btnEliminar;

        ViewHolder(View itemView) {
            super(itemView);
            cbComprado = itemView.findViewById(R.id.cbComprado);
            tvNombre = itemView.findViewById(R.id.tvNombreProducto);
            tvCantidadPrecio = itemView.findViewById(R.id.tvCantidadPrecio);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}