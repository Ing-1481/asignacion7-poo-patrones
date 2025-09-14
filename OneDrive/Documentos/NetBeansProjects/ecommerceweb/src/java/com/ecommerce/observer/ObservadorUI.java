package com.ecommerce.observer;

import java.util.List;

public class ObservadorUI implements Observador {
    private final List<String> bandejaMensajes;

    public ObservadorUI(List<String> bandejaMensajes) {
        this.bandejaMensajes = bandejaMensajes;
    }

    @Override
    public void actualizar(String mensaje) {
        bandejaMensajes.add(mensaje);
    }
}

