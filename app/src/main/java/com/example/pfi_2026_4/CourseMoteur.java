package com.example.pfi_2026_4;

import android.util.Log;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Moteur de course : chaque escargot court dans son propre thread (fourni par un executor).
 * Le listener est toujours appelé sur le thread principal.
 */
public class CourseMoteur {

    public static final int DISTANCE = 100;

    public interface CourseListener {
        void onProgression(Escargot escargot, int position, long dureeMs);

        void onCourseTerminee(List<Escargot> classement);
    }

    private final List<Escargot> participants;
    private final CourseListener listener;

    public CourseMoteur(List<Escargot> participants, CourseListener listener) {
        this.participants = new ArrayList<>(participants);
        this.listener = listener;
    }

    public void demarrer() {
    }

    public void arreter() {
    }

    private void courir(Escargot escargot) {
        Random random = new Random();
        int position = 0;
        try {
            while (position < DISTANCE) {
                // a) pause

                // b) avance

                // c) avertir le listener sur le thread principal

            }
            // d) annoncer l'arrivée sur le thread principal
        } catch (Exception e) {
            // Le moteur a été arrêté pendant la pause : le thread se termine sans rien envoyer.
            Log.e("CourseMoteur", "Course interrompue", e);
        }
    }
}
