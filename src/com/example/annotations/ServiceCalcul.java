package com.example.annotations;

public class ServiceCalcul {
    
    @Loggable
    public int additionner(int a, int b) {
        return a + b;
    }

    public void direBonjour() {
        System.out.println("Bonjour sans log !");
    }
}