package com.example.pfi_2026_4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Vue personnalisée qui dessine un feu d'artifice (explosions de particules).
 * Utilisation : placer la vue par-dessus le layout, puis appeler lancer().
 */
public class FeuArtificeView extends View {

    private static final int[] COULEURS = {
            0xFFFCE18A, 0xFFFF726D, 0xFFF4306D, 0xFFB48DEF, 0xFF6EE7F9, 0xFF8AF78A
    };
    private static final int NB_PARTICULES = 80;   // par explosion
    private static final float DUREE_VIE = 1.5f;    // secondes
    private static final float GRAVITE = 150f;      // dp par seconde²
    private static final long DELAI_ENTRE_VAGUES = 1800; //ms

    private final List<Particule> particules = new ArrayList<>();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Random random = new Random();
    private float densite;
    private long dernierTemps = 0;

    public FeuArtificeView(Context context) {
        super(context);
        init();
    }

    public FeuArtificeView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        densite = getResources().getDisplayMetrics().density;
    }

    /** Lance trois explosions décalées dans le temps. */
    public void lancer() { lancer(1); }
    public void lancer(int repetition) {
        for (int i = 0; i < repetition; i++) {
            long decalage = i * DELAI_ENTRE_VAGUES;
            for (int j = 0; j < 2; j++) {
                exploserDans(0.5f, 0.30f, decalage);
            }
            exploserDans(0.2f, 0.20f, decalage + 400);
            for (int j = 0; j < 3; j++) {
                exploserDans(0.8f, 0.25f, decalage + 800);
            }
            exploserDans(0.4f, 0.15f, decalage + 1200);
            for (int j = 0; j < 2; j++) {
                exploserDans(0.65f, 0.35f, decalage + 1500);
            }
        }        
    }

    /** Position relative (0 à 1) et délai en millisecondes. */
    private void exploserDans(float xRelatif, float yRelatif, long delai) {
        postDelayed(() -> exploser(getWidth() * xRelatif, getHeight() * yRelatif), delai);
    }

    /** Crée une explosion à la position (x, y) en pixels. */
    public void exploser(float x, float y) {
        int couleur = COULEURS[random.nextInt(COULEURS.length)];

        for (int i = 0; i < NB_PARTICULES; i++) {
            double angle = random.nextDouble() * 2 * Math.PI;
            float vitesse = (60 + random.nextFloat() * 140) * densite;
            float vx = (float) Math.cos(angle) * vitesse;
            float vy = (float) Math.sin(angle) * vitesse;
            particules.add(new Particule(x, y, vx, vy, couleur));
        }

        if (dernierTemps == 0) {
            dernierTemps = System.nanoTime();
        }
        postInvalidateOnAnimation(); // redessine à la prochaine image
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        if (particules.isEmpty()) {
            dernierTemps = 0;
            return;
        }

        // Temps écoulé depuis la dernière image, en secondes
        long maintenant = System.nanoTime();
        float dt = (maintenant - dernierTemps) / 1_000_000_000f;
        dernierTemps = maintenant;

        float rayon = 3 * densite;
        Iterator<Particule> it = particules.iterator();

        while (it.hasNext()) {
            Particule p = it.next();
            p.vie += dt;

            if (p.vie >= DUREE_VIE) {
                it.remove();
                continue;
            }

            // Physique : gravité puis déplacement
            p.vy += GRAVITE * densite * dt;
            p.x += p.vx * dt;
            p.y += p.vy * dt;

            // La particule devient transparente en vieillissant
            int alpha = (int) (255 * (1 - p.vie / DUREE_VIE));
            paint.setColor(p.couleur);
            paint.setAlpha(alpha);
            canvas.drawCircle(p.x, p.y, rayon, paint);
        }

        postInvalidateOnAnimation(); // continue l'animation
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        particules.clear();
    }

    /** Une particule du feu d'artifice. */
    private static class Particule {
        float x, y;     // position (px)
        float vx, vy;   // vitesse (px/s)
        float vie = 0;  // âge (s)
        final int couleur;

        Particule(float x, float y, float vx, float vy, int couleur) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.couleur = couleur;
        }
    }
}
