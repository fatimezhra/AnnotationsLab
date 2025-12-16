package com.example.annotations;

import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.Properties;

public class ConfigRunner {

    public static void injectConfigurations(Object object) {
        try {
            // 1. Charger le fichier properties
            Properties props = new Properties();
            // Assurez-vous que le chemin est correct. Si le fichier est à la racine du projet :
            props.load(new FileInputStream("config.properties")); 

            // 2. Parcourir les champs de l'objet
            Class<?> clazz = object.getClass();
            for (Field field : clazz.getDeclaredFields()) {
                if (field.isAnnotationPresent(ConfigValue.class)) {
                    // 3. Récupérer la clé demandée
                    ConfigValue annotation = field.getAnnotation(ConfigValue.class);
                    String key = annotation.key();
                    String value = props.getProperty(key);

                    if (value != null) {
                        // 4. Injecter la valeur (même si c'est privé)
                        field.setAccessible(true);
                        field.set(object, value);
                        System.out.println("Injection de '" + value + "' dans le champ " + field.getName());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        DatabaseConnection db = new DatabaseConnection();
        
        // Avant injection
        System.out.println("Avant injection :");
        db.connect(); // Affichera null:null

        // Injection
        System.out.println("\nInjection en cours...");
        injectConfigurations(db);

        // Après injection
        System.out.println("\nAprès injection :");
        db.connect(); // Affichera les valeurs du fichier
    }
}