package com.example.pfi_2026_4;

import android.graphics.Color;

import java.util.ArrayList;
import java.util.List;

public class EscargotsDonnees {

    public static List<Escargot> getEscargots() {
        List<Escargot> escargots = new ArrayList<>();
        escargots.add(new Escargot(1, "Flash", Color.rgb(229, 57, 53)));
        escargots.add(new Escargot(2, "Turbo", Color.rgb(30, 136, 229)));
        escargots.add(new Escargot(3, "Rosalie", Color.rgb(233, 30, 99)));
        escargots.add(new Escargot(4, "Gaston", Color.rgb(67, 160, 71)));
        return escargots;
    }
}
