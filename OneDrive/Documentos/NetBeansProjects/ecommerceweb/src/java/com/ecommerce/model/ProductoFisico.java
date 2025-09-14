package com.ecommerce.model;

public class ProductoFisico extends Producto {
    private final int stock;

    public ProductoFisico(String nombre, double precio, int stock) {
        super(nombre, precio);
        this.stock = stock;
    }

    @Override
    public String getTipo() { return "FISICO"; }

    public int getStock() { return stock; }
}
