package com.example.pfi_2026_4;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.pfi_2026_4.databinding.FragmentClassementBinding;

import java.util.ArrayList;

public class ClassementFragment extends Fragment {

    public interface ClassementListener {
        void onTerminer();
    }

    private static final String ARG_NUMERO = "numero";
    private static final String ARG_NOMS = "noms";
    private static final String ARG_CHOIX = "choix";
    private static final String ARG_GAGNEE = "gagnee";

    private FragmentClassementBinding binding;
    private ClassementListener listener;

    public static ClassementFragment newInstance(int numero, ArrayList<String> noms,
                                                 String nomChoix, boolean gagnee) {
        ClassementFragment fragment = new ClassementFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_NUMERO, numero);
        args.putStringArrayList(ARG_NOMS, noms);
        args.putString(ARG_CHOIX, nomChoix);
        args.putBoolean(ARG_GAGNEE, gagnee);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof ClassementListener) {
            listener = (ClassementListener) context;
        } else {
            throw new IllegalStateException("L'activité doit implémenter ClassementListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentClassementBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Bundle args = requireArguments();
        ArrayList<String> noms = args.getStringArrayList(ARG_NOMS);
        String nomChoix = args.getString(ARG_CHOIX);
        boolean gagnee = args.getBoolean(ARG_GAGNEE);

        binding.tvClassementTitre.setText(getString(R.string.classement_titre, args.getInt(ARG_NUMERO)));
        binding.rvClassement.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvClassement.setAdapter(new ClassementAdapter(noms, nomChoix));

        binding.tvClassementMessage.setText(gagnee
                ? getString(R.string.msg_champion_gagne, noms.get(0))
                : getString(R.string.msg_choix_elimine, nomChoix));

        binding.btnTerminer.setOnClickListener(v -> listener.onTerminer());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
