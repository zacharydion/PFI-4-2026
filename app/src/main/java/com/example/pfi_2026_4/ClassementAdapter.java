package com.example.pfi_2026_4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pfi_2026_4.databinding.ItemClassementBinding;

import java.util.List;

public class ClassementAdapter extends RecyclerView.Adapter<ClassementAdapter.RangViewHolder> {

    private final List<String> noms;
    private final String nomChoix;

    public ClassementAdapter(List<String> noms, String nomChoix) {
        this.noms = noms;
        this.nomChoix = nomChoix;
    }

    @NonNull
    @Override
    public RangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemClassementBinding binding = ItemClassementBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new RangViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RangViewHolder holder, int position) {
        Context context = holder.itemView.getContext();
        String nom = noms.get(position);
        boolean dernier = position == noms.size() - 1;
        boolean choix = nom.equals(nomChoix);

        String texte = nom;
        if (choix) {
            texte += " " + context.getString(R.string.suffixe_choix);
        }
        if (dernier) {
            texte += " " + context.getString(R.string.suffixe_elimine);
        }

        holder.binding.tvRang.setText(String.valueOf(position + 1));
        holder.binding.tvClassementNom.setText(texte);
        holder.binding.tvClassementNom.setTypeface(null, choix ? Typeface.BOLD : Typeface.NORMAL);
        holder.binding.tvClassementNom.setTextColor(dernier
                ? ColorStateList.valueOf(ContextCompat.getColor(context, R.color.etat_perdu))
                : holder.binding.tvRang.getTextColors());
    }

    @Override
    public int getItemCount() {
        return noms.size();
    }

    static class RangViewHolder extends RecyclerView.ViewHolder {

        final ItemClassementBinding binding;

        RangViewHolder(ItemClassementBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
