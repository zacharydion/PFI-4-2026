package com.example.pfi_2026_4;

public class Escargot {

    private final int id;
    private final String nom;
    private final int couleur;

    public Escargot(int id, String nom, int couleur) {
        this.id = id;
        this.nom = nom;
        this.couleur = couleur;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getCouleur() {
        return couleur;
    }

    @Override
    public boolean equals(Object autre) {
        if (this == autre) {
            return true;
        }
        if (!(autre instanceof Escargot)) {
            return false;
        }
        return id == ((Escargot) autre).id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}
