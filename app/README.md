📱 TP5 – ArrayAdapter & Vues Android (Spinner, ListView, GridView)
📋 Description du Projet

Cette application Android illustre l’utilisation de ArrayAdapter avec différentes vues graphiques :
Spinner, ListView et GridView.

L’application permet à l’utilisateur de :

Se connecter via un écran de login

Naviguer entre plusieurs interfaces

Sélectionner un pays

Afficher son nom et son drapeau dans différents modes d’affichage

Les pays disponibles sont : Maroc, Égypte et Algérie.

🎯 Objectifs Pédagogiques

Comprendre le rôle et le fonctionnement de ArrayAdapter

Utiliser un ArrayAdapter avec plusieurs vues Android

Créer un adaptateur personnalisé

Manipuler les événements utilisateur

Transmettre des données entre activités via Intent

📸 Captures d’Écran de l’Application
🔐 1. Écran de Connexion

Interface de connexion avec validation des identifiants.
![connexion](photo_1.png) 

🔽 2. Interface Spinner

Sélection d’un pays à l’aide d’un menu déroulant.
![spinner](photo_2.png)

📋 3. Interface ListView

Affichage des pays avec leurs drapeaux dans une liste verticale.

🟦 4. Interface GridView

Affichage des pays sous forme de cartes en grille.

✅ 5. Écran Final

Affichage du pays sélectionné avec son drapeau.

🌍 Pays Disponibles
Pays	Description
🇲🇦 Maroc	Drapeau rouge avec étoile verte
🇪🇬 Égypte	Drapeau tricolore avec l’aigle de Saladin
🇩🇿 Algérie	Drapeau vert et blanc avec croissant et étoile
🏗️ Architecture du Projet
📁 Structure des Fichiers
TP5_ArrayAdapter/
├── app/
│   ├── src/main/java/com/example/tp5/
│   │   ├── Country.java
│   │   ├── CountryAdapter.java
│   │   ├── LoginActivity.java
│   │   ├── SpinnerActivity.java
│   │   ├── ListViewActivity.java
│   │   ├── GridViewActivity.java
│   │   └── SelectedItemActivity.java
│   │
│   └── res/
│       ├── layout/
│       ├── drawable/
│       │   ├── flag_morocco.png
│       │   ├── flag_egypt.png
│       │   ├── flag_algeria.png
│       │   └── bg_card.xml
│       └── values/

🔄 Workflow de l’Application
Login → Spinner → ListView → GridView → Résultat Final

🔧 Technologies Utilisées
🧩 Composants Android

ArrayAdapter

Custom Adapter

Spinner

ListView

GridView

Intent

🏛️ Design Patterns

Adapter Pattern

Model – View – Adapter

Singleton (gestion des données)

📁 Installation et Configuration
✅ Prérequis

Android Studio 4.0+

SDK Android 21 minimum

Java 8 ou Kotlin

⚙️ Étapes d’Installation
git clone https://github.com/votre-username/TP5_ArrayAdapter.git


Ouvrir le projet avec Android Studio

Ajouter les images des drapeaux dans :

app/src/main/res/drawable/


Lancer l’application sur un émulateur ou un appareil réel

🔍 Fonctionnalités Détailées
🔐 Authentification

Validation des champs

Message d’erreur si identifiants incorrects

🔄 Navigation

Passage de données entre activités via Intent

Navigation fluide

🖼️ Affichage

Spinner : texte simple

ListView & GridView : image + texte

Design personnalisé avec cartes arrondies

🎯 Gestion des Événements

Click listeners

Toast messages

Validation des choix utilisateur

💻 Code Important
📦 Classe Country
public class Country {
private int flagResId;
private String name;

    public Country(int flagResId, String name) {
        this.flagResId = flagResId;
        this.name = name;
    }

    public int getFlagResId() {
        return flagResId;
    }

    public String getName() {
        return name;
    }
}

🧩 Adaptateur Personnalisé
public class CountryAdapter extends ArrayAdapter<Country> {

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Country country = getItem(position);
        flagIV.setImageResource(country.getFlagResId());
        nameTV.setText(country.getName());
        return view;
    }
}

🧪 Tests et Validation

✔ Connexion valide
✔ Navigation complète
✔ Transmission correcte des données
✔ Affichage correct des images
✔ Gestion des erreurs

🔑 Identifiants de Test

Utilisateur : admin

Mot de passe : 1234

🚀 Améliorations Possibles

RecyclerView

Base de données (SQLite / Room)

Recherche dynamique

Animations

Mode sombre

Support multilingue

📄 Licence

Projet développé à des fins éducatives dans le cadre d’un TP universitaire.
Les images utilisées respectent les licences des plateformes sources.