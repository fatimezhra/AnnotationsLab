package com.example.annotations;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.Arrays;

public class LoggerRunner {
    
    // Cette méthode simule un "Framework" qui exécute les méthodes
    public static void executeService(Object service, String nomMethode, Object... args) {
        try {
            // 1. Trouver la méthode
            Class<?> clazz = service.getClass();
            // Astuce : On cherche la méthode avec les types des arguments
            Class<?>[] paramTypes = new Class[args.length];
            for (int i = 0; i < args.length; i++) {
                // Gestion simplifiée des types primitifs pour l'exemple (int -> Integer)
                if (args[i] instanceof Integer) paramTypes[i] = int.class;
                else paramTypes[i] = args[i].getClass();
            }
            Method method = clazz.getMethod(nomMethode, paramTypes);

            // 2. Vérifier l'annotation
            if (method.isAnnotationPresent(Loggable.class)) {
                System.out.println("[LOG] Début appel : " + LocalDateTime.now());
                System.out.println("[LOG] Paramètres : " + Arrays.toString(args));
            }

            // 3. Exécuter la méthode
            Object resultat = method.invoke(service, args);

            // 4. Log après exécution
            if (method.isAnnotationPresent(Loggable.class)) {
                System.out.println("[LOG] Retour : " + resultat);
                System.out.println("[LOG] Fin appel.\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        ServiceCalcul service = new ServiceCalcul();
        // Test d'une méthode annotée
        executeService(service, "additionner", 5, 10);
    }
}