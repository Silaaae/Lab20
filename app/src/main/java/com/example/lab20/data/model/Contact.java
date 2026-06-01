package com.example.lab20.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Cette classe représente un contact dans notre petit annuaire.
 * Elle contient les informations de base comme le nom et le téléphone.
 */
public class Contact {
    private int id;

    @SerializedName("name")
    private String nomUtilisateur;

    @SerializedName("phone")
    private String telephoneMobile;

    @SerializedName("source")
    private String origineContact;

    @SerializedName("created_at")
    private String dateAjout;

    public Contact() {
    }

    public Contact(String nomUtilisateur, String telephoneMobile) {
        this.nomUtilisateur = nomUtilisateur;
        this.telephoneMobile = telephoneMobile;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getTelephoneMobile() {
        return telephoneMobile;
    }

    public void setTelephoneMobile(String telephoneMobile) {
        this.telephoneMobile = telephoneMobile;
    }

    public String getOrigineContact() {
        return origineContact;
    }

    public void setOrigineContact(String origineContact) {
        this.origineContact = origineContact;
    }

    public String getDateAjout() {
        return dateAjout;
    }

    public void setDateAjout(String dateAjout) {
        this.dateAjout = dateAjout;
    }
}
