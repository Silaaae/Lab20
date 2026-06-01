package com.example.lab20.data.remote;

import com.example.lab20.data.model.ApiResponse;
import com.example.lab20.data.model.Contact;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * Interface définissant les interactions avec notre API de contacts.
 */
public interface ContactApi {

    @POST("insertContact.php")
    Call<ApiResponse> ajouterUnNouveauContact(@Body Contact leContactAEnregistrer);

    @GET("getAllContacts.php")
    Call<List<Contact>> recupererTousLesContacts();

    @GET("searchContact.php")
    Call<List<Contact>> rechercherDesContacts(@Query("keyword") String motCleRecherche);
}
