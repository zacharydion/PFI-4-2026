package com.example.pfi_2026_4;

import java.util.ArrayList;
import java.util.List;

public class Competition {

    private static Competition instance;

    private final List<Escargot> enCourse = new ArrayList<>();
    private final List<ResultatCourse> resultats = new ArrayList<>();
    private Escargot choix;
    private int nombreDepart;

    private Competition() {
    }

    public static Competition getInstance() {
        if (instance == null) {
            instance = new Competition();
        }
        return instance;
    }

    public void demarrer(List<Escargot> escargots, Escargot choix) {
        enCourse.clear();
        enCourse.addAll(escargots);
        resultats.clear();
        this.choix = choix;
        for (Escargot escargot : escargots) {
            if (escargot.equals(choix)) {
                this.choix = escargot;
            }
        }
        nombreDepart = escargots.size();
    }

    public ResultatCourse enregistrer(List<Escargot> classement) {
        ResultatCourse resultat = new ResultatCourse(resultats.size() + 1, new ArrayList<>(classement));
        resultats.add(resultat);
        enCourse.remove(resultat.getElimine());
        return resultat;
    }

    public List<Escargot> getEnCourse() {
        return enCourse;
    }

    public List<ResultatCourse> getResultats() {
        return resultats;
    }

    public ResultatCourse getDernierResultat() {
        return resultats.get(resultats.size() - 1);
    }

    public Escargot getChoix() {
        return choix;
    }

    public int getNumeroCourse() {
        return resultats.size() + 1;
    }

    public int getNombreCourses() {
        return nombreDepart - 1;
    }

    public boolean isTerminee() {
        return isChoixElimine() || enCourse.size() == 1;
    }

    public Escargot getChampion() {
        return enCourse.size() == 1 ? enCourse.get(0) : null;
    }

    public boolean isChoixElimine() {
        return choix != null && !enCourse.contains(choix);
    }

    public boolean isGagnee() {
        return getChampion() != null && getChampion().equals(choix);
    }
}
