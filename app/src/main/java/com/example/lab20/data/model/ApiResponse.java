package com.example.lab20.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Cette classe gère la réponse provenant du serveur.
 * Elle nous dit si l'opération a réussi et nous donne un petit message de retour.
 */
public class ApiResponse {
    
    @SerializedName("success")
    private boolean estUnSucces;
    
    @SerializedName("message")
    private String messageRetour;

    public boolean isEstUnSucces() {
        return estUnSucces;
    }

    public String getMessageRetour() {
        return messageRetour;
    }
}
