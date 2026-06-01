Lab 20 — Application Number Book avec Contacts Android et API distante via Retrofit
Ce projet combine la lecture des contacts locaux du téléphone et la communication avec une API distante via Retrofit pour synchroniser et rechercher des contacts.

Fonctionnalités

Charger les contacts depuis le répertoire du téléphone
Synchroniser les contacts vers un serveur distant
Rechercher un contact par nom ou numéro via l'API


Architecture

Contact — modèle de données mappé avec Gson
ApiResponse — modèle de réponse serveur
ContactApi — interface Retrofit définissant les endpoints
RetrofitClient — configuration singleton de Retrofit
ContactAdapter — adaptateur RecyclerView
MainActivity — interface principale, gère permissions et appels API


Configuration
Modifier l'URL dans RetrofitClient.java avec l'adresse IP de votre serveur local.

<img width="358" height="728" alt="image" src="https://github.com/user-attachments/assets/35f92830-62ae-43fd-9097-e1013268bcd2" />
