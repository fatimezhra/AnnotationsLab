package com.example.annotations;

public class User {
    private String nom;
    private String role;

    public User(String nom, String role) {
        this.nom = nom;
        this.role = role;
    }

    public String getRole() { return role; }
}