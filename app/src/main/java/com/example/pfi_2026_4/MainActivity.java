package com.example.pfi_2026_4;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.pfi_2026_4.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity
        implements EscargotChoixAdapter.OnEscargotChoisiListener {

    private ActivityMainBinding binding;
    private Escargot choix;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.rvEscargots.setLayoutManager(new GridLayoutManager(this, 2));
        binding.rvEscargots.setAdapter(
                new EscargotChoixAdapter(EscargotsDonnees.getEscargots(), this));

        binding.btnCommencer.setOnClickListener(v -> commencerCompetition());
    }

    @Override
    public void onEscargotChoisi(Escargot escargot) {
        choix = escargot;
        binding.tvChoix.setText(getString(R.string.votre_choix, escargot.getNom()));
        binding.btnCommencer.setEnabled(true);
    }

    private void commencerCompetition() {
        if (choix == null) {
            return;
        }
        Competition.getInstance().demarrer(EscargotsDonnees.getEscargots(), choix);
        startActivity(new Intent(this, CourseActivity.class));
    }
}
