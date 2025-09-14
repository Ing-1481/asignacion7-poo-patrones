package com.ecommerce.observer;

public class ObservadorInventario implements Observador {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("[Inventario] " + mensaje);
        // Aquí podrías ajustar stock, etc. En esta asignación, solo mostramos.
    }
}
