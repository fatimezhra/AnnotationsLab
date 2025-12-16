package com.example.annotations;

import java.lang.reflect.Method;

public class SecurityRunner {

    public static void executeSecurely(Object service, String methodName, User currentUser) {
        try {
            Method method = service.getClass().getMethod(methodName);

            // Vérification de sécurité
            if (method.isAnnotationPresent(RequiresRole.class)) {
                RequiresRole annotation = method.getAnnotation(RequiresRole.class);
                String roleRequis = annotation.value();

                if (!roleRequis.equals(currentUser.getRole())) {
                    System.out.println("ERREUR SÉCURITÉ : L'utilisateur " + currentUser.getRole() 
                            + " n'a pas le droit d'accéder à " + methodName 
                            + " (Requis: " + roleRequis + ")");
                    return; // On arrête tout, on n'exécute pas la méthode
                }
            }

            // Si on arrive ici, c'est que c'est autorisé
            method.invoke(service);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        AdminService service = new AdminService();
        User stagiaire = new User("Bob", "USER");
        User chef = new User("Alice", "ADMIN");

        System.out.println("--- Test Stagiaire ---");
        executeSecurely(service, "afficherProfil", stagiaire); // OK
        executeSecurely(service, "supprimerBaseDeDonnees", stagiaire); // Bloqué

        System.out.println("\n--- Test Chef ---");
        executeSecurely(service, "supprimerBaseDeDonnees", chef); // OK
    }
}