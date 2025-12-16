package com.example.annotations;

public class AdminService {
    
    @RequiresRole("ADMIN")
    public void supprimerBaseDeDonnees() {
        System.out.println(">>> Base de données supprimée avec succès !");
    }

    @RequiresRole("USER")
    public void afficherProfil() {
        System.out.println(">>> Voici le profil utilisateur.");
    }
}