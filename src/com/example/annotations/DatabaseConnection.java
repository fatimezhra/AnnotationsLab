package com.example.annotations;

public class DatabaseConnection {
    @ConfigValue(key = "app.name")
    private String appName;

    @ConfigValue(key = "db.host")
    private String host;

    // Note : Pour simplifier l'exercice, on reste sur du String.
    // Une vraie implémentation gérerait la conversion en int.
    @ConfigValue(key = "db.port")
    private String port; 

    public void connect() {
        System.out.println("Connexion de " + appName + " vers " + host + ":" + port);
    }
}