package com.example.lab23;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.snackbar.Snackbar;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * Bienvenue dans votre Assistant JNI Personnel ! 🚀
 * 
 * Cette application n'est pas qu'un simple test technique ; c'est un véritable 
 * tableau de bord qui veille sur l'intégrité de votre code natif.
 */
public class MainActivity extends AppCompatActivity {

    private static final String TAG = "JNI_Assistant";
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());

    static {
        try {
            System.loadLibrary("native-lib");
            Log.i(TAG, "Moteur C++ prêt à l'action !");
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "Oups ! Impossible de trouver la bibliothèque native.", e);
        }
    }

    public native boolean isDebugDetected();
    public native String helloFromJNI();
    public native int factorial(int n);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Personnalisation de l'accueil selon l'heure
        updateUserGreeting();

        // Premier diagnostic automatique
        performFullSystemCheck();

        // Configuration du bouton de rafraîchissement
        MaterialButton btnRefresh = findViewById(R.id.btnRefresh);
        if (btnRefresh != null) {
            btnRefresh.setOnClickListener(v -> {
                performFullSystemCheck();
                Snackbar.make(v, "Diagnostic mis à jour avec succès", Snackbar.LENGTH_SHORT).show();
            });
        }
    }

    private void updateUserGreeting() {
        TextView tvGreeting = findViewById(R.id.tvGreeting);
        if (tvGreeting != null) {
            int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
            String message;
            if (hour >= 5 && hour < 12) message = "Bon matin, développeur ! ☕";
            else if (hour >= 12 && hour < 18) message = "Bon après-midi ! ☀️";
            else message = "Bonsoir, prêt pour une session nocturne ? 🌙";
            tvGreeting.setText(message);
        }
    }

    /**
     * Une analyse complète qui parle votre langage.
     */
    private void performFullSystemCheck() {
        TextView tvStatus = findViewById(R.id.tvStatus);
        TextView tvHello = findViewById(R.id.tvHello);
        TextView tvFact = findViewById(R.id.tvFact);
        MaterialCardView cardSecurity = findViewById(R.id.cardSecurity);

        // Animation de fondu pour un effet plus fluide
        AlphaAnimation fadeIn = new AlphaAnimation(0.0f, 1.0f);
        fadeIn.setDuration(800);

        boolean isUnderObservation = isDebugDetected();
        String currentTime = timeFormat.format(new Date());

        if (isUnderObservation) {
            tvStatus.setText("⚠️ Alerte : Debugging détecté à " + currentTime);
            tvStatus.setTextColor(Color.parseColor("#E74C3C"));
            if (cardSecurity != null) cardSecurity.setStrokeColor(Color.parseColor("#E74C3C"));

            tvHello.setText("Par mesure de précaution, le pont JNI a été sécurisé.");
            tvFact.setText("Calculs de haute performance suspendus.");
        } else {
            tvStatus.setText("🛡️ Système intègre (Vérifié à " + currentTime + ")");
            tvStatus.setTextColor(Color.parseColor("#2ECC71"));
            if (cardSecurity != null) cardSecurity.setStrokeColor(Color.parseColor("#D1D9E6"));

            // On récupère les données du noyau C++
            String welcome = helloFromJNI();
            tvHello.setText(welcome + " (Réponse reçue instantanément)");

            int n = 10;
            int res = factorial(n);
            tvFact.setText("Le processeur a calculé que " + n + "! = " + res + ". Impressionnant, non ?");
        }

        // Lancement des animations
        tvStatus.startAnimation(fadeIn);
        tvHello.startAnimation(fadeIn);
        tvFact.startAnimation(fadeIn);
    }
}
// Lab23 - JNI Anti-Debug protection implementation
// Package: com.example.lab23
