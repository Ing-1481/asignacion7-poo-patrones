package com.ecommerce;

public abstract class Producto extends Item {
    protected Producto(String id, String nombre, double precio) {
        super(id, nombre, precio);
    }
    public abstract void mostrarDetalle();
}

