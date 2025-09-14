package com.ecommerce;

public class Administrador extends Usuario {
    private final String nivelAcceso;

    public Administrador(String nombre, String email, String nivelAcceso) {
        super(nombre, email);
        this.nivelAcceso = nivelAcceso;
    }

    public void gestionarInventario() {
        System.out.println("Gestionando inventario...");
    }

    public void establecerPromocion() {
        System.out.println("Estableciendo promoción...");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Administrador: " + getNombre() + " | Email: " + getEmail() +
                " | Nivel: " + nivelAcceso);
    }
}

