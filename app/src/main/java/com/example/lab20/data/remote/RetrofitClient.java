package com.example.lab20.data.remote;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Cette classe s'occupe de configurer Retrofit pour que nous puissions
 * communiquer avec notre serveur web.
 */
public class RetrofitClient {

    // L'adresse IP de votre serveur local (à adapter si nécessaire)
    private static final String ADRESSE_SERVEUR = "http://10.0.0.2/numberbook-api/api/";
    private static Retrofit instanceRetrofit;

    /**
     * Méthode pour obtenir l'instance unique de Retrofit.
     */
    public static Retrofit getConfig() {
        if (instanceRetrofit == null) {
            instanceRetrofit = new Retrofit.Builder()
                    .baseUrl(ADRESSE_SERVEUR)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return instanceRetrofit;
    }
}
