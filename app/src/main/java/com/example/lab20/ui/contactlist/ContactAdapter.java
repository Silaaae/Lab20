package com.example.lab20.ui.contactlist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab20.data.model.Contact;

import java.util.List;

/**
 * Cet adaptateur permet d'afficher notre liste de contacts dans le RecyclerView.
 */
public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.MonViewHolderContact> {

    private List<Contact> maListeDeContacts;

    public ContactAdapter(List<Contact> contacts) {
        this.maListeDeContacts = contacts;
    }

    @NonNull
    @Override
    public MonViewHolderContact onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // On utilise une mise en page simple fournie par Android pour chaque ligne
        View vueLigne = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new MonViewHolderContact(vueLigne);
    }

    @Override
    public void onBindViewHolder(@NonNull MonViewHolderContact holder, int position) {
        Contact leContactActuel = maListeDeContacts.get(position);
        
        // On remplit les champs de texte avec les données du contact
        holder.texteNom.setText(leContactActuel.getNomUtilisateur());
        holder.texteTelephone.setText(leContactActuel.getTelephoneMobile());
    }

    @Override
    public int getItemCount() {
        return maListeDeContacts != null ? maListeDeContacts.size() : 0;
    }

    /**
     * Permet de rafraîchir la liste affichée à l'écran.
     */
    public void rafraichirListe(List<Contact> nouveauxContacts) {
        this.maListeDeContacts = nouveauxContacts;
        notifyDataSetChanged();
    }

    /**
     * Classe interne pour maintenir les références des vues d'une ligne.
     */
    static class MonViewHolderContact extends RecyclerView.ViewHolder {
        TextView texteNom, texteTelephone;

        public MonViewHolderContact(@NonNull View itemView) {
            super(itemView);
            texteNom = itemView.findViewById(android.R.id.text1);
            texteTelephone = itemView.findViewById(android.R.id.text2);
        }
    }
}
