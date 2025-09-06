package com.example.myapplicationairport;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ConsultaAdapter extends RecyclerView.Adapter<ConsultaAdapter.ConsultaViewHolder> {
    private List<Consulta> consultas;

    public ConsultaAdapter(List<Consulta> consultas) {
        this.consultas = consultas;
    }

    @NonNull
    @Override
    public ConsultaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new ConsultaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ConsultaViewHolder holder, int position) {
        Consulta consulta = consultas.get(position);
        holder.text1.setText(String.format("Nacionalidad: %s - Sexo: %s",
            consulta.getNacionalidad(), consulta.getSexo()));

        long minutes = TimeUnit.MILLISECONDS.toMinutes(consulta.getTiempoConsulta());
        long seconds = TimeUnit.MILLISECONDS.toSeconds(consulta.getTiempoConsulta()) -
                TimeUnit.MINUTES.toSeconds(minutes);
        holder.text2.setText(String.format("Tiempo: %02d:%02d", minutes, seconds));
    }

    @Override
    public int getItemCount() {
        return consultas.size();
    }

    static class ConsultaViewHolder extends RecyclerView.ViewHolder {
        TextView text1;
        TextView text2;

        ConsultaViewHolder(View itemView) {
            super(itemView);
            text1 = itemView.findViewById(android.R.id.text1);
            text2 = itemView.findViewById(android.R.id.text2);
        }
    }
}
