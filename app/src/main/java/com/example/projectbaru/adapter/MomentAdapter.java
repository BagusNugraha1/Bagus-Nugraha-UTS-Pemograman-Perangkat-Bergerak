package com.example.projectbaru.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectbaru.R;
import com.example.projectbaru.model.moment;

import java.util.List;

public class MomentAdapter extends RecyclerView.Adapter<MomentAdapter.ViewHolder> {
    private List<moment> momentList;
    private OnItemClickListener listener;
    public interface OnItemClickListener {
        void onItemClick(moment moment);
    }
    public MomentAdapter(List<moment> momentList, OnItemClickListener listener) {
        this.momentList = momentList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_moment, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        moment data = momentList.get(position);

        holder.txtJudul.setText(data.getJudul());
        holder.txtTanggal.setText(data.getTanggal());
        holder.txtLokasi.setText(data.getLatitude() + ", " + data.getLongitude());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(data);
            }
        });
    }

    @Override
    public int getItemCount() {
        return momentList == null ? 0 : momentList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgMoment;
        TextView txtJudul, txtTanggal, txtLokasi;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgMoment = itemView.findViewById(R.id.imgMoment);
            txtJudul = itemView.findViewById(R.id.txtJudul);
            txtTanggal = itemView.findViewById(R.id.txtTanggal);
            txtLokasi = itemView.findViewById(R.id.txtLokasi);

        }
    }
}