package com.example.pfi_2026_4;

import java.util.List;

public class ResultatCourse {

    private final int numero;
    private final List<Escargot> classement;

    public ResultatCourse(int numero, List<Escargot> classement) {
        this.numero = numero;
        this.classement = classement;
    }

    public int getNumero() {
        return numero;
    }

    public List<Escargot> getClassement() {
        return classement;
    }

    public Escargot getElimine() {
        return classement.get(classement.size() - 1);
    }
}
