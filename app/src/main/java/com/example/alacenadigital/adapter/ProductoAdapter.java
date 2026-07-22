package com.example.alacenadigital.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alacenadigital.R;
import com.example.alacenadigital.activities.inventario.DetalleProductoActivity;
import com.example.alacenadigital.model.Producto;

import java.util.ArrayList;
import com.example.alacenadigital.utils.ImageUtils;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {

    private Context context;
    private ArrayList<Producto> listaProductos;
    public ProductoAdapter(Context context, ArrayList<Producto> listaProductos) {
        this.context = context;
        this.listaProductos = listaProductos;
    }
    public void actualizarLista(ArrayList<Producto> nuevaLista) {
        this.listaProductos = nuevaLista;
        notifyDataSetChanged();

    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_producto, parent, false);
        return new ProductoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
        Producto producto = listaProductos.get(position);
        holder.txtNombre.setText(producto.getNombre());
        holder.txtCantidad.setText(
                producto.getCantidad() + " " + producto.getUnidadMedida());
        holder.txtCaducidad.setText(
                "Caduca: " + producto.getFechaCaducidad());

        String imagen = producto.getImagen();
        if (imagen != null && !imagen.isEmpty()) {

            // Imagen Base64
            if (imagen.length() > 100) {

                holder.imgProducto.setImageBitmap(
                        ImageUtils.base64ToBitmap(imagen)
                );

            } else {

                // Imagen de los datos de prueba
                int imageResource = context.getResources().getIdentifier(
                        imagen,
                        "drawable",
                        context.getPackageName());
                holder.imgProducto.setImageResource(imageResource);

            }

        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context,
                    DetalleProductoActivity.class);
            intent.putExtra("producto", producto);
            context.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    public static class ProductoViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProducto;
        TextView txtNombre;
        TextView txtCantidad;
        TextView txtCaducidad;
        public ProductoViewHolder(@NonNull View itemView) {

            super(itemView);
            imgProducto = itemView.findViewById(R.id.imgProducto);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtCantidad = itemView.findViewById(R.id.txtCantidad);
            txtCaducidad = itemView.findViewById(R.id.txtCaducidad);

        }
    }
}
