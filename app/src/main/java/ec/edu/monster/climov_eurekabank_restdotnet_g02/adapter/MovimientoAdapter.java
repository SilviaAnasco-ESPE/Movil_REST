package ec.edu.monster.climov_eurekabank_restdotnet_g02.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import ec.edu.monster.climov_eurekabank_restdotnet_g02.R;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.MovimientosResponse;

public class MovimientoAdapter extends RecyclerView.Adapter<MovimientoAdapter.MovimientoViewHolder> {

    private Context context;
    private List<MovimientosResponse> movimientos;
    private NumberFormat currencyFormat;
    private SimpleDateFormat dateFormat;

    public MovimientoAdapter(Context context, List<MovimientosResponse> movimientos) {
        this.context = context;
        this.movimientos = movimientos;
        this.currencyFormat = NumberFormat.getCurrencyInstance(new Locale("es", "EC"));
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    }

    @NonNull
    @Override
    public MovimientoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_movimiento, parent, false);
        return new MovimientoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovimientoViewHolder holder, int position) {
        MovimientosResponse movimiento = movimientos.get(position);

        // Número de movimiento
        holder.tvNumeroMovimiento.setText(String.valueOf(movimiento.getNumeroMovimiento()));

        // Fecha (formatea según tu necesidad)
        try {
            Date fecha = dateFormat.parse(movimiento.getFecha());
            holder.tvFecha.setText(dateFormat.format(fecha));
        } catch (Exception e) {
            holder.tvFecha.setText(movimiento.getFecha());
        }

        // Tipo de movimiento
        String tipoMovimiento;
        int color;

        if (movimiento.getTipoCodigo() != null && movimiento.getTipoCodigo().equals("003")) {
            tipoMovimiento = "Depósito";
            color = context.getResources().getColor(android.R.color.holo_green_dark);
        }else if (movimiento.getTipoCodigo() != null && movimiento.getTipoCodigo().equals("008")){
            tipoMovimiento = "Transferencia";
            color = context.getResources().getColor(android.R.color.holo_green_dark);
        }else if (movimiento.getTipoCodigo() != null && movimiento.getTipoCodigo().equals("004")){
            tipoMovimiento = "Retiro";
            color = context.getResources().getColor(android.R.color.holo_red_dark);
        } else if (movimiento.getTipoCodigo() != null && movimiento.getTipoCodigo().equals("009")) {
            tipoMovimiento = "Transferencia";
            color = context.getResources().getColor(android.R.color.holo_red_dark);
        }else {
            tipoMovimiento = movimiento.getTipoCodigo();
            color = context.getResources().getColor(android.R.color.darker_gray);
        }

        //Nombre del tipo de movimiento
        holder.tvTipo.setText(tipoMovimiento);

        // Importe
        String importeFormateado = currencyFormat.format(movimiento.getImporte());
        holder.tvImporte.setText(importeFormateado);

        //Color del importe
        holder.tvImporte.setTextColor(color);
    }

    @Override
    public int getItemCount() {
        return movimientos != null ? movimientos.size() : 0;
    }

    public void setMovimientos(List<MovimientosResponse> movimientos) {
        this.movimientos = movimientos;
        notifyDataSetChanged();
    }

    static class MovimientoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNumeroMovimiento, tvFecha, tvTipo, tvImporte;

        public MovimientoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNumeroMovimiento = itemView.findViewById(R.id.tv_numero_movimiento);
            tvFecha = itemView.findViewById(R.id.tv_fecha);
            tvTipo = itemView.findViewById(R.id.tv_tipo);
            tvImporte = itemView.findViewById(R.id.tv_importe);
        }
    }
}