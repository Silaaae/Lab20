package com.example.lab20.ui.contactlist;

import android.Manifest;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab20.R;
import com.example.lab20.data.model.ApiResponse;
import com.example.lab20.data.model.Contact;
import com.example.lab20.data.remote.ContactApi;
import com.example.lab20.data.remote.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Bienvenue dans le code de la page principale ! 
 * C'est ici que toute la magie de notre NumberBook opère.
 * On s'occupe de gérer vos contacts et de discuter avec le serveur.
 */
public class MainActivity extends AppCompatActivity {

    // Nos éléments d'interface personnalisés
    private Button monBoutonImportation, monBoutonSauvegardeCloud, monBoutonLancerScan;
    private EditText monChampDeSaisieRecherche;
    private RecyclerView maGrilleDeContacts;
    
    // Nos outils pour manipuler les données
    private ContactAdapter monAdaptateurDeContacts;
    private List<Contact> maListeDeContactsInterne = new ArrayList<>();
    private ContactApi monServiceWeb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // On connecte nos variables aux éléments du design (XML)
        monBoutonImportation = findViewById(R.id.bouton_importer_mes_contacts);
        monBoutonSauvegardeCloud = findViewById(R.id.bouton_sauvegarder_sur_le_cloud);
        monBoutonLancerScan = findViewById(R.id.bouton_lancer_la_recherche_serveur);
        monChampDeSaisieRecherche = findViewById(R.id.champ_saisie_recherche_nom);
        maGrilleDeContacts = findViewById(R.id.ma_liste_de_contacts_personnalisee);

        // Préparation de la liste visuelle
        maGrilleDeContacts.setLayoutManager(new LinearLayoutManager(this));
        monAdaptateurDeContacts = new ContactAdapter(maListeDeContactsInterne);
        maGrilleDeContacts.setAdapter(monAdaptateurDeContacts);

        // Initialisation de la connexion avec le serveur distant
        monServiceWeb = RetrofitClient.getConfig().create(ContactApi.class);

        // Programmation des clics sur les boutons
        monBoutonImportation.setOnClickListener(v -> verifierLesPermissions());
        monBoutonSauvegardeCloud.setOnClickListener(v -> synchroniserVersLeCloud());
        monBoutonLancerScan.setOnClickListener(v -> demarrerRechercheEnLigne());
    }

    /**
     * On vérifie poliment si on peut accéder aux contacts de l'utilisateur.
     */
    private void verifierLesPermissions() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)
                == PackageManager.PERMISSION_GRANTED) {
            recupererContactsDuTel();
        } else {
            monLanceurDePermission.launch(Manifest.permission.READ_CONTACTS);
        }
    }

    // Petit gestionnaire pour la réponse à la demande d'autorisation
    private final ActivityResultLauncher<String> monLanceurDePermission =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), estAccorde -> {
                if (estAccorde) {
                    recupererContactsDuTel();
                } else {
                    Toast.makeText(this, "Oups ! Sans l'autorisation, je ne peux pas voir vos contacts.", Toast.LENGTH_LONG).show();
                }
            });

    /**
     * On parcourt le répertoire du téléphone pour récupérer les noms et numéros.
     */
    private void recupererContactsDuTel() {
        maListeDeContactsInterne.clear();

        Cursor curseur = getContentResolver().query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                null, null, null,
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
        );

        if (curseur != null) {
            while (curseur.moveToNext()) {
                String nom = curseur.getString(curseur.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
                String num = curseur.getString(curseur.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER));
                maListeDeContactsInterne.add(new Contact(nom, num));
            }
            curseur.close();
        }

        monAdaptateurDeContacts.rafraichirListe(maListeDeContactsInterne);
        Toast.makeText(this, "Génial ! " + maListeDeContactsInterne.size() + " contacts importés.", Toast.LENGTH_SHORT).show();
    }

    /**
     * Envoie toute notre liste locale vers notre base de données en ligne.
     */
    private void synchroniserVersLeCloud() {
        if (maListeDeContactsInterne.isEmpty()) {
            Toast.makeText(this, "Commencez par charger vos contacts locaux !", Toast.LENGTH_SHORT).show();
            return;
        }

        for (Contact unContact : maListeDeContactsInterne) {
            monServiceWeb.ajouterUnNouveauContact(unContact).enqueue(new Callback<ApiResponse>() {
                @Override
                public void onResponse(@NonNull Call<ApiResponse> call, @NonNull Response<ApiResponse> response) {
                    // On pourrait compter les succès ici
                }

                @Override
                public void onFailure(@NonNull Call<ApiResponse> call, @NonNull Throwable t) {
                    // On gère les erreurs discrètement
                }
            });
        }

        Toast.makeText(this, "Synchronisation avec le Cloud lancée...", Toast.LENGTH_SHORT).show();
    }

    /**
     * Cherche un nom ou un numéro directement sur le serveur.
     */
    private void demarrerRechercheEnLigne() {
        String texteRecherche = monChampDeSaisieRecherche.getText().toString().trim();

        if (texteRecherche.isEmpty()) {
            Toast.makeText(this, "Dites-moi qui vous cherchez ?", Toast.LENGTH_SHORT).show();
            return;
        }

        monServiceWeb.rechercherDesContacts(texteRecherche).enqueue(new Callback<List<Contact>>() {
            @Override
            public void onResponse(@NonNull Call<List<Contact>> call, @NonNull Response<List<Contact>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    monAdaptateurDeContacts.rafraichirListe(response.body());
                    Toast.makeText(MainActivity.this, "Voici les résultats trouvés !", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Contact>> call, @NonNull Throwable t) {
                Toast.makeText(MainActivity.this, "Mince, impossible de joindre le serveur.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
