package com.ecommerce.observer;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Pedido {
    private final String id;
    private String estado;
    private final List<Observador> observadores = new CopyOnWriteArrayList<>();

    public Pedido(String id) {
        this.id = id;
        this.estado = "CREADO";
    }

    public void agregarObservador(Observador o) { observadores.add(o); }
    public void removerObservador(Observador o) { observadores.remove(o); }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        notificar("Pedido " + id + " cambió a: " + estado);
    }

    private void notificar(String mensaje) {
        for (Observador o : observadores) o.actualizar(mensaje);
    }

    public String getId() { return id; }
    public String getEstado() { return estado; }
}

