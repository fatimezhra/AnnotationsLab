package com.example.annotations;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class AnnotationProcessor {

    /**
     * Analyse les annotations @Author, @Version sur la classe
     * et @MethodInfo sur les méthodes.
     */
    public static void processClass(Class<?> clazz) {
        System.out.println("==========================================");
        System.out.println("Traitement de la classe : " + clazz.getSimpleName());
        System.out.println("==========================================");

        // --- 1. Traitement des annotations de CLASSE (@Author, @Version) ---
        
        // Vérification de @Author
        if (clazz.isAnnotationPresent(Author.class)) {
            Author author = clazz.getAnnotation(Author.class);
            System.out.println("[INFO CLASSE] Auteur : " + author.name() + " (" + author.date() + ")");
        }

        // Vérification de @Version
        if (clazz.isAnnotationPresent(Version.class)) {
            Version version = clazz.getAnnotation(Version.class);
            System.out.println("[INFO CLASSE] Version : " + version.value());
        }

        // Afficher toutes les annotations brutes (pour débug)
        System.out.println("\n--- Liste brute des annotations de classe ---");
        for (Annotation annotation : clazz.getAnnotations()) {
            System.out.println(" * " + annotation.toString());
        }

        // --- 2. Traitement des annotations de MÉTHODES (@MethodInfo) ---
        System.out.println("\n------------------------------------------");
        System.out.println("Traitement des méthodes...");
        System.out.println("------------------------------------------");
        
        Method[] methods = clazz.getDeclaredMethods();
        boolean methodFound = false;

        for (Method method : methods) {
            if (method.isAnnotationPresent(MethodInfo.class)) {
                methodFound = true;
                MethodInfo methodInfo = method.getAnnotation(MethodInfo.class);
                
                System.out.println("Méthode : " + method.getName() + "()");
                System.out.println("  -> Description : " + methodInfo.description());
                System.out.println("  -> Révision    : " + methodInfo.revision());
                System.out.println("  -> Tags        : [" + String.join(", ", methodInfo.tags()) + "]");
                System.out.println();
            }
        }
        
        if (!methodFound) {
            System.out.println("Aucune méthode annotée avec @MethodInfo trouvée.");
        }
    }

    /**
     * Méthode spécifique pour gérer les annotations répétables @Bug
     */
    public static void processClassWithBugs(Class<?> clazz) {
        System.out.println("\n==========================================");
        System.out.println("Rapport de Bugs pour : " + clazz.getSimpleName());
        System.out.println("==========================================");

        // Utilisation de getAnnotationsByType pour gérer @Repeatable (Java 8+)
        // Cela récupère les @Bug individuels ET ceux contenus dans @Bugs
        Bug[] bugs = clazz.getAnnotationsByType(Bug.class);

        if (bugs.length == 0) {
            System.out.println("Aucun bug signalé (Clean).");
        } else {
            System.out.println("Nombre de bugs trouvés : " + bugs.length + "\n");
            for (Bug bug : bugs) {
                String statusIcon = "FIXED".equals(bug.status()) ? "[OK]" : "[!!]";
                
                System.out.println(statusIcon + " Bug #" + bug.id() + " : " + bug.description());
                System.out.println("     Status : " + bug.status());
                System.out.println("------------------------------------------");
            }
        }
    }
    
    // Main optionnel pour tester directement ici si besoin
    public static void main(String[] args) {
        // Test sur AnnotatedClass (si elle existe)
        try {
            processClass(AnnotatedClass.class);
        } catch (NoClassDefFoundError | Exception e) {
            System.out.println("AnnotatedClass non trouvée ou erreur.");
        }

        // Test sur BuggyClass (si elle existe)
        try {
            // Note: BuggyClass appelle processClassWithBugs dans son propre main, 
            // mais on peut aussi l'appeler ici.
            // processClassWithBugs(BuggyClass.class); 
        } catch (NoClassDefFoundError | Exception e) {
             System.out.println("BuggyClass non trouvée.");
        }
    }
}