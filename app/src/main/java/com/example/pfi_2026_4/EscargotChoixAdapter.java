package com.example.pfi_2026_4;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pfi_2026_4.databinding.ItemEscargotChoixBinding;

import java.util.List;

public class EscargotChoixAdapter extends RecyclerView.Adapter<EscargotChoixAdapter.ChoixViewHolder> {

    public interface OnEscargotChoisiListener {
        void onEscargotChoisi(Escargot escargot);
    }

    private final List<Escargot> escargots;
    private final OnEscargotChoisiListener listener;
    private int positionChoisie = RecyclerView.NO_POSITION;

    public EscargotChoixAdapter(List<Escargot> escargots, OnEscargotChoisiListener listener) {
        this.escargots = escargots;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ChoixViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemEscargotChoixBinding binding = ItemEscargotChoixBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ChoixViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ChoixViewHolder holder, int position) {
        Escargot escargot = escargots.get(position);
        holder.binding.tvChoixNom.setText(escargot.getNom());
        holder.binding.ivChoixEscargot.setColorFilter(escargot.getCouleur());

        int epaisseur = (int) (3 * holder.itemView.getResources().getDisplayMetrics().density);
        holder.binding.getRoot().setStrokeWidth(position == positionChoisie ? epaisseur : 0);

        holder.itemView.setOnClickListener(v -> {
            int precedente = positionChoisie;
            positionChoisie = holder.getBindingAdapterPosition();
            if (precedente != RecyclerView.NO_POSITION) {
                notifyItemChanged(precedente);
            }
            notifyItemChanged(positionChoisie);
            listener.onEscargotChoisi(escargot);
        });
    }

    @Override
    public int getItemCount() {
        return escargots.size();
    }

    static class ChoixViewHolder extends RecyclerView.ViewHolder {

        final ItemEscargotChoixBinding binding;

        ChoixViewHolder(ItemEscargotChoixBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
