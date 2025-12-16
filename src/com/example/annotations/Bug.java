package com.example.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable; // Important !
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(Bugs.class) // On pointe vers le conteneur créé à l'étape 1
public @interface Bug {
    int id();
    String description();
    String status() default "OPEN"; // Valeur par défaut si non spécifiée
}