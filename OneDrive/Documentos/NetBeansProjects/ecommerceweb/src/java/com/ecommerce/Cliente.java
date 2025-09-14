package com.ecommerce;

public class Cliente extends Usuario {
    private final String historialCompras;
    private final String preferencias;

    public Cliente(String nombre, String email, String historialCompras, String preferencias) {
        super(nombre, email);
        this.historialCompras = historialCompras;
        this.preferencias = preferencias;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Cliente: " + getNombre() + " | Email: " + getEmail() +
                " | Historial: " + historialCompras + " | Preferencias: " + preferencias);
    }
}

